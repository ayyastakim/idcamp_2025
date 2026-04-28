package org.example.lambda_receiver

class Cat3(val name: String, var age: Int, var owner: String) {
    fun meow() {
        println("$name is meowing!")
    }

    fun eat() {
        println("$name is eating!")
    }
}

fun main() {
    val nullableCat = Cat("miska", 2, "selena")

    println("${nullableCat.name} berumur ${nullableCat.age}. pemiliknya adalah ${nullableCat.owner}")

    nullableCat.apply {
        this.age++
        this.owner = "john"
    }

    println("${nullableCat.name} berumur ${nullableCat.age}. pemiliknya adalah ${nullableCat.owner}")

}