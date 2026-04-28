package org.example

fun main() {
    val dicodingCat = Animal()

    println("nama: ${dicodingCat.name}")
    println("berat: ${dicodingCat.weight}")
    println("usia: ${dicodingCat.age}")
    println("mamalia: ${dicodingCat.isMammal}")

    dicodingCat.eat()
    dicodingCat.sleep()

    val dicodingCat2 = Animal2("Dicoding Miaw", 4.2, 2, true)
    println("nama: ${dicodingCat2.name}, berat: ${dicodingCat2.weight}, usia: ${dicodingCat2.age}, mamalia: ${dicodingCat2.isMammal}")
}