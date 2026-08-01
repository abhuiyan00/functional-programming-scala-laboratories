package fplab

class FunctionalListSuite extends munit.FunSuite:
  test("construction and conversion preserve order"):
    val values = FunctionalList(1, 2, 3)
    assertEquals(values.toList, List(1, 2, 3))

  test("map, filter, and concat are immutable order-preserving transforms"):
    val original = FunctionalList(1, 2, 3, 4)
    val transformed = original.map(_ * 10).filter(_ >= 30)
    val combined = transformed.concat(FunctionalList(50, 60))

    assertEquals(original.toList, List(1, 2, 3, 4))
    assertEquals(transformed.toList, List(30, 40))
    assertEquals(combined.toList, List(30, 40, 50, 60))

  test("reverse is an involution"):
    val values = FunctionalList("a", "b", "c")
    assertEquals(values.reverse.reverse, values)

  test("insertion sort is stable for equal keys and uses Ordering"):
    final case class Entry(priority: Int, label: String)
    given Ordering[Entry] = Ordering.by(_.priority)

    val values = FunctionalList(
      Entry(2, "second-a"),
      Entry(1, "first"),
      Entry(2, "second-b")
    )

    assertEquals(
      values.insertionSort.toList,
      List(
        Entry(1, "first"),
        Entry(2, "second-a"),
        Entry(2, "second-b")
      )
    )

  test("empty list operations remain total"):
    val empty = FunctionalList.empty[Int]
    assertEquals(empty.map(_ + 1), FunctionalList.Empty)
    assertEquals(empty.filter(_ => true), FunctionalList.Empty)
    assertEquals(empty.toList, Nil)

