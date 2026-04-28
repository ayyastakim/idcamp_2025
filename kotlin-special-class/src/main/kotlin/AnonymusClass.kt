package org.example

interface IFly{
    fun fly()
}

class Bird : IFly {
    override fun fly() {
        println("The bird flying")
    }
}

fun flyWithWings(bird : IFly) {
    bird.fly()
}

fun main() {
    flyWithWings(Bird())

    // anonymus class
    flyWithWings(object : IFly {
        override fun fly() {
            println("The bird flying")
        }
    })
}