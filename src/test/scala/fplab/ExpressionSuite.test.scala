package fplab

class ExpressionSuite extends munit.FunSuite:
  test("nested expressions evaluate exhaustively"):
    val expression = Expr.Multiply(
      Expr.Add(Expr.Literal(5), Expr.Literal(2)),
      Expr.Subtract(Expr.Literal(10), Expr.Literal(4))
    )

    assertEquals(Expr.evaluate(expression), Right(BigDecimal(42)))

  test("variables and negation use an explicit environment"):
    val expression = Expr.Add(Expr.Variable("balance"), Expr.Negate(Expr.Literal(8)))
    val environment = Map("balance" -> BigDecimal(50))

    assertEquals(Expr.evaluate(expression, environment), Right(BigDecimal(42)))

  test("a missing variable is a typed error"):
    assertEquals(
      Expr.evaluate(Expr.Variable("missing")),
      Left(LabError.UnknownVariable("missing"))
    )

  test("division by zero is a typed error"):
    val expression = Expr.Divide(Expr.Literal(42), Expr.Literal(0))
    assertEquals(Expr.evaluate(expression), Left(LabError.DivisionByZero))

  test("the first failing branch is returned without evaluating an unsafe divide"):
    val expression = Expr.Add(
      Expr.Variable("missing"),
      Expr.Divide(Expr.Literal(1), Expr.Literal(0))
    )

    assertEquals(
      Expr.evaluate(expression),
      Left(LabError.UnknownVariable("missing"))
    )

