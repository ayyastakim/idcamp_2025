package org.example.lambda_receiver

class Cat2(val name: String, var age: Int, var owner: String) {
    fun meow() {
        println("$name is meowing!")
    }

    fun eat() {
        println("$name is eating!")
    }
}

fun main() {
    val nullableCat = Cat2("miska", 2, "selena")

    val age = with(nullableCat) {
        println("hai, ${this.name}")
        println("selamat ulang tahun ke-${this.age+1}")
        this.age++
    }
    println("umur kucing sekarang: $age")
}