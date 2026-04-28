package com.dicoding.exam.optionalexam1

// TODO
fun sumOfBigThree(vararg numbers: Int): Int {
    // mengubah data menjadi collection list
    val listAngka = numbers.toList()

    // mengurutkan data dari besar ke kecil
    val angkaUrut = listAngka.sortedDescending()

    // mengambil tiga data pertama
    val tigaBesar = angkaUrut.take(3)

    // menjumlahkan ketiga data pertama
    val hasil = tigaBesar.sum()

    return hasil
}
