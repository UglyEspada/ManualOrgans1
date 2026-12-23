#!/bin/sh
set -eu
if ! command -v gradle >/dev/null 2>&1; then
  echo 'Install Gradle 4.x and JDK 8, then run this script again.' >&2
  exit 1
fi
./gradlew setupDecompWorkspace
./gradlew clean build
printf 'Built: %s\n' "$(find build/libs -name '*.jar' -maxdepth 1 -print -quit)"
