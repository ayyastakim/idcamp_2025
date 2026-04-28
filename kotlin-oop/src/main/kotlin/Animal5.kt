package org.example

class Animal5(val name: String, val weight: Double, val age: Int, val isMammal: Boolean =true)

fun main() {
    val dicodingCat = Animal5("Dicoding Miaw", 4.2, 2)
    println("nmamalia: ${dicodingCat.isMammal}")
}