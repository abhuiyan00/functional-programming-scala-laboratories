package fplab

import scala.annotation.tailrec

object ImmutableCollections:
  def alternateMerge[A](left: List[A], right: List[A]): List[A] =
    @tailrec
    def loop(
        remainingLeft: List[A],
        remainingRight: List[A],
        reversedResult: List[A]
    ): List[A] =
      (remainingLeft, remainingRight) match
        case (leftHead :: leftTail, rightHead :: rightTail) =>
          loop(leftTail, rightTail, rightHead :: leftHead :: reversedResult)
        case (Nil, remainder) => reversedResult.reverse ::: remainder
        case (remainder, Nil) => reversedResult.reverse ::: remainder

    loop(left, right, Nil)

  def splitAlternating[A](values: List[A]): (List[A], List[A]) =
    val (reversedEven, reversedOdd) =
      values.zipWithIndex.foldLeft((List.empty[A], List.empty[A])):
        case ((even, odd), (value, index)) =>
          if index % 2 == 0 then (value :: even, odd)
          else (even, value :: odd)

    (reversedEven.reverse, reversedOdd.reverse)

  def replaceAt[A](
      values: List[A],
      index: Int,
      replacement: A
  ): Either[LabError, List[A]] =
    val size = values.size
    if index < 0 || index >= size then
      Left(LabError.IndexOutOfBounds(index, size))
    else
      val (prefix, suffix) = values.splitAt(index)
      Right(prefix ::: replacement :: suffix.tail)

  def countOccurrences[A](values: List[A]): Map[A, Int] =
    values.foldLeft(Map.empty[A, Int]): (counts, value) =>
      counts.updatedWith(value): current =>
        Some(current.getOrElse(0) + 1)

  def isSorted[A](values: List[A])(comesBeforeOrEqual: (A, A) => Boolean): Boolean =
    values.zip(values.drop(1)).forall(comesBeforeOrEqual.tupled)

  def primesUpTo(limit: Int): Vector[Int] =
    if limit < 2 then Vector.empty
    else
      @tailrec
      def sieve(candidates: List[Int], primes: Vector[Int]): Vector[Int] =
        candidates match
          case Nil => primes
          case prime :: remainder =>
            sieve(remainder.filter(_ % prime != 0), primes :+ prime)

      sieve((2 to limit).toList, Vector.empty)

