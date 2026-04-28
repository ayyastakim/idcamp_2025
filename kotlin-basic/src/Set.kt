fun main() {
    val integerSet: Set<Int> = setOf(1, 2, 4, 2, 1, 5)
    println(integerSet)

    val setA = setOf(1, 2, 4, 2, 1, 5)
    val setB = setOf(1, 2, 4, 5)

    println(setA)
    println(setB)
    println(setA == setB)
    // setA.add(1) // error

    // mutable set
    val mutableSet = mutableSetOf(1, 2, 4, 2, 1, 5)
    println(mutableSet)

    mutableSet.add(6)
    mutableSet.remove(1)

    println(mutableSet)

    // for loop in set

    val anotherMutableSet = mutableSetOf(5, 10, 1, 7, 8, 5)

    for (number in 1..5) {
        if (number in anotherMutableSet) {
            println(number)
        }
    }

    // challenge
    val emailPendaftar = listOf(
        "alice@gmail.com",
        "bob@gmail.com",
        "charlie@gmail.com",
        "alice@gmail.com",
        "diana@gmail.com"
    )

    val emailTerdaftar = mutableSetOf<String>()

    for (i in 0..4) {
        if (emailPendaftar[i] in emailTerdaftar) {
            println("Email '${emailPendaftar[i]}' sudah tedaftar. Pendaftaran ditolak")
        } else {
            emailTerdaftar.add(emailPendaftar[i])
            println("Email '${emailPendaftar[i]}' berhasil didaftarkan.")
        }
    }

    println("Daftar email yang sudah terdaftar:")
    for (i in emailTerdaftar) {
        println(i)
    }
}