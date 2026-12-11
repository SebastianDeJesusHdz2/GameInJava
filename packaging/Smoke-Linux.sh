#!/bin/sh
set -eu

runtime=$1
bundle=./dist/HikariRebellion-linux-x86_64.run
sh "$bundle" --check-runtime | grep -x "Runtime Linux: $runtime"

export DISPLAY=:97
Xvfb "$DISPLAY" -screen 0 1280x800x24 > /tmp/hikari-xvfb.log 2>&1 &
display_pid=$!
trap 'kill "$display_pid" 2>/dev/null || :' 0
sh "$bundle" > /tmp/hikari-game.log 2>&1 &
game_pid=$!

window=
for attempt in $(seq 1 40); do
    window=$(xdotool search --onlyvisible --name '^Hikari Rebellion$' 2>/dev/null | head -n 1)
    if [ -n "$window" ]; then
        break
    fi
    if ! kill -0 "$game_pid" 2>/dev/null; then
        break
    fi
    sleep 1
done

if [ -z "$window" ]; then
    cat /tmp/hikari-xvfb.log /tmp/hikari-game.log >&2
    exit 1
fi

xdotool windowfocus --sync "$window" key Return
sleep 1
xdotool key Return
sleep 2
kill -0 "$game_pid"
if grep -E 'Exception in thread|NoClassDefFoundError|UnsatisfiedLinkError|Error al cargar recursos' /tmp/hikari-game.log; then
    exit 1
fi
printf 'La ventana del juego respondió en Linux %s.\n' "$runtime"
