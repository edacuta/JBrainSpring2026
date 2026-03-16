import scala.annotation.tailrec
import scala.util.{Failure, Success, Try}

object Parse {
  def split(inp : String): Try[List[Int]] = Try {
    val trimmed = inp.trim
    if (trimmed.isEmpty) 
    then Nil
    else trimmed.split(",").toList.map(_.trim.toInt)
  }

  def check(list: List[Int]): Boolean = list match {
    case Nil => true
    case x :: xs => (x >= 0 && x <= 7)&& check(xs)
  }
  def parse(inp: String): Try[List[Int]] = for {
    list <- split(inp)
    _ <- if check(list) then Success(()) else Failure(new IllegalArgumentException("Invalid input"))
  } yield list
}
