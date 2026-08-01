# Clean-room provenance

## Audit boundary

The legacy `PWR I` archive was inspected read-only. File names were inventoried
to locate recurring exercise families, and a small representative sample was
read only to understand intended behaviors and failure modes.

Representative requirements evidence included:

- `functional-programming-main/.../List_3_3/FibonacciTail.scala`;
- `functional-programming-main/.../List_12/Task_1/WelcomeActor.scala`;
- `lab9_solution (unzipped)/MyAbstractList.scala` and `LList.scala`;
- `3rd sem Downloads/lab8/lab8/{Expression,Operation,BiOperation,Value}.scala`.

The archive also contained repeated copies beneath download and backup folders,
plus build output and IDE metadata. File families such as `SumList`, `SplitList`,
`ReplaceNth`, `MirrorTree`, `FindInTree`, and `WordCounter` were used only as a
taxonomy of learning goals.

## Problems the rewrite addresses

- The custom list used runtime casts to `Int` for sorting and returned some
  transformed values in reverse order.
- The expression model was incomplete, mixed package names, and had no total
  evaluation result for malformed input.
- Several examples coupled behavior to `println`, mutable state, actor-system
  shutdown timing, or `Thread.sleep`.
- Recursion examples mixed assertions with applications and used bounded `Int`
  arithmetic for rapidly growing values.
- Identical or near-identical source appeared in multiple downloaded folders.

These observations shaped requirements, not implementation text.

## Clean-room rules applied

1. All production code, tests, prose, scripts, and examples were written anew.
2. No legacy identifiers were retained where they encoded an old implementation
   rather than a general concept.
3. No book, slide deck, handout, archive, generated build output, or binary was
   copied into this repository.
4. Modern behavior was specified as testable contracts before implementation:
   explicit error values, immutable outputs, exhaustive ADTs, and stable ordering.
5. The new MIT license covers only this clean-room work. Unknown legacy rights
   are neither relicensed nor implied.

## Duplicate handling

Repeated legacy directories were not merged file-by-file. One concept is
represented once in the new source tree, with tests serving as the canonical
behavioral record. `scripts/verify-layout.ps1` rejects copied archive formats,
compiled artifacts, and exact duplicate Scala files.

