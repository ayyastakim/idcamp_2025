package org.example

fun interface IFly2{
    fun fly()
}

class Bird2 : IFly2 {
    override fun fly() {
        println("The bird flying")
    }
}

fun flyWithWings2(bird : IFly2) {
    bird.fly()
}

fun main() {
    flyWithWings2(Bird2())

    // function interface / single abstraction method (sam)
    flyWithWings2 {
        println("The bird flying")
    }
}