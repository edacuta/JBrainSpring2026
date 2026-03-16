import CPU.Decode.{Combo, Literal}

import java.util.Optional
import scala.annotation.tailrec
import scala.util.{Try, Success, Failure}

object CPU {
  enum Decode{case Literal, Combo}
  def decode(state: State, regime : Decode, i: Int): Try[Int] = regime match {
    case Literal => Success(i)
    case Combo => i match {
      case i if i < 4 => Success(i)
      case 4 => Success(state.x)
      case 5 => Success(state.y)
      case 6 => Success(state.z)
      case _ => Failure(new IllegalArgumentException("Invalid combo value: 7"))
    }
  }
  def perform(state : State, command: Command): Try[(Option[Int], State)] = command match {
    case Command(0, op) => for {
      opval <- decode(state, Combo, command.operand)
      denominator = math.pow(2, opval).toInt
      result = state.x / denominator
    } yield (None, State(result, state.y, state.z, state.rip+2))

    case Command(1, op) => for {
      opval <- decode(state, Literal, command.operand)
      result = state.y ^ opval
    } yield (None, State(state.x, result, state.z, state.rip + 2))
    
    case Command(2, op) => for {
      opval <- decode(state, Combo, command.operand)
      result = opval % 8
    } yield (Some(result), State(state.x, state.y, state.z, state.rip + 2))
    
    case Command(3, op) => for {
      opval <- decode(state, Literal, command.operand)
      result = if state.x == 0 then state.rip + 2 else opval
    } yield (None, State(state.x, state.y, state.z, result))

    case Command(4, op) => {
      val result = state.y ^ state.z
      Success(None, State(state.x, result, state.z, state.rip + 2))
    }

    case Command(5, op) => for {
      opval <- decode(state, Combo, command.operand)
      result = opval % 8
    } yield (Some(result), State(state.x, state.y, state.z, state.rip + 2))

    case Command(6, op) => for {
      opval <- decode(state, Combo, command.operand)
      denominator = math.pow(2, opval).toInt
      result = state.x / denominator
    } yield (None, State(state.x, result, state.z, state.rip + 2))

    case Command(7, op) => for {
      opval <- decode(state, Combo, command.operand)
      denominator = math.pow(2, opval).toInt
      result = state.x / denominator
    } yield (None, State(state.x, state.y, result, state.rip + 2))

    case _ => Failure(new IllegalArgumentException("Invalid instruction: " ++ command.instruction.toString))
  }
  def step(state: State, program: Array[Int]): Try[Option[(Option[Int], State)]] =
    if program.length <= state.rip 
    then Success(None) 
    else if program.length - 1 == state.rip //case if rip+1 is out of bounds
    then Failure(new IllegalArgumentException("Invalid rip = " ++ state.rip.toString))
    else for {
    result <- perform(state, Command(program(state.rip), program(state.rip + 1)))
  } yield Some(result)

  @tailrec
  def run_helper(state: State, program: Array[Int], out: List[Int]): Try[List[Int]] = step(state, program) match {
      case Failure(err) => Failure(err)
      case Success(None) => Success(out)
      case Success(Some((None, st))) => run_helper(st, program, out)
      case Success(Some((Some(i), st))) => run_helper(st, program, i :: out)
    }

  def run(state: State, program: Array[Int]): Try[List[Int]] = run_helper(state, program, Nil).map(_.reverse)
}
