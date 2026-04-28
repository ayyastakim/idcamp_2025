import kotlinx.coroutines.*

fun main() {
    println("Test")
    runBlocking{
        println("Hello")
        delay(2000L)
    }
    println("Another test")
}