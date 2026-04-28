package org.example.lambda_argument

class Cat(val name: String,var age: Int, var owner: String) {
    fun meow() {
        println("$name is meowing!")
    }

    fun eat() {
        println("$name is eating!")
    }
}

fun main() {
    var nullableCat: Cat? = null

    var age = nullableCat?.let {
        it.age++
        println("hai ${it.name}, selamat ulang tahun ke-${it.age}")
        it.age
    }
    println("umur kucing sekarang: $age")

    println("==============================")

    nullableCat = Cat("miska", 2, "selena")

    age = nullableCat?.let {
        it.age++
        println("hai ${it.name}, selamat ulang tahun ke-${it.age}")
        it.age
    }
    println("umur kucing sekarang: $age")
}