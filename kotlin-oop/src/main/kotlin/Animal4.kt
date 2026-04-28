package org.example

class Animal4(val name: String, val weight: Double, val age: Int, val isMammal: Boolean)

fun main() {
    val dicodingCat = Animal4("Dicoding Miaw", 4.2, 2, true)
    println("nama: ${dicodingCat.name}, berat: ${dicodingCat.weight}, usia: ${dicodingCat.age}, mamalia: ${dicodingCat.isMammal}")

}