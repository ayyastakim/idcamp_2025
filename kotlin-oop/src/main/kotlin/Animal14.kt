package org.example

abstract class Animal14(var name: String, var weight: Double, var age: Int, var isCarnivore: Boolean) {

    fun eat() {
        println("$name sedang makan!")
    }

    fun sleep() {
        println("$name sedang tidur!")
    }

    abstract fun talk()
}

class Cat5(pName: String, pWeight: Double, pAge: Int, pIsCarnivore: Boolean) : Animal14(pName, pWeight, pAge, pIsCarnivore) {
    override fun talk() {
        println("Miaww!")
    }
}

fun main() {
    val dicodingCat = Cat5("Dicoding Miaw", 5.0, 2, true)
    dicodingCat.eat()
    dicodingCat.talk()

    // val dicodingCat2 = Animal14()    // error: tidak dapat membuat objek dari abstract class
}