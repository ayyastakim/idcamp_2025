package org.example

class Animal11(
    val name: String,
    val weight: Double,
    val age: Int,
    private val isMammal: Boolean) {

    fun eat() {
        println("$name sedang makan!")
    }

    fun test() {
        println("mamalia: $isMammal")
        sleep()
    }

    private fun sleep() {
        println("$name sedang tidur!")
    }
}

fun main() {
    val dicodingCat = Animal11("Dicoding Miaw", 4.2, 2, true)
    dicodingCat.test()

}
