package com.dicoding.exam.optionalexam2

// TODO
fun minAndMax(number: Int): Int {
    // mengubah number menjadi List<Int> berisi tiap digit
    val digits = number.toString().map { it.toString().toInt() }

    // mencari digit terkecil dan terbesar
    val minDigits = digits.minOrNull() ?: 0
    val maxDigits = digits.maxOrNull() ?: 0

    // mengembalikan nilai penjumlahan digit terkecil dan terbesar
    return minDigits + maxDigits
}
