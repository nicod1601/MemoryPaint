#!/bin/sh
set -eu

SCRIPT_DIR=$(CDPATH= cd -- "$(dirname -- "$0")" && pwd)
cd "$SCRIPT_DIR"

mkdir -p bin
javac -encoding UTF-8 -d bin @compil.list
exec java -cp bin app.Controleur
