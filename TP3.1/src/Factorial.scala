import scala.annotation.tailrec

def fact(n: BigInt): BigInt = {
  if (n == 0) 1
  else n * fact(n - 1)
}

def fact2(n: BigInt): BigInt = {
  @tailrec
  def _fact(n: BigInt, a: BigInt): BigInt = {
    if (n == 0) a
    else _fact(n - 1, n * a)
  }
  _fact(n, 1)
}

object Hello{
  def main(args: Array[String]): Unit = {
    println(fact2(10000))
    println(fact(100))
  }
}