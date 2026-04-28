package org.example.lambda_argument

class Cat3(val name: String,var age: Int, var owner: String) {
    fun meow() {
        println("$name is meowing!")
    }

    fun eat() {
        println("$name is eating!")
    }
}

fun main() {
    val nullableCat = Cat3("miska", 2, "selena").also {
        it.age++
        it.owner = "john"
    }

    println("${nullableCat.name} berumur ${nullableCat.age}. pemiliknya adalah ${nullableCat.owner}")
}
