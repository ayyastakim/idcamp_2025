package org.example

open class Animal13(
    val name: String,
    private val age: Int,
    protected val weight: Double) {

    fun getAge() {
        println("$name berumur $age tahun")
    }
}

class Cat4(pName: String, pAge: Int, pWeight: Double) : Animal13(pName, pAge, pWeight) {
    fun test() {
        // println("$name berumur $age tahun")      // error: age tidak dapat diakses diluar class Animal13
        println("$name memiliki berat $weight kg")
    }
}

fun main() {
    val dicodingCat = Cat4("Dicoding Miaw", 2, 5.0)
    dicodingCat.getAge()
    dicodingCat.test()

    // println("$name berumur $age tahun")          // error: age tidak dapat diakses diluar class Animal13
    // println("$name memiliki berat $weight kg")   // error: weight tidak dapat diakses diluar class Animal13 dan class Cat
}