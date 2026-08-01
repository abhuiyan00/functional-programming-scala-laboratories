# Functional Programming Scala Laboratories

A clean-room Scala 3 portfolio project that turns a fragmented set of university
exercises into a small, coherent laboratory for functional programming. The
project is intentionally dependency-light: production code uses only the Scala
standard library, while deterministic tests use MUnit.

The build pins Scala **3.3.8 LTS**, JVM **21**, and MUnit **1.3.4**. The language
choice follows the official [Scala 3.3.8 LTS announcement](https://scala-lang.org/news/3.3.8/);
the test setup follows the [Scala CLI testing guide](https://scala-cli.virtuslab.org/docs/commands/test/)
with the current [published MUnit artifact](https://repo1.maven.org/maven2/org/scalameta/munit_3/1.3.4/).

## Guided tour

| Stop | Module | What it demonstrates |
| --- | --- | --- |
| 1 | `Recursion` | Total APIs, tail recursion, `BigInt`, Euclid's algorithm |
| 2 | `FunctionalList` | A recursive algebraic data type, folds, maps, filters, type-safe sorting |
| 3 | `ImmutableCollections` | Order-preserving transformations over standard immutable collections |
| 4 | `Expr` | An expression ADT and a stack-safe-to-reason-about `Either` evaluation boundary |
| 5 | `Tree` | Structural recursion, folds, mapping, mirroring, traversal |
| 6 | `TeamMember` | Accumulating domain validation without exceptions or partial objects |
| 7 | `DeterministicConcurrency` | Parallel execution with input-order results and explicit failures |

Start with [`docs/CONCEPT_MAP.md`](docs/CONCEPT_MAP.md) to connect each concept
to its implementation and test evidence. Design trade-offs are recorded in
[`docs/DESIGN_NOTES.md`](docs/DESIGN_NOTES.md).

## Run it

Prerequisites:

- Java 21
- Scala CLI available as `scala-cli`

```bash
scala-cli test .
scala-cli run . --main-class fplab.runLaboratories
```

Expected demonstration output:

```text
fibonacci(10) = 55
sorted custom list = List(1, 1, 2, 3)
expression result = 42
tree in-order = List(1, 2, 3)
```

On Windows PowerShell, verify the exact project pins and installed commands first:

```powershell
& ./scripts/verify-toolchain.ps1
& ./scripts/verify-layout.ps1
```

The GitHub Actions workflow runs the layout check, compile, tests, and the demo
on a clean Java 21 runner.

## Why this is a rewrite

The source archive contains repeated downloads, compiled build output, partial
solutions, Scala 2-era application patterns, unchecked casts, and actor examples
whose correctness depends on sleeps and console timing. Copying that archive
would preserve ambiguity rather than demonstrate engineering judgment.

This repository retains only the reusable learning goals:

- recursion and tail-recursion;
- algebraic data types and exhaustive pattern matching;
- immutable list and tree transformations;
- explicit error handling and validation;
- deterministic concurrency boundaries.

Every implementation and test here was written anew. See
[`docs/CLEAN_ROOM_PROVENANCE.md`](docs/CLEAN_ROOM_PROVENANCE.md) for the audit
boundary and exclusions.

## Repository map

```text
.
|-- project.scala                 # pinned Scala CLI configuration
|-- src/main/scala/fplab          # clean-room implementations and demo
|-- src/test/scala/fplab          # deterministic MUnit suites
|-- docs                          # concept map, design, provenance
|-- scripts                       # toolchain and structure verification
|-- assets                        # reproducible capture guide, no generated binaries
`-- .github/workflows/ci.yml      # compile, test, demo
```

## Engineering guarantees

- Public operations represent expected failures with `Either` or validated
  result values rather than `null`, unchecked casts, or sentinel numbers.
- Collection APIs preserve input order unless their name explicitly says they
  sort or reverse.
- Concurrent tasks may finish in any order, but returned results always line up
  with their input positions.
- Tests avoid wall-clock timing, randomness, network access, and shared global
  execution contexts.
- Archived books, slides, binaries, and unverifiable legacy source are excluded.

## License and provenance

New work is MIT-licensed. The license does not claim rights over the legacy
archive used to identify exercise themes; see [`NOTICE`](NOTICE).
