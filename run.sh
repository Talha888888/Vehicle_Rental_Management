#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")"
if [[ ! -f VehicleRentalManagementSystem.jar ]]; then ./build.sh; fi
java -jar VehicleRentalManagementSystem.jar
