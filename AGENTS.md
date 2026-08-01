# Contributor Agent Guide

This file applies to the entire repository.

## Working agreement

1. Treat the repository as a clean-room rewrite. Do not paste legacy exercises,
   course handouts, books, slides, compiled output, or downloaded archives.
2. Keep production code on Scala 3.3.8 LTS and Java 21 unless a documented,
   repository-wide upgrade changes `project.scala`, CI, and the README together.
3. Prefer immutable values, total functions, exhaustive matches, and explicit
   error values. Do not introduce `null`, unchecked casts, `Thread.sleep`, or
   mutable global execution contexts.
4. Put deterministic MUnit evidence next to every behavior change.
5. Run `scala-cli test .` and both scripts in `scripts/` before hand-off. If the
   Scala toolchain is absent, report that limitation and still run the layout
   verifier.

## Definition of done

- The clean build compiles without warnings that indicate unsafe behavior.
- All tests pass repeatedly without network, clock, or scheduler assumptions.
- Public behavior is explained in the guided tour or concept map.
- Provenance and exclusions remain accurate.

