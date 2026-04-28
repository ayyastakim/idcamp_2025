package org.example

interface IFly {
    fun fly()
    val numberOfWings: Int
}

class Bird(override val numberOfWings: Int /*cara kedua override property*/) : IFly {
    // override val numberOfWings = 2   // cara pertama override property
    override fun fly() {
        println("I fly with $numberOfWings wings")
    }
}

fun main() {
    val dicodingBird = Bird(2)
    dicodingBird.fly()
}