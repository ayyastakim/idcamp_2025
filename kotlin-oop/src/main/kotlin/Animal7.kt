package org.example

open class Animal7(val name: String, val weight: Double, val age: Int, val isCarnivore: Boolean) {

    fun eat() {
        println("$name sedang makan!")
    }

    fun sleep() {
        println("$name sedang tidur!")
    }
}

class Cat(pName: String, pWeight: Double, pAge: Int, pIsCarnivore: Boolean, val furColor: String, val numberOfFeet: Int)
    : Animal7(pName, pWeight, pAge, pIsCarnivore) {

    fun playWithHuman() {
        println("$name sedang bermain bersama manusia!")
    }
}

fun main() {
    val dicodingCat = Cat("Dicoding Miaw", 3.2, 2, true, "Brown", 4)

    dicodingCat.eat()
    dicodingCat.playWithHuman()
}