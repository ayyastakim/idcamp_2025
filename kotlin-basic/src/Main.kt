import java.text.StringCharacterIterator
import kotlin.math.atan

fun main() {
    saySomething("andi")
    saySomething("budi")
    saySomething("citra")
    saySomething("dedi")
    saySomething("eka")

    // built-in function
    var company = "dicoding"
    println(company.uppercase())

    // call hitungNilai function
    println(hitungNilai(6,4))

    // call hitungDiskon function
    val hargaBarang: Double = 200000.0
    val persenDiskon: Double = 15.0
    hitungDiskon(hargaBarang,persenDiskon)

    // named argument
    val fullname = getfullName(first = "koltin", middle = "is", last = "awesome!")
    println(fullname)
    val anotherText = getfullName(middle = "is", first = "kotlin", last = "awesome!")
    println(anotherText)
//    val anotherText2 = getfullName(middle = "is", "kotlin", "awesome")    // error!

    // default argument
    sapa("andi","Selamat ulang tahun")
    sapa("budi")
//    sapa2("andi") // error!

    // variable arguments
    val number = sumNumbers(10,20,30,40)
    println(number)
    val anotherNumbers = sumNumbers(50,60,70)
    println(anotherNumbers)

    val belanja = totalBelanja(10,20,30,40, name = "dimas")
    println(belanja)
}

fun saySomething(name: String) {
    println("Halo $name!")
    println("Semoga harimu menyenangkan")
}

fun hitungNilai(nilaiA: Int, nilaiB: Int): Int {
    val result = nilaiA + nilaiB
    return result
}

fun hitungDiskon(hargaAwal: Double, persenDiskon: Double): Double {
    val result = hargaAwal - (persenDiskon/100) * hargaAwal
    println("Harga awal: $hargaAwal")
    println("Diskon: $persenDiskon%")
    println("Harga setelah diskon: $result")

    return result
}

fun getfullName(first: String, middle: String, last: String): String {
    return "$first $middle $last"
}

// defaul argument
fun sapa(nama: String, pesan: String = "Selamat datang") {
    println("$pesan, $nama")
}

fun sapa2(pesan: String = "Selamat datang", nama: String) {
    println("$pesan, $nama")
}

fun sumNumbers(vararg number: Int): Int {
    return number.sum()
}

fun totalBelanja(vararg number: Int, name: String): String {
    val total = number.sum()
    return "Total belanja $name: $total"
}