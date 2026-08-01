package fplab

class TreeSuite extends munit.FunSuite:
  private val tree = Tree.Node(
    2,
    Tree.leaf(1),
    Tree.Node(4, Tree.leaf(3), Tree.Empty)
  )

  test("size, depth, and in-order traversal share structural semantics"):
    assertEquals(tree.size, 4)
    assertEquals(tree.depth, 3)
    assertEquals(tree.inOrder, List(1, 2, 3, 4))

  test("mapping preserves shape"):
    val mapped = tree.map(value => s"n=$value")
    assertEquals(mapped.size, tree.size)
    assertEquals(mapped.inOrder, List("n=1", "n=2", "n=3", "n=4"))

  test("mirror is an involution and reverses in-order traversal"):
    assertEquals(tree.mirror.inOrder, tree.inOrder.reverse)
    assertEquals(tree.mirror.mirror, tree)

  test("contains and exists work for hits and misses"):
    assert(tree.contains(3))
    assert(!tree.contains(99))
    assert(tree.exists(_ % 2 == 0))

  test("empty tree operations are total"):
    val empty = Tree.Empty
    assertEquals(empty.size, 0)
    assertEquals(empty.depth, 0)
    assertEquals(empty.inOrder, Nil)
    assertEquals(empty.mirror, Tree.Empty)

