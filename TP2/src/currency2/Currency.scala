package currency2

import scala.language.implicitConversions

trait Currency{
  val name: String
}

class CurrencyImpl(val name: String) extends Currency{
  override def toString: String = name
}

object Euro extends CurrencyImpl("EUR")
object Dollar extends CurrencyImpl("USD")
object Yen extends CurrencyImpl("JPY")

object Currency {
  val dollarExchangeRate = Map(Euro -> 0.944318, Dollar -> 1.0, Yen -> 148.82651)
  val euroExchangeRate = Map(Euro -> 1.0, Dollar -> 1.05956, Yen -> 166.485)
  val yenExchangeRate = Map(Euro -> 0.006008, Dollar -> 0.00672, Yen -> 1.0)

  val exchangeRate = Map(Euro -> euroExchangeRate, Dollar -> dollarExchangeRate, Yen -> yenExchangeRate)

  val locale = Euro
  implicit def double2Locale(d: Double): Account = new Account(d, locale)
  //implicit def double2Factor(d: Double): Factor = new Factor(d)


  def main(args: Array[String]): Unit = {
    System.out.println(Euro)
    System.out.println(Dollar)
    System.out.println(Yen)
    System.out.println(exchangeRate)
    System.out.println(exchangeRate(Euro)(Dollar))
  }
}
