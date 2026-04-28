package org.example.lambda_argument

// standar function
fun count(valueA: Int, valueB: Int): Int {
    return valueA + valueB
}

fun main() {
    // function type and lambda
    val sum: (Int, Int) -> Int = { valueA: Int, valueB: Int -> valueA + valueB }
    val hasil = sum(10, 10)
    println("hasil: $hasil")

    // function reference(::) -> kode menjadi lebih ringkas dan memory menjadi lebih efisien.
    val sum2: (Int, Int) -> Int = ::count
    val hasil2 = sum2(10,20)
    println("hasil: $hasil2")
}