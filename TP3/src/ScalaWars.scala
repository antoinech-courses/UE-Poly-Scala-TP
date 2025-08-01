
class Person(val name: String){
  private var _age: Int = 0
  def age: Int = _age
  def age_=(newAge: Int): Unit = _age = newAge
  override def toString = s"$name is $age years old"
}

class Human(name: String) extends Person(name){
  override def age_=(newAge: Int): Unit = if newAge > age then super.age = newAge
}

class Robot(name: String, _age: Int) extends Person(name){
  age = _age
}

trait Social{
  var bestFriend: Option[Person] = None
  override def toString: Sring = s"${super.toString} and my best friend is ${bestFriend.getOrElse("no one")}"
}

class SocialRobot(name: String, _age: Int) extends Robot(name, _age), Social