import org.scalatest.funsuite.AnyFunSuite
import scala.util.{Try, Success, Failure}

class CPUTest extends AnyFunSuite {

  test("basic") {
    val st = State(10, 0, 0, 0)
    val pr = Array(5, 0, 5, 1, 5, 4)
    val expected = Success(List(0, 1, 2))
    val result = CPU.run(st, pr)
    assertResult(expected)(result)
  }
  test("basic jump") {
    val st = State(2024, 0, 0, 0)
    val pr = Array(0,1,5,4,3,0)
    val expected = Success(List(4,2,5,6,7,7,7,7,3,1,0))
    val result = CPU.run(st, pr)
    assertResult(expected)(result)
  }
  test("example1") {
    val st = State(3729, 0, 0, 0)
    val pr = Array(0, 1, 5, 4, 3, 0)
    val expected = Success(List(0, 4, 2, 1, 4, 2, 5, 6, 7, 3, 1, 0))
    val result = CPU.run(st, pr)
    assertResult(expected)(result)
  }
  test("example2") {
    val st = State(8642024, 0, 0, 0)
    val pr = Array(0, 3, 5, 4, 3, 0)
    val expected = Success(List(5,7, 6, 5, 7, 0, 4, 0))
    val result = CPU.run(st, pr)
    assertResult(expected)(result)
  }
}
