package fplab

enum Expr:
  case Literal(value: BigDecimal)
  case Variable(name: String)
  case Negate(value: Expr)
  case Add(left: Expr, right: Expr)
  case Subtract(left: Expr, right: Expr)
  case Multiply(left: Expr, right: Expr)
  case Divide(left: Expr, right: Expr)

object Expr:
  type Environment = Map[String, BigDecimal]

  def evaluate(
      expression: Expr,
      environment: Environment = Map.empty
  ): Either[LabError, BigDecimal] =
    expression match
      case Literal(value) => Right(value)
      case Variable(name) =>
        environment.get(name).toRight(LabError.UnknownVariable(name))
      case Negate(value) => evaluate(value, environment).map(-_)
      case Add(left, right) =>
        combine(left, right, environment)(_ + _)
      case Subtract(left, right) =>
        combine(left, right, environment)(_ - _)
      case Multiply(left, right) =>
        combine(left, right, environment)(_ * _)
      case Divide(left, right) =>
        for
          numerator <- evaluate(left, environment)
          denominator <- evaluate(right, environment)
          result <-
            if denominator == BigDecimal(0) then Left(LabError.DivisionByZero)
            else Right(numerator / denominator)
        yield result

  private def combine(
      left: Expr,
      right: Expr,
      environment: Environment
  )(operation: (BigDecimal, BigDecimal) => BigDecimal): Either[LabError, BigDecimal] =
    for
      leftValue <- evaluate(left, environment)
      rightValue <- evaluate(right, environment)
    yield operation(leftValue, rightValue)

