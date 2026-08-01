package fplab

import scala.annotation.tailrec

object Recursion:
  def factorial(n: Int): Either[LabError, BigInt] =
    if n < 0 then Left(LabError.NegativeInput("n", n))
    else
      @tailrec
      def loop(current: Int, accumulator: BigInt): BigInt =
        if current <= 1 then accumulator
        else loop(current - 1, accumulator * current)

      Right(loop(n, BigInt(1)))

  def fibonacci(n: Int): Either[LabError, BigInt] =
    if n < 0 then Left(LabError.NegativeInput("n", n))
    else
      @tailrec
      def loop(remaining: Int, current: BigInt, next: BigInt): BigInt =
        if remaining == 0 then current
        else loop(remaining - 1, next, current + next)

      Right(loop(n, BigInt(0), BigInt(1)))

  def power(base: BigInt, exponent: Int): Either[LabError, BigInt] =
    if exponent < 0 then Left(LabError.NegativeInput("exponent", exponent))
    else
      @tailrec
      def loop(remaining: Int, factor: BigInt, accumulator: BigInt): BigInt =
        if remaining == 0 then accumulator
        else if remaining % 2 == 0 then
          loop(remaining / 2, factor * factor, accumulator)
        else
          loop(remaining - 1, factor, accumulator * factor)

      Right(loop(exponent, base, BigInt(1)))

  def gcd(left: BigInt, right: BigInt): BigInt =
    @tailrec
    def loop(a: BigInt, b: BigInt): BigInt =
      if b == 0 then a else loop(b, a % b)

    loop(left.abs, right.abs)

  def sum(values: List[Int]): Long =
    @tailrec
    def loop(remaining: List[Int], accumulator: Long): Long =
      remaining match
        case Nil          => accumulator
        case head :: tail => loop(tail, accumulator + head)

    loop(values, 0L)

