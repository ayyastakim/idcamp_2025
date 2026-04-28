package org.example

enum class TrainClass {
    EKONOMI, BISNIS, EKSEKUTIF, PROMO
}

fun main() {
    val jenisTiket = TrainClass.BISNIS

    when (jenisTiket) {
        TrainClass.EKONOMI -> println("Harga tiket Rp50.000")
        TrainClass.BISNIS -> println("Harga tiket Rp100.000")
        TrainClass.EKSEKUTIF -> println("Harga tiket Rp200.000")
        else -> println("Hubungi Customer Service untuk harga tiket Promo ")
    }
}