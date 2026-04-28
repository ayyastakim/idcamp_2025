package org.example

open class Animal9(val name: String, val weight: Double, val age: Int, val isCarnivore: Boolean) {

    open fun eat() {
        println("$name sedang makan!")
    }

    fun sleep() {
        println("$name sedang tidur!")
    }
}

class Cat2(pName: String, pWeight: Double, pAge: Int, pIsCarnivore: Boolean, val furColor: String, val numberOfFeet: Int)
    : Animal9(pName, pWeight, pAge, pIsCarnivore) {

    fun playWithHuman() {
        println("$name sedang bermain bersama manusia!")
    }

    // overriding function
    override fun eat() {
        println("$name sedang makan ikan!")
    }
}

class Fish(pName: String, pWeight: Double, pAge: Int, pIsCarnivore: Boolean, val scaleColor: String, val numberOfFin: Int)
    : Animal9(pName, pWeight, pAge, pIsCarnivore) {

    fun swim() {
        println("$name sedang berenang di air")
    }
}

fun main() {
    val dicodingCat = Cat2("Dicoding Miaw", 3.2, 2, true, "Brown", 4)
    dicodingCat.eat()

    val dicodingFish = Fish("Dicoding Fish", 4.2, 3, true, "Blue", 2)
    dicodingFish.eat()

}