package fplab

@main def runLaboratories(): Unit =
  val fibonacci = Recursion.fibonacci(10).fold(_.toString, _.toString)
  val sorted = FunctionalList(3, 1, 2, 1).insertionSort.toList

  val expression = Expr.Multiply(
    Expr.Add(Expr.Literal(5), Expr.Literal(2)),
    Expr.Literal(6)
  )
  val expressionResult = Expr.evaluate(expression).fold(_.toString, _.toString)

  val tree = Tree.Node(2, Tree.leaf(1), Tree.leaf(3))

  println(s"fibonacci(10) = $fibonacci")
  println(s"sorted custom list = $sorted")
  println(s"expression result = $expressionResult")
  println(s"tree in-order = ${tree.inOrder}")

