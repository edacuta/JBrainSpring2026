import org.scalatest.funsuite.AnyFunSuite
import scala.util.{Try, Success, Failure}

class ParserTest extends AnyFunSuite {

    test("basic") {
        val input = "1, 2, 3, 4"
        val result = Parse.parse(input)
        assertResult(Success(List(1, 2, 3, 4)))(result)
    }

    test("empty") {
        val input = ""
        val result = Parse.parse(input)
        assertResult(Success(List()))(result)
    }
    test("one") {
        val input = "1"
        val result = Parse.parse(input)
        assertResult(Success(List(1)))(result)
    }
    test("two") {
        val input = "1, 2"
        val result = Parse.parse(input)
        assertResult(Success(List(1, 2)))(result)
    }
    test("many") {
        val input = "1, 2, 3, 4, 5, 6, 7"
        val result = Parse.parse(input)
        assertResult(Success(List(1, 2, 3, 4, 5, 6, 7)))(result)
    }
    test("invalid input") {
        val input = "1, 8"
        val result = Parse.parse(input)
        assert(result.isFailure)
    }
}