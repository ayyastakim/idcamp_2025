package org.example

// Menggunakan Fungsi sebagai Return Type
fun multiplier(factor: Int): (Int) -> Int {
    return { number -> number * factor }
}

fun main() {

    val multiplyBy5 = multiplier(5)
    val result = multiplyBy5(10)
    println("hasil: $result") // Output: 50

    val multiplyBy10 = multiplier(10)
    val result2 = multiplyBy10(10)
    println("Result: $result2") // Output: 100

    val multiplyBy20 = multiplier(20)
    val result3 = multiplyBy20(10)
    println("Result: $result3") // Output: 200
}