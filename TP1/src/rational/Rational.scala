package rational

import scala.annotation.targetName
import scala.language.implicitConversions

class Rational(private var n: Int, private var d: Int) {
  def this(n: Int) = {
    this(n, 1)
  }

  def setN(i: Int): Unit = {
    n = i
  }

  def setD(i: Int): Unit = {
    d = i
  }

  override def toString: String = n + "/" + d

  @targetName("add")
  def +(that: Rational) = new Rational(n * that.d + that.n * d, d * that.d)

  @targetName("multiply")
  def *(that: Rational) = new Rational(n * that.n, d * that.d)

  @targetName("addInt")
  def +(i: Int) = new Rational(n + i * d, d)
}

object Rational {
  def apply(n: Int, d: Int) = new Rational(n, d)
  def apply(n: Int) = new Rational(n)
  implicit def convert(i: Int): Rational = Rational(i)

  var r1: Rational = Rational(1) + Rational(2)
  var r2: Rational = Rational(3, 5)

  def main(args: Array[String]): Unit = {
    System.out.println(r1)
    System.out.println(r1 * r2)
    System.out.println(Rational(1, 2) + 1)
    System.out.println(1 + Rational(1, 2))
  }
}