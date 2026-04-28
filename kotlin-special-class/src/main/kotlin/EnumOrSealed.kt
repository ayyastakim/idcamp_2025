package org.example

enum class Result2 (var message: String) {
    SUCCESS("Success..."),
    ERROR("Error..."),
    LOADING("Loading...")
}

data class anotherUser(val name: String, val age: Int)

sealed class Result3 {
    data class Success(val dataUser: anotherUser) : Result3()
    data class Error(var message: String) : Result3()
    object Loading : Result3()
}

fun main() {
    val result1 = Result2.ERROR
    result1.message = "Gagal"
    println(result1.message)

    val result2 = Result2.ERROR
    println(result2.message)

    val result3 = Result3.Error("Oops!")
    result3.message = "Gagal!"
    println(result3.message)

    val result4 = Result3.Error("Oops!")
    println(result4.message)
}