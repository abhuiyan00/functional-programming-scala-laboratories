package fplab

class RecursionSuite extends munit.FunSuite:
  test("factorial handles identity, normal, and large values"):
    assertEquals(Recursion.factorial(0), Right(BigInt(1)))
    assertEquals(Recursion.factorial(10), Right(BigInt(3628800)))
    assertEquals(
      Recursion.factorial(25),
      Right(BigInt("15511210043330985984000000"))
    )

  test("factorial rejects a negative domain"):
    assertEquals(
      Recursion.factorial(-1),
      Left(LabError.NegativeInput("n", -1))
    )

  test("fibonacci is exact beyond the Int range"):
    assertEquals(Recursion.fibonacci(0), Right(BigInt(0)))
    assertEquals(Recursion.fibonacci(1), Right(BigInt(1)))
    assertEquals(
      Recursion.fibonacci(100),
      Right(BigInt("354224848179261915075"))
    )

  test("power uses exponentiation by squaring and validates the exponent"):
    assertEquals(Recursion.power(3, 20), Right(BigInt("3486784401")))
    assertEquals(Recursion.power(9, 0), Right(BigInt(1)))
    assertEquals(
      Recursion.power(2, -3),
      Left(LabError.NegativeInput("exponent", -3))
    )

  test("gcd is non-negative and insensitive to input signs"):
    assertEquals(Recursion.gcd(-54, 24), BigInt(6))
    assertEquals(Recursion.gcd(0, 0), BigInt(0))

  test("sum accumulates into Long without overflowing Int"):
    assertEquals(Recursion.sum(List(Int.MaxValue, Int.MaxValue)), 4294967294L)

