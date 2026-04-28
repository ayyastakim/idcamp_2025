package org.example

open class Animal10(val name: String) {
    open fun eat() {
        println("$name sedang makan!")
    }
}

class Cat3(pName: String) : Animal10(pName) {
    override fun eat() {
        // parent object
        super.eat()
       // overriding function
        println("$name sedang makan ikan!")
    }
}

fun main() {
    val dicodingCat = Cat3("Dicoding Miaw")
    dicodingCat.eat()
}