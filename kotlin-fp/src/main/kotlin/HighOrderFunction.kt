package org.example

// Menggunakan Fungsi sebagai Parameter
fun printResult(valueA: Int, valueB: Int, sum: (Int, Int) -> Int) {
    val result = sum(valueA, valueB)
    println("hasil: $result")
}

fun main() {

    val penjumlahan: (Int, Int) -> Int = { valueA: Int, valueB: Int -> valueA + valueB }
    printResult(10, 10, penjumlahan)

    // memberikan lambda secara langsung sebagai argumen untuk parameter sum:
    printResult(10, 10, { valueA: Int, valueB: Int ->
        valueA + valueB
    })

    // bentuk sintaks yang banyak digunakan developer karena dirasa lebih mudah dibaca:
    printResult(10, 10) { valueA: Int, valueB: Int ->
        valueA + valueB
    }
}