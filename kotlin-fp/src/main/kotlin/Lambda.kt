package org.example

fun main() {
    val emailPendaftar = listOf(
        "alice@gmail.com",
        "bob@gmail.com",
        "charlie@gmail.com",
        "alice@gmail.com",
        "diana@gmail.com"
    )

    // for each with lambda
    emailPendaftar.forEach { value ->
        println("value is $value")
    }

    emailPendaftar.forEach { email ->
        println("value is $email")
    }

    // for each indexed with lambda
    emailPendaftar.forEachIndexed { index, email ->
        println("this element is at $index. value is $email")
    }

    // developer umumnya menamai parameter lambda yang tidak digunakan dengan karakter “_”.
    emailPendaftar.forEachIndexed { index, _ ->
        println("this element is at $index")
    }

    // body of lambda tidak hanya memiliki satu baris kode
    val penjumlahan = {valueA: Int, valueB: Int ->
        val nilai = valueA + valueB
        nilai + 100
    }
    val hasil = penjumlahan(10,10)
    println("hasil: $hasil")

    // lambda tidak harus memiliki parameter
    val timer10Detik = {
        val detik = 10.downTo(1)
        for (i in detik) {
            println("hitung mundur: $i detik")
        }
        println("waktu habis")
    }
    timer10Detik()
}