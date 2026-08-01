package fplab

class ImmutableCollectionsSuite extends munit.FunSuite:
  test("alternate merge interleaves and then preserves the longer suffix"):
    assertEquals(
      ImmutableCollections.alternateMerge(List(1, 2, 3), List(10, 20)),
      List(1, 10, 2, 20, 3)
    )
    assertEquals(
      ImmutableCollections.alternateMerge(List(1), List(10, 20, 30)),
      List(1, 10, 20, 30)
    )

  test("split alternating is the inverse partition of encounter positions"):
    assertEquals(
      ImmutableCollections.splitAlternating(List("a", "b", "c", "d", "e")),
      (List("a", "c", "e"), List("b", "d"))
    )

  test("replaceAt changes one value without mutating the source"):
    val source = List(1, 2, 3)
    assertEquals(
      ImmutableCollections.replaceAt(source, 1, 99),
      Right(List(1, 99, 3))
    )
    assertEquals(source, List(1, 2, 3))

  test("replaceAt reports negative and upper-bound indexes"):
    assertEquals(
      ImmutableCollections.replaceAt(List(1, 2), -1, 9),
      Left(LabError.IndexOutOfBounds(-1, 2))
    )
    assertEquals(
      ImmutableCollections.replaceAt(List(1, 2), 2, 9),
      Left(LabError.IndexOutOfBounds(2, 2))
    )

  test("occurrence counting and sortedness cover empty and repeated inputs"):
    assertEquals(
      ImmutableCollections.countOccurrences(List("b", "a", "b")),
      Map("a" -> 1, "b" -> 2)
    )
    assert(ImmutableCollections.isSorted(List.empty[Int])(_ <= _))
    assert(ImmutableCollections.isSorted(List(1, 1, 3))(_ <= _))
    assert(!ImmutableCollections.isSorted(List(1, 3, 2))(_ <= _))

  test("sieve returns primes up to an inclusive limit"):
    assertEquals(ImmutableCollections.primesUpTo(1), Vector.empty)
    assertEquals(
      ImmutableCollections.primesUpTo(30),
      Vector(2, 3, 5, 7, 11, 13, 17, 19, 23, 29)
    )

