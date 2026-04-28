package org.example

class Animal3 (name: String, weight: Double, age: Int, isMammal: Boolean) {
    val name: String
    val weight: Double
    val age: Int
    val isMammal: Boolean

    init {
        this.name = name
        this.weight = if (weight < 0) 0.1 else weight
        this.age = if (age < 0) 0 else age
        this.isMammal = isMammal
    }
}

fun main() {
    val dicodingCat = Animal3("Dicoding Miaw", 4.2, 2, true)
    println("nama: ${dicodingCat.name}, berat: ${dicodingCat.weight}, usia: ${dicodingCat.age}, mamalia: ${dicodingCat.isMammal}")
}