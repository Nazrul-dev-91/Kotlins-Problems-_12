open class Animal {

    open fun sound() {
        println("The animal makes a sound.")
    }
}
class Dog : Animal() {
    override fun sound() {
        println("Dog Says : Bark! Bark!.")
    }

}

class Cat : Animal() {
    override fun sound() {
        println("Cat Says : Meow! Meow!.")
    }

}

class Cow : Animal() {
    override fun sound() {
        println("Cat Says : Hamba! hambaa!.")
    }

}


fun main() {
    val dog = Dog()
    dog.sound()
    val cat = Cat()
    cat.sound()
    val cow = Cow()
    cow.sound()
}