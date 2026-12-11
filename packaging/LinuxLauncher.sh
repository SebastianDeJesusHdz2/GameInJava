#!/bin/sh
set -eu

if [ "$(uname -s)" != Linux ] || [ "$(uname -m)" != x86_64 ]; then
    printf '%s\n' 'Esta edición de Hikari Rebellion requiere Linux x86_64.' >&2
    exit 1
fi

game_start=@GAME_START@
game_size=@GAME_SIZE@
glibc_start=@GLIBC_START@
glibc_size=@GLIBC_SIZE@
musl_start=@MUSL_START@
musl_size=@MUSL_SIZE@

case "$0" in
    /*) launcher=$0 ;;
    *) launcher=$PWD/$0 ;;
esac

if getconf GNU_LIBC_VERSION >/dev/null 2>&1; then
    runtime_start=$glibc_start
    runtime_size=$glibc_size
    runtime_name=glibc
elif [ -e /lib/ld-musl-x86_64.so.1 ] || [ -e /usr/lib/ld-musl-x86_64.so.1 ]; then
    runtime_start=$musl_start
    runtime_size=$musl_size
    runtime_name=musl
else
    runtime_start=$glibc_start
    runtime_size=$glibc_size
    runtime_name=glibc
fi

work=$(mktemp -d "${TMPDIR:-/tmp}/hikari-rebellion.XXXXXXXX")
trap 'rm -rf "$work"' 0
trap 'exit 129' HUP
trap 'exit 130' INT
trap 'exit 143' TERM
mkdir "$work/runtime"

if ! tail -c "+$game_start" "$launcher" | head -c "$game_size" | tar -xzf - -C "$work"; then
    printf '%s\n' 'No se pudieron extraer los archivos del juego.' >&2
    exit 1
fi
if ! tail -c "+$runtime_start" "$launcher" | head -c "$runtime_size" |
    tar -xzf - --strip-components=1 -C "$work/runtime"; then
    printf '%s\n' 'No se pudo extraer Java. Verifica que la descarga esté completa.' >&2
    exit 1
fi

if [ "${1:-}" = --check-runtime ]; then
    printf 'Runtime Linux: %s\n' "$runtime_name"
    "$work/runtime/bin/java" -version
    exit $?
fi

if [ -z "${DISPLAY:-}" ]; then
    printf '%s\n' 'Abre el juego desde una sesión de escritorio con X11 o XWayland.' >&2
    exit 1
fi

cd "$work"
"$work/runtime/bin/java" -jar "$work/HikariRebellion.jar"
exit $?
