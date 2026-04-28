package org.example.lambda_argument

class Cat2(val name: String,var age: Int, var owner: String) {
    fun meow() {
        println("$name is meowing!")
    }

    fun eat() {
        println("$name is eating!")
    }
}

fun main() {
    var nullableCat: Cat2? = null

    // let memungkinkan kita menamai argumen object menjadi cat2 sehingga kode menjadi lebih mudah dimengerti
    var age = nullableCat?.let { cat2 ->
        cat2.age++
        println("hai ${cat2.name}, selamat ulang tahun ke-${cat2.age}")
        cat2.age
    }
    println("umur kucing sekarang: $age")

    println("==============================")

    nullableCat = Cat2("miska", 2, "selena")

    age = nullableCat?.let { cat2 ->
        cat2.age++
        println("hai ${cat2.name}, selamat ulang tahun ke-${cat2.age}")
        cat2.age
    }
    println("umur kucing sekarang: $age")
}