package currency2

import scala.annotation.targetName

class Account(val amount: Double, val currency: CurrencyImpl){
  override def toString: String = amount + " " + currency

  @targetName("add")
  def +(that: Account): Account = {
    val exchangeRate: Double = Currency.exchangeRate(that.currency)(currency)
    new Account(amount + that.amount * exchangeRate, currency)
  }
}

extension (i: Double) {
  def *(that: Account): Account = {
    new Account(that.amount * i, that.currency)
  }
}