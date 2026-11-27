#!/usr/bin/env bash
# Helper build untuk portfolio app.
# Pakai: ./build.sh [debug|release|test|lint|clean]
set -euo pipefail

ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
export JAVA_HOME="$ROOT/.toolchain/jdk21"
export ANDROID_HOME="$ROOT/.toolchain/sdk"
export ANDROID_SDK_ROOT="$ANDROID_HOME"
export PATH="$JAVA_HOME/bin:$PATH"

TARGET="${1:-debug}"

case "$TARGET" in
  debug)   TASKS=(:app:assembleDebug) ;;
  release) TASKS=(:app:assembleRelease) ;;
  test)    TASKS=(:app:testDebugUnitTest) ;;
  lint)    TASKS=(:app:lintDebug) ;;
  clean)   TASKS=(clean) ;;
  all)     TASKS=(:app:assembleDebug :app:testDebugUnitTest) ;;
  *)       echo "Unknown target: $TARGET" >&2; echo "Usage: $0 [debug|release|test|lint|clean|all]" >&2; exit 1 ;;
esac
shift || true

# Daemon ON (default) supaya build berikutnya jauh lebih cepat.
exec "$ROOT/gradlew" "${TASKS[@]}" "$@"
