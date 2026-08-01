# Concept map

The laboratories are ordered from small recursive functions to effects at the
edge. Each row names the property a reviewer can verify rather than merely the
syntax being demonstrated.

| Concept | Implementation | Observable property | Test evidence |
| --- | --- | --- | --- |
| Total recursive API | `Recursion.factorial`, `fibonacci`, `power` | Negative domains return `Left`; valid results use `BigInt` | `RecursionSuite` |
| Tail recursion | `Recursion` helpers | Large inputs do not consume one stack frame per element | `RecursionSuite` |
| Euclid's algorithm | `Recursion.gcd` | Signs do not affect the non-negative greatest common divisor | `RecursionSuite` |
| Recursive ADT | `FunctionalList` | `Empty` and `Cons` are the only states; matches are exhaustive | `FunctionalListSuite` |
| Fold-derived behavior | `FunctionalList.map`, `filter`, `reverse` | Operations preserve encounter order | `FunctionalListSuite` |
| Type-class sorting | `FunctionalList.insertionSort` | Any element with an `Ordering` can be sorted; no numeric cast | `FunctionalListSuite` |
| Immutable collection transforms | `ImmutableCollections` | Merge, split, replace, count, and sieve return new values | `ImmutableCollectionsSuite` |
| Expression ADT | `Expr` | Every expression constructor has an evaluation branch | `ExpressionSuite` |
| Explicit evaluation errors | `Expr.evaluate` | Missing variables and division by zero are data, not thrown exceptions | `ExpressionSuite` |
| Structural tree fold | `Tree.fold` | Size, depth, traversal, search, map, and mirror share one recursive model | `TreeSuite` |
| Accumulated validation | `TeamMember.validate` | Independent field problems are returned together | `DomainSuite` |
| Controlled effect boundary | `DeterministicConcurrency.traverse` | Tasks execute asynchronously while result positions remain deterministic | `ConcurrencySuite` |
| Failure isolation | `TaskFailure` | One failed task becomes an indexed `Left` and does not discard peer results | `ConcurrencySuite` |

## Learning path

```text
recursive function
    -> recursive data type
    -> fold and immutable transformation
    -> domain algebra and explicit errors
    -> effectful execution with a deterministic return contract
```

The path deliberately keeps production dependencies at zero. This makes the
standard-library semantics visible before a future extension introduces a
larger functional effects ecosystem.

