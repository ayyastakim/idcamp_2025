package com.dicoding.exam.optionalexam3

// TODO
fun manipulateString(str: String, int: Int): String {
    // mengambil huruf dan angka dari String
    val textPart = str.filter { it.isLetter() }     // hanya huruf
    val digitPart = str.filter { it.isDigit() }     // hanya angka

    return if (digitPart.isNotEmpty()) {
        val angkaDariString = digitPart.toInt()     // mengubah ke Int
        val hasilKali = angkaDariString * int       // mengalikan dengan input number
        textPart + hasilKali.toString()             // menggabungkan teks + hasil
    } else {
        // jika tidak mengandung angka, gabungkan langsung
        str + int.toString()
    }
}
