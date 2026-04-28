package org.example.lambda_argument

class Cat4(val name: String,var age: Int, var owner: String) {
    fun meow() {
        println("$name is meowing!")
    }

    fun eat() {
        println("$name is eating!")
    }
}

fun main() {
    // also merupakan sebuah lambda argument sehingga ia memungkinkan object-nya untuk dinamai.
    val nullableCat = Cat4("miska", 2, "selena").also { cat3 ->
        cat3.age++
        cat3.owner = "john"
    }

    println("${nullableCat.name} berumur ${nullableCat.age}. pemiliknya adalah ${nullableCat.owner}")
}
