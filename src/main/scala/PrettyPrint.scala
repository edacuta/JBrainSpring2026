import scala.util.{Try, Success, Failure}

object PrettyPrint {
    def prettyString(result: Try[List[Int]]): String = result match {
        case Success(nums) => nums.mkString(", ")
        case Failure(err)  => "failed: " ++ err.getMessage
    }
}