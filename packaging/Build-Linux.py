"""Build the portable Linux x86_64 game from a JDK and two Linux desktop JRE tarballs."""

import argparse
from pathlib import Path
import shutil
import subprocess
import tarfile
import tempfile


REPO = Path(__file__).resolve().parents[1]
OUTPUT = REPO / "dist" / "HikariRebellion-linux-x86_64.run"
LAUNCHER = REPO / "packaging" / "LinuxLauncher.sh"
ARCHIVE_FIELDS = ("GAME", "GLIBC", "MUSL")
FIELD_WIDTH = 18


def require_desktop_jre(archive):
    with tarfile.open(archive, "r:gz") as runtime:
        required = {"bin/java", "lib/libawt_xawt.so", "release", "legal/java.desktop/LICENSE"}
        files = {
            member.name.partition("/")[2]
            for member in runtime
            if member.isfile() or member.issym()
        }
        if not required.issubset(files):
            missing = ", ".join(sorted(required - files))
            raise ValueError(f"{archive} is missing desktop JRE files: {missing}")


def build_jar(jdk, workspace):
    classes = workspace / "classes"
    classes.mkdir()
    jar = workspace / "HikariRebellion.jar"
    tools = jdk / "bin"
    suffix = ".exe" if (tools / "javac.exe").is_file() else ""
    sources = sorted((REPO / "src").rglob("*.java"))
    source_list = workspace / "java-sources.txt"
    source_list.write_text(
        "\n".join(f'"{source.as_posix()}"' for source in sources), encoding="utf-8"
    )
    subprocess.run(
        [tools / f"javac{suffix}", "-encoding", "UTF-8", "-d", classes, f"@{source_list}"],
        check=True,
    )
    subprocess.run(
        [
            tools / f"jar{suffix}", "--create", "--file", jar, "--main-class", "MainPackage.Main",
            "-C", classes, ".", "-C", REPO / "Resource", ".", "-C", REPO, "Licencias",
        ],
        check=True,
    )
    return jar


def write_bundle(output, archives):
    template = LAUNCHER.read_text(encoding="utf-8")
    header = template
    for name in ARCHIVE_FIELDS:
        for field in ("START", "SIZE"):
            header = header.replace(f"@{name}_{field}@", " " * FIELD_WIDTH)
    offset = len(header.encode("utf-8")) + 1  # tail -c +N is one-based.
    for name, archive in zip(ARCHIVE_FIELDS, archives, strict=True):
        size = archive.stat().st_size
        template = template.replace(f"@{name}_START@", f"{offset:<{FIELD_WIDTH}}")
        template = template.replace(f"@{name}_SIZE@", f"{size:<{FIELD_WIDTH}}")
        offset += size
    encoded = template.encode("utf-8")
    if len(encoded) != len(header.encode("utf-8")):
        raise ValueError("Linux bundle header changed size")

    with output.open("wb") as bundle:
        bundle.write(encoded)
        for archive in archives:
            with archive.open("rb") as source:
                shutil.copyfileobj(source, bundle)
    output.chmod(0o755)


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--jdk", type=Path, required=True)
    parser.add_argument("--glibc", type=Path, required=True, help="Linux x64 desktop JRE tar.gz")
    parser.add_argument("--musl", type=Path, required=True, help="Linux x64 musl desktop JRE tar.gz")
    args = parser.parse_args()
    require_desktop_jre(args.glibc)
    require_desktop_jre(args.musl)

    OUTPUT.parent.mkdir(exist_ok=True)
    with tempfile.TemporaryDirectory(prefix="hikari-linux-", dir=OUTPUT.parent) as directory:
        workspace = Path(directory)
        jar = build_jar(args.jdk.resolve(), workspace)
        archive = workspace / "game.tar.gz"
        with tarfile.open(archive, "w:gz", compresslevel=1) as game:
            game.add(jar, arcname=jar.name)
            game.add(REPO / "Licencias", arcname="Licencias")

        bundle = workspace / OUTPUT.name
        write_bundle(bundle, (archive, args.glibc, args.musl))
        bundle.replace(OUTPUT)
    print(OUTPUT)


if __name__ == "__main__":
    main()
