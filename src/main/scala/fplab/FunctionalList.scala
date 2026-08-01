package fplab

import scala.annotation.tailrec

/** A compact recursive list used to teach ADTs and folds. */
enum FunctionalList[+A]:
  case Empty
  case Cons(head: A, tail: FunctionalList[A])

  def prepend[B >: A](value: B): FunctionalList[B] = Cons(value, this)

  def foldLeft[B](initial: B)(combine: (B, A) => B): B =
    @tailrec
    def loop(remaining: FunctionalList[A], accumulator: B): B =
      remaining match
        case Empty            => accumulator
        case Cons(head, tail) => loop(tail, combine(accumulator, head))

    loop(this, initial)

  def reverse: FunctionalList[A] =
    foldLeft[FunctionalList[A]](Empty)((result, value) => Cons(value, result))

  def map[B](transform: A => B): FunctionalList[B] =
    reverse.foldLeft[FunctionalList[B]](Empty): (result, value) =>
      Cons(transform(value), result)

  def filter(predicate: A => Boolean): FunctionalList[A] =
    reverse.foldLeft[FunctionalList[A]](Empty): (result, value) =>
      if predicate(value) then Cons(value, result) else result

  def concat[B >: A](other: FunctionalList[B]): FunctionalList[B] =
    reverse.foldLeft(other)((result, value) => Cons(value, result))

  def insertionSort[B >: A](using ordering: Ordering[B]): FunctionalList[B] =
    def insert(value: B, sorted: FunctionalList[B]): FunctionalList[B] =
      sorted match
        case Empty => Cons(value, Empty)
        case Cons(head, _) if ordering.lt(value, head) => Cons(value, sorted)
        case Cons(head, tail) => Cons(head, insert(value, tail))

    foldLeft[FunctionalList[B]](Empty)((sorted, value) => insert(value, sorted))

  def toList: List[A] =
    reverse.foldLeft(List.empty[A])((result, value) => value :: result)

object FunctionalList:
  def empty[A]: FunctionalList[A] = Empty

  def apply[A](values: A*): FunctionalList[A] =
    values.reverseIterator.foldLeft[FunctionalList[A]](Empty): (result, value) =>
      Cons(value, result)

  def fromList[A](values: List[A]): FunctionalList[A] = apply(values*)
