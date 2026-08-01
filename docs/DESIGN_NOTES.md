# Design notes

## Why Scala 3.3.8 LTS and Java 21

The project targets a supported long-term Scala line and the current Java LTS
already present in the migration workstation. Scala CLI directives keep the
compiler, JVM, and test dependency visible in one short file instead of reviving
multiple incomplete sbt and IDE configurations from the archive.

## Errors are values

Expected input problems use `Either[LabError, A]`. Independent domain validation
uses `Either[Vector[ValidationIssue], TeamMember]` so a form can show every issue
in one pass. Unexpected task exceptions are caught only at the asynchronous
boundary and converted to `TaskFailure`; fatal JVM errors are intentionally not
caught.

## Numeric semantics

Factorial, Fibonacci, exponentiation, and greatest-common-divisor examples use
`BigInt`. Their educational inputs grow quickly, so silently overflowing `Int`
would make otherwise-correct recursion misleading. Expression values use
`BigDecimal` for deterministic decimal examples.

## Collection semantics

`FunctionalList` is a small teaching ADT, not an attempted replacement for the
standard library. Its operations are typed and immutable. Sorting requires an
`Ordering`, removing the unsafe numeric cast in the legacy exercise. General
application code should still prefer Scala's standard `List` and `Vector`.

## Concurrency semantics

`DeterministicConcurrency.traverse` accepts an `ExecutionContext` from the caller
instead of owning a global pool. Work may complete in any order, while
`Future.traverse` reconstructs results in input order. Each failure includes its
input index and rendered input, allowing partial success without relying on
console timing, sleeps, or an actor runtime.

The tests create and close a private fixed thread pool. They assert values and
ordering only; they never assert elapsed time or a scheduler interleaving.

## Scope choices

An external effects library, actor framework, and property-testing framework
would all be reasonable follow-up modules. They are omitted here so recruiters
can review the core language ideas without dependency noise or framework-specific
boilerplate.

