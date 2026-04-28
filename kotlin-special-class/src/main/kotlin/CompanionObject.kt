package org.example

class Student(val name: String) {
    companion object {
        const val academy = "Dicoding Academy"

        fun printAcademyInfo() {
            println("Siswa berasal dari $academy")
        }
    }
}

fun main() {
    println(Student.academy)
    println(Student.printAcademyInfo())
}