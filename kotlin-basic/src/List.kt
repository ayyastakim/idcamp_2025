fun main() {
    // how to initialize list collection
    val numberList: List<Int> = listOf(1,2,3,4,5)
    val stringList: List<String> = listOf("dicoding", "bandung", "indonesia")
    val charList: List<Char> = listOf('A', 'B', 'C')
    val anyList: List<Any> = listOf('a', "kotlin", 3, true)

    // type inference of list collection
    val numberList2 = listOf(1,2,3,4,5)
    println(numberList2)
    println(numberList2.size)
    val stringList2 = listOf("dicoding", "bandung", "indonesia")
    println(stringList2)
    val charList2 = listOf('A', 'B', 'C')
    println(charList2)
    val anyList2 = listOf('a', "kotlin", 3, true)
    println(anyList2)

    val listOfNumber = listOf(4, 5, 88)
    println(listOfNumber[0])
    println(listOfNumber[1])
    println(listOfNumber[2])
    // println(listOfNumber[3])    // error: out of bounds for length of list (3)

    // mutable list
    val mutableListOfNumber : MutableList<Int> = mutableListOf(4,5,88)
    println(mutableListOfNumber)
    val anyMutableListOfNumber = mutableListOf('a', "kotlin", 3, true)
    println(anyMutableListOfNumber)

    anyMutableListOfNumber[3] = false       // mengubah elemen list index 3
    println(anyMutableListOfNumber)

    anyMutableListOfNumber.add('d')     // menambah element list ke posisi akhir
    println(anyMutableListOfNumber)
    anyMutableListOfNumber.add(1,"love") // menambah element list ke posisi index 1
    println(anyMutableListOfNumber)

    anyMutableListOfNumber.remove('a')    // menghapus element list berdasarkan element
    println(anyMutableListOfNumber)
    anyMutableListOfNumber.removeAt(0)       // menghapus element list pada index 0
    println(anyMutableListOfNumber)

    val nameList = listOf("dicoding", "indonesia", "dico", "coding")

    for (name in nameList) {
        println(name)
    }

    for (name in nameList) {
        if (name == "coding") {
            println("happyCoding")
            break
        }
    }

    val array = arrayOf("kotlin", "java")
    array[0] = "dart"
//    array.add("javascript") // error

    val list = listOf("kotlin", "dart")
//    list[0] = "dart"
//    list.add("javascript")

    val mutableList = mutableListOf("kotlin", "java")
    mutableList[0] = "dart"
    mutableList.add("javascript")

    // challenge
    val daftarhadir : List<String> = listOf("Aulia", "Bayu", "Citra", "Doni", "Eka")
    val namaDicari1 = "Bayu"
    val namaDicari2 = "Bima"

    println("Daftar Mahasiswa yang hadir hari ini:")
    for (nama in daftarhadir) {
        println("- $nama")
    }

    for (nama in daftarhadir) {
        if (namaDicari1 in nama) {
            println("$namaDicari1 hadir di kelas hari ini.")
        }
    }
    for (nama in daftarhadir) {
        if (namaDicari2 !in nama) {
            println("$namaDicari2 tidak hadir.")
            break
        }
    }

}