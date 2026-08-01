package fplab

import java.util.concurrent.Executors
import scala.concurrent.Await
import scala.concurrent.ExecutionContext
import scala.concurrent.duration.DurationInt

class ConcurrencySuite extends munit.FunSuite:
  test("parallel traversal preserves input order"):
    withExecutionContext: executionContext =>
      given ExecutionContext = executionContext
      val future =
        DeterministicConcurrency.traverse(Vector(3, 1, 2))(value => value * value)
      val result = Await.result(future, 3.seconds)

      assertEquals(result, Vector(Right(9), Right(1), Right(4)))

  test("one task failure is isolated and indexed"):
    withExecutionContext: executionContext =>
      given ExecutionContext = executionContext
      val future =
        DeterministicConcurrency.traverse(Vector(1, 2, 3)): value =>
          if value == 2 then throw IllegalArgumentException("boom")
          else value * 2
      val result = Await.result(future, 3.seconds)

      assertEquals(
        result,
        Vector(
          Right(2),
          Left(TaskFailure(1, "2", "boom")),
          Right(6)
        )
      )

  test("empty traversal completes with an empty result"):
    withExecutionContext: executionContext =>
      given ExecutionContext = executionContext
      val future = DeterministicConcurrency.traverse(Vector.empty[Int])(_ + 1)
      val result = Await.result(future, 3.seconds)

      assertEquals(result, Vector.empty)

  private def withExecutionContext[A](body: ExecutionContext => A): A =
    val executor = Executors.newFixedThreadPool(3)
    val executionContext = ExecutionContext.fromExecutorService(executor)
    try body(executionContext)
    finally executionContext.shutdown()
