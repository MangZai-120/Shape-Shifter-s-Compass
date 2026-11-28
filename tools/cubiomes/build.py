"""Rebuild the bundled libraries with Zig 0.14.1: python build.py --zig /path/to/zig."""
import argparse
import hashlib
import io
from pathlib import Path, PurePosixPath
import shutil
import subprocess
import tempfile
import urllib.request
import zipfile

REVISION = "e61f90580cbdd883214a8054670dacae655e59c0"
SHA256 = "bc75f5d1343b5dcd53ced53fe0ca61f3ef6424b67b93ecfcae7c9609d08e76c7"
TARGETS = {
    "win32-x86-64": ("x86_64-windows-gnu", "ssc_compass_cubiomes.dll"),
    "linux-x86-64": ("x86_64-linux-gnu.2.17", "libssc_compass_cubiomes.so"),
    "linux-aarch64": ("aarch64-linux-gnu.2.17", "libssc_compass_cubiomes.so"),
    "darwin-x86-64": ("x86_64-macos", "libssc_compass_cubiomes.dylib"),
    "darwin-aarch64": ("aarch64-macos", "libssc_compass_cubiomes.dylib"),
}
parser = argparse.ArgumentParser()
parser.add_argument("--zig", default="zig")
parser.add_argument("--archive", type=Path)
parser.add_argument("--target", choices=TARGETS, action="append")
args = parser.parse_args()
resources = Path(__file__).resolve().parents[2] / "src/main/resources/cubiomes"
source = args.archive.read_bytes() if args.archive else urllib.request.urlopen(
    f"https://codeload.github.com/Cubitect/cubiomes/zip/{REVISION}", timeout=60).read()
if hashlib.sha256(source).hexdigest() != SHA256:
    raise ValueError("cubiomes archive checksum mismatch")
with tempfile.TemporaryDirectory(prefix="compass-seed-build-") as work:
    work = Path(work)
    with zipfile.ZipFile(io.BytesIO(source)) as archive:
        for member in archive.infolist():
            path = PurePosixPath(member.filename)
            if member.is_dir() or path.parts[0] != "cubiomes-" + REVISION:
                continue
            if path.suffix not in {".c", ".h"} and path.name != "LICENSE":
                continue
            dest = work.joinpath(*path.parts[1:]).resolve()
            if work.resolve() not in dest.parents:
                raise ValueError("invalid path")
            dest.parent.mkdir(parents=True, exist_ok=True)
            dest.write_bytes(archive.read(member))
    shutil.copyfile(Path(__file__).with_name("compass_seed.c"), work / "compass_seed.c")
    resources.mkdir(parents=True, exist_ok=True)
    shutil.copyfile(work / "LICENSE", resources / "LICENSE.txt")
    for platform in args.target or TARGETS:
        target, filename = TARGETS[platform]
        sources = "compass_seed.c noise.c biomes.c layers.c biomenoise.c generator.c finders.c util.c".split()
        subprocess.run([args.zig, "cc", "-target", target, "-O3", "-fwrapv", "-fvisibility=hidden",
                        "-shared", "-s", *sources, "-lm", "-o", filename], cwd=work, check=True)
        dest = resources / platform / filename
        dest.parent.mkdir(parents=True, exist_ok=True)
        shutil.copyfile(work / filename, dest)
        print(platform, dest.stat().st_size, flush=True)
