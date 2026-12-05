#!/usr/bin/env bash
set -euo pipefail

appium --address 127.0.0.1 --port 4723 --log appium.log --log-level info &
APPIUM_PID=$!
trap 'kill "$APPIUM_PID" 2>/dev/null || true; wait "$APPIUM_PID" 2>/dev/null || true' EXIT

echo "Waiting for Appium server..."
for attempt in $(seq 1 60); do
  if curl --fail --silent "$APPIUM_URL/status" >/dev/null 2>&1; then
    echo "Appium server is ready."
    mvn -B -f pom.xml test
    exit 0
  fi
  if ! kill -0 "$APPIUM_PID" 2>/dev/null; then
    echo "Appium process exited unexpectedly:"
    cat appium.log
    exit 1
  fi
  sleep 2
done

echo "Appium server did not become ready in time:"
cat appium.log
exit 1
