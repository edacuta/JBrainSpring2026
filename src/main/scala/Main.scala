import scala.util.{Try, Success, Failure}

object Main {
  def main(args : Array[String]): Unit = {
    if args.length < 4 then println("Please provide x, y, z, and comma separated input as command line arguments.")
    else if args.length > 4 then println("Too many arguments.")
    else for {
      x <- Try(args(0).toInt)
      y <- Try(args(1).toInt)
      z <- Try(args(2).toInt)
      program <- Parse.parse(args(3)).map(_.toArray)
      initialState = State(x, y, z, 0)
      runresult = CPU.run(initialState, program)
    } yield println(PrettyPrint.prettyString(runresult))
  }
}
