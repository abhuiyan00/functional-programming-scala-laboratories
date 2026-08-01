# Reproducible capture guide

No screenshot is committed until it can be recreated from a clean checkout.
This prevents stale output, machine-specific paths, and personal information from
becoming portfolio assets.

## Capture 1: test evidence

1. Open a terminal at the repository root with a neutral theme and at least
   120 columns.
2. Run `scala-cli test .`.
3. Capture from the command through the final passing-suite summary.
4. Save as `assets/tests-passing.png` after cropping usernames and absolute paths.
5. Suggested alt text: "MUnit suites passing for recursion, immutable data,
   expressions, trees, validation, and deterministic concurrency."

## Capture 2: guided demo

1. Run `scala-cli run . --main-class fplab.runLaboratories`.
2. Capture the four deterministic output lines.
3. Save as `assets/guided-demo.png`.
4. Suggested alt text: "Scala 3 demo showing Fibonacci, typed list sorting,
   expression evaluation, and tree traversal."

## Acceptance checklist

- The visible command and output match the current README.
- No user name, home directory, token, unrelated tab, or notification is visible.
- The image is PNG, legible at 100% zoom, and under 500 KB after lossless cleanup.
- README references are added only in the same change as the verified image.

