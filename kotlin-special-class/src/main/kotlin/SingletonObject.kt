package org.example

object CentralLibrary {
    var isOpen = false

    val books = listOf("book1", "book2", "book3")

    fun borrowBookByIndex(index: Int) {
        println("${books[index]} has been borrowed")
    }
}

fun main() {
    val library = CentralLibrary
    val library2 = CentralLibrary

    library2.isOpen = true

    println("library1 - is open: ${library.isOpen}")
    println("library2 - is open: ${library2.isOpen}")

    println(library.books)

    CentralLibrary.borrowBookByIndex(0)
}