// extension function return not type (Unit)
fun Int.printInt() {
    println("Nilai bilangan bulat: $this")
}

// extension property
val Int.slice: Int
    get() = this / 2

fun main() {
    val number1 = 20
    number1.printInt()  // Nilai bilangan bulat: 20
    10.printInt()   // Nilai bilangan bulat: 10

    println(10.plusThree()) // output: 13

    println(10.slice)   // output : 5
}

// extension function return type
fun Int.plusThree() : Int {
    return this + 3
}