package org.example.lambda_receiver

class Cat(val name: String, var age: Int, var owner: String) {
    fun meow() {
        println("$name is meowing!")
    }

    fun eat() {
        println("$name is eating!")
    }
}

fun main() {
    var nulableCat: Cat? = null

    var age = nulableCat?.run {
        this.age++
        println("hai ${this.name}, selamat ulang tahun ke ${this.age}!")
        this.age
    }
    println("umur kucing sekarang: $age")

    println("==============================")

    nulableCat = Cat("miska", 2, "selena")

    age = nulableCat?.run {
        this.age++
        println("hai ${this.name}, selamat ulang tahun ke ${this.age}!")
        this.age
    }
    println("umur kucing sekarang: $age")
}