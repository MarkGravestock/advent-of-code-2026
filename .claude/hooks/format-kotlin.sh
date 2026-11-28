#!/usr/bin/env bash
# PostToolUse hook: auto-format after an agent edits a Kotlin file, so style drift
# can't happen. Unfixable ktlint violations are fed back to the agent (exit 2).
input=$(cat)

case "$input" in
  *'.kt"'* | *'.kts"'*) ;;
  *) exit 0 ;;
esac

cd "${CLAUDE_PROJECT_DIR:-.}" || exit 0

if ! output=$(./gradlew spotlessApply --quiet --console=plain 2>&1); then
  echo "$output" >&2
  exit 2
fi
