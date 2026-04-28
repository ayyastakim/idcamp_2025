package org.example

// conventional function
fun jumlah(valueA: Int, valueB: Int) : Int {
    return valueA + valueB
}

fun main() {
    println(jumlah(10, 10))

    // function type
    val penjumlahan : (Int, Int) -> Int = {valueA: Int, valueB: Int -> valueA + valueB}
    println(penjumlahan(10,10))

    // lambda (type inference of function type)
    val penjumlahan2 = {valueA: Int, valueB: Int -> valueA + valueB}
    val hasil = penjumlahan2(10,10)
    println("hasil: $hasil")
}