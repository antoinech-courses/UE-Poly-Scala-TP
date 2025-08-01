package rational

object Test {
  var r1: Rational = new Rational(1) + new Rational(2)
  var r2 = new Rational(3,5)

  def main(args: Array[String]): Unit = {
    System.out.println(r1)
    System.out.println(r1 * r2)
  }
}