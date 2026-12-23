#!/usr/bin/env bash
# Builds from an already mapped client; neither downloads nor redistributes dependencies.
set -euo pipefail
cd "$(dirname "$0")"
: "${MC_INTER:?Supply Babric intermediary Beta 1.7.3 client JAR}"
: "${LOADER:?Supply Babric Fabric Loader JAR}"
: "${MIXIN:?Supply Sponge Mixin JAR}"
: "${LWJGL:?Supply LWJGL 2 core JAR}"
: "${MODMENU:?Supply compatible ModMenu Babric JAR}"
for input in "$MC_INTER" "$LOADER" "$MIXIN" "$LWJGL" "$MODMENU"; do
  [[ -f "$input" ]] || { printf 'Missing build input: %s\n' "$input" >&2; exit 1; }
done
classpath="$MC_INTER:$LOADER:$MIXIN:$LWJGL:$MODMENU"
jdk="${JDK_BIN:+$JDK_BIN/}"
mkdir -p build
work=$(mktemp -d ./build/.stage.XXXXXXXX)
trap 'rm -rf -- "$work"' EXIT
mkdir "$work/classes" "$work/tests"
shopt -s globstar nullglob
sources=(src/main/java/**/*.java)
"${jdk}javac" --release 8 -encoding UTF-8 -proc:none -cp "$classpath" -d "$work/classes" "${sources[@]}"
cp -R src/main/resources/. "$work/classes/"
"${jdk}javac" --release 8 -encoding UTF-8 -proc:none -cp "$work/classes:$classpath" -d "$work/tests" tests/Checks.java tests/LightChecks.java
for test in Checks LightChecks; do
  "${jdk}java" -cp "$work/classes:$work/tests:$classpath" "babrichud.$test"
done
"${jdk}jar" cf "$work/mod.jar" -C "$work/classes" .
mv "$work/mod.jar" build/babric-hud-1.3.0.jar
printf 'Built %s\n' build/babric-hud-1.3.0.jar
