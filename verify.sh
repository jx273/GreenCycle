#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
build=$(mktemp -d)
trap 'rm -rf "$build"' EXIT
javac -version
echo "Compiling GreenCycle and regression tests"
find src tests -name '*.java' > "$build/sources"
javac -encoding UTF-8 -d "$build" @"$build/sources"
echo "Running pickup time checks"
java -cp "$build" ui.pages.PickupTimeValidatorTest
