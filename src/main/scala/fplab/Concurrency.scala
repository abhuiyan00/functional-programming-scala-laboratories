package fplab

import scala.concurrent.ExecutionContext
import scala.concurrent.Future
import scala.util.control.NonFatal

final case class TaskFailure(index: Int, input: String, message: String) derives CanEqual

object DeterministicConcurrency:
  def traverse[A, B](
      inputs: Vector[A]
  )(task: A => B)(using executionContext: ExecutionContext): Future[Vector[Either[TaskFailure, B]]] =
    Future.traverse(inputs.zipWithIndex): (input, index) =>
      Future(task(input))
        .map[Either[TaskFailure, B]](result => Right(result))
        .recover:
          case NonFatal(error) =>
            val message = Option(error.getMessage).getOrElse(error.getClass.getSimpleName)
            Left(TaskFailure(index, String.valueOf(input), message))

