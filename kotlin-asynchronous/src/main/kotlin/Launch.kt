import kotlinx.coroutines.*
import javax.print.attribute.standard.PrinterLocation

fun main() {
    println("Start")

    runBlocking {
        launch {
            delay(1000)
            println("Coroutine 1 completed")
        }

        launch {
            delay(2000)
            println("Coroutine 2 completed")
        }
    }

    println("End")
}