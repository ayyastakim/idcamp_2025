package org.example

data class User2(val name: String, val age: Int)

sealed class Result {
    data class Success(val dataUser: User2) : Result()
    data class Error(val message: String) : Result()
    object Loading : Result()
}

fun main() {
    val result: Result = Result.Error("Oops!")

    when (result) {
        is Result.Success -> {
            println("Success: ${result.dataUser}")
        }
        is Result.Error -> {
            println("Error: ${result.message}")
        }
        is Result.Loading -> {
            println("Loading...")
        }
    }
}