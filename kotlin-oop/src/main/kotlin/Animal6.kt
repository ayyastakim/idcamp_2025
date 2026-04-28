package org.example

class Animal6(val name: String, val weight: Double, val age: Int, val isMammal: Boolean) {

    constructor(name: String, weight: Double, age: Int) : this(name, weight, age, false)
}

fun main() {
    val dicodingCat = Animal6("Dicoding Miaw", 4.2, 2, true)
    println("nama: ${dicodingCat.name}, berat: ${dicodingCat.weight}, usia: ${dicodingCat.age}, mamalia: ${dicodingCat.isMammal}")

    val dicodingBird = Animal6("Dicoding Tweet", 0.5, 1)
    println("nama: ${dicodingBird.name}, berat: ${dicodingBird.weight}, usia: ${dicodingBird.age}, mamalia: ${dicodingBird.isMammal}")
}