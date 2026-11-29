#!/usr/bin/env bash
# Downloads the sherpa-onnx Android runtime with statically linked ONNX Runtime.
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p app/libs
URL="https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.12.18/sherpa-onnx-static-link-onnxruntime-1.12.18.aar"
OUT="app/libs/sherpa-onnx.aar"
echo "Downloading $URL"
curl -fL --retry 3 -o "$OUT" "$URL"
# This release's x86-only slice still dynamically requires ORT 1.17.1. The app's
# Java ORT binding uses 1.20.0, so omit that unsupported 32-bit ABI entirely.
python3 - "$OUT" <<'PY'
from pathlib import Path
from zipfile import ZipFile
import os
import sys

path = Path(sys.argv[1])
tmp = path.with_suffix(path.suffix + ".tmp")
with ZipFile(path, "r") as source, ZipFile(tmp, "w") as target:
    for entry in source.infolist():
        if entry.filename.startswith("jni/x86/"):
            continue
        target.writestr(entry, source.read(entry.filename))
os.replace(tmp, path)
PY
echo "Saved $(du -h "$OUT" | cut -f1) to $OUT (32-bit x86 removed)"
