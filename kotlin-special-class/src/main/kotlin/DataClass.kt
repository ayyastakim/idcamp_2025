package org.example

//class User(val name: String, val age: Int) {
//
//    override fun toString(): String {
//        return "User(name=$name, age=$age)"
//    }
//
//    override fun equals(other: Any?): Boolean {
//        if (this === other) return true
//        if (javaClass != other?.javaClass) return false
//        other as User
//        if  (name != other.name) return false
//        if (age != other.age) return false
//        return true
//    }
//
//    override fun hashCode(): Int {
//        var result = name.hashCode()
//        result = 31 * result + age
//        return result
//    }
//
//    fun copy(name: String = this.name, age: Int = this.age) : User {
//        return User(name, age)
//    }
//
//}

data class User(var name: String, var age: Int)

fun main() {
    val dataUser1 = User("nrohmen", 17)
    val dataUser2 = User("nrohmen", 17)
    val dataUser3 = User("dimas", 24)

    // menampilkan data class
    println(dataUser1)

    // membandingkan value antar object data class
    println(dataUser1.equals(dataUser2))
    println(dataUser1.equals(dataUser3))

    // menyalin data class
    val dataUser4 = dataUser1.copy()
    dataUser1.name = "fikri"

    println(dataUser1)
    println(dataUser4)

    val dataUser5 = dataUser1.copy(age = 20)
    println(dataUser5)

    // destructuring declarations

    val name = dataUser5.component1()   // cara 1
    val age = dataUser5.component2()    // cara 1

    println("My name is $name, I am $age years old")

    val(name2, age2) = dataUser5    // cara 2

    println("My name is $name2, I am $age2 years old")
}