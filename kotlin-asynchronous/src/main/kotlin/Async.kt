import kotlinx.coroutines.*
import kotlin.system.measureTimeMillis

suspend fun getCapital(): Int {
    delay(1000)
    return 50000
}

suspend fun getIncome(): Int {
    delay(1000)
    return 75000
}

fun main() = runBlocking {

    //  masih sekuensial: meskipun berada di dalam coroutine, eksekusi tetap dilakukan satu per satu
    val timeOne = measureTimeMillis {
        val capital = getCapital()
        val income = getIncome()
        println("your profit is: ${income - capital}")
    }

    // menerapkan proses concurrency menggunakan coroutine builder async
    val timeTwo = measureTimeMillis {
        val capital = async { getCapital() }
        val income = async { getIncome() }
        println("your profit is: ${income.await() - capital.await()}")
    }

    // mengukur waktu eksekusi kedua proses
    println("completed in $timeOne ms vs $timeTwo ms")

}