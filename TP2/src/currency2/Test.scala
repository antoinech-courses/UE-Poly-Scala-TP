package currency2

import currency2.Currency.double2Locale

object Test {
  def main(args: Array[String]): Unit = {
    var a1 = new Account(10, Dollar)
    var a2 = new Account(10, Euro)
    var a3 = a1 + a2
    System.out.println(a3)

    System.out.println(a3 + 10)

    System.out.println(10 + a3)
    System.out.println(0.1 * a1)

  }
}
