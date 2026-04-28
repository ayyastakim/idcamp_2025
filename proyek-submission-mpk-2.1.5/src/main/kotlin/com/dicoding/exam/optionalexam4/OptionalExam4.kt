package com.dicoding.exam.optionalexam4

// TODO
fun getMiddleCharacters(string: String): String {

    val panjangString = string.length
    val indexTengah = panjangString / 2

    return if (panjangString % 2 == 0) {
        // jika panjang string genap, ambil 2 karakter tengah
        string.substring(indexTengah - 1, indexTengah + 1)
    } else {
        // jika panjang string ganjil, ambil 1 karakter tengah
        string.substring(indexTengah, indexTengah + 1)
    }
}