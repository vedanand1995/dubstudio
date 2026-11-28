#!/usr/bin/env bash
# Downloads the sherpa-onnx Android runtime (JNI + Kotlin API) into app/libs/.
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p app/libs
URL="https://github.com/k2-fsa/sherpa-onnx/releases/download/v1.13.8/sherpa-onnx-1.13.8.aar"
OUT="app/libs/sherpa-onnx.aar"
echo "Downloading $URL"
curl -fL --retry 3 -o "$OUT" "$URL"
echo "Saved $(du -h "$OUT" | cut -f1) to $OUT"
