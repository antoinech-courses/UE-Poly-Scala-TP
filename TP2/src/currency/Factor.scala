package currency

import scala.language.implicitConversions

implicit class Factor(val value: Double) extends AnyVal {
  def *(that: Account): Account = {
    new Account(that.amount * value, that.currency)
  }
}
