# Agent guide

Advent of Code 2026 in Kotlin (JVM 25, Gradle, Kotest).

## Guardrails

Deterministic checks decide whether work is done, not review. Before reporting a
change as finished, run:

```
./gradlew check
```

`check` runs, in order of what usually fails first:

| Guardrail | Tool | Fix |
|---|---|---|
| Formatting | ktlint via Spotless (`.editorconfig`) | `./gradlew spotlessApply` — never hand-format |
| Compiler | Kotlin, warnings are errors (`extraWarnings` on) | Fix the warning; do not suppress |
| Lint, complexity, code health | detekt (`config/detekt/detekt.yml`) | Fix the code; do not raise thresholds or add `@Suppress` without asking |
| Tests | Kotest on JUnit 6 | |

A git `pre-commit` hook (`.githooks/pre-commit`) runs `check` and blocks the commit if it fails.
Gradle installs it automatically. Do not bypass it with `--no-verify`; fix the failure instead.

On demand:

- `./gradlew pitest` — mutation testing (`build/reports/pitest`). Use it to check that new
  tests actually assert behaviour: surviving mutants mean the test would pass with broken code.
- `./gradlew koverHtmlReport` — coverage (`build/reports/kover/html`).

## Conventions

- Solutions: `src/main/kotlin/DayNN.kt`; inputs: `src/main/resources/DayNN.txt` and `DayNN_test.txt`.
- Tests: `src/test/kotlin/DayNNTest.kt`, Kotest `FunSpec`. Assert on the example answers from the puzzle,
  not on `shouldNotBe null`.
- Use Kotest property tests (`io.kotest.property`) where a parser or transformation has an obvious invariant.
- Versions live in `gradle/libs.versions.toml` only.
- Prefer idiomatic Kotlin: immutable `val`s and collections, expression bodies, stdlib collection
  operations over manual loops, `require`/`check` for preconditions, no `!!`.
