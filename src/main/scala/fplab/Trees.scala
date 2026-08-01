package fplab

enum Tree[+A]:
  case Empty
  case Node(value: A, left: Tree[A], right: Tree[A])

  def fold[B](empty: B)(node: (A, B, B) => B): B =
    this match
      case Empty => empty
      case Node(value, left, right) =>
        node(value, left.fold(empty)(node), right.fold(empty)(node))

  def size: Int = fold(0)((_, leftSize, rightSize) => 1 + leftSize + rightSize)

  def depth: Int = fold(0)((_, leftDepth, rightDepth) => 1 + leftDepth.max(rightDepth))

  def map[B](transform: A => B): Tree[B] =
    fold[Tree[B]](Tree.Empty): (value, left, right) =>
      Tree.Node(transform(value), left, right)

  def mirror: Tree[A] =
    fold[Tree[A]](Tree.Empty): (value, left, right) =>
      Tree.Node(value, right, left)

  def inOrder: List[A] =
    fold(List.empty[A])((value, left, right) => left ++ (value :: right))

  def exists(predicate: A => Boolean): Boolean =
    fold(false)((value, inLeft, inRight) => predicate(value) || inLeft || inRight)

  def contains[B >: A](target: B): Boolean = exists(_ == target)

object Tree:
  def leaf[A](value: A): Tree[A] = Node(value, Empty, Empty)

