fun main() {
    val bukuKontak : Map<String,String> = mapOf(
        "doni" to "0821",
        "jaka" to "62123",
        "bimo" to "081357"
    )

    println(bukuKontak["doni"])     // mengakses elemen berdasarkan value
    println(bukuKontak.getValue("doni"))     // mengakses elemen berdasarkan value dengan built-in function map

    // perbedaan kedua cara akses elemen map
    println(bukuKontak["dimitri"])  // null
    // println(bukuKontak.getValue("dimitri")) // error

    // menakses seluruh elemen (key dan value) dari map
    println(bukuKontak.keys)
    println(bukuKontak.values)

    // mutable map
    val learningPathAndroid = mutableMapOf(
        80 to "kotlin",
        51 to "belajar membuat aplikasi android pemula",
        14 to "belajar fundamental aplikasi android",
        100 to "android kotlin"
    )

    println(learningPathAndroid)
    learningPathAndroid[80] = "memulai pemrograman dengan kotlin"

    learningPathAndroid.put(352, "belajar pengembangan aplikasi android intermediate")
    learningPathAndroid.put(165, "menjadi android developer expert")

    learningPathAndroid.remove(100)

    println(learningPathAndroid)

    // control flow looping di map
    val learningPathAndroid2 = mutableMapOf(
        80 to "kotlin",
        51 to "belajar membuat aplikasi android pemula",
        14 to "belajar fundamental aplikasi android",
        100 to "android kotlin"
    )
    // cara 1
    for (kodeKelas in learningPathAndroid2.keys) {
        println("kode kelas: $kodeKelas - nama kelas: ${learningPathAndroid2[kodeKelas]}")
    }
    // cara 2
    for ((kodeKelas, namakelas) in learningPathAndroid2) {
        println("kode kelas: $kodeKelas - nama kelas: $namakelas")
    }

    // challenge
    val dataIbuKota : MutableMap<String, String> = mutableMapOf(
        "indonesia" to "nusantara",
        "jepang" to "tokyo",
        "prancis" to "paris",
        "india" to "new delhi",
        "brazil" to "brasilia"
    )

    println("daftar nama negara dan ibukotanya:")

    for (namaNegara in dataIbuKota.keys) {
        println("- $namaNegara : ${dataIbuKota[namaNegara]}")
    }

    val negaraDicari = "jepang"
    val hasilIbuKota: String? = dataIbuKota[negaraDicari]

    if (hasilIbuKota != null) {
        println("ibukota dari $negaraDicari adalah $hasilIbuKota")
    } else {
        println("negara $negaraDicari tidak ditemukan")
    }

    println("menambahkan ibukota negara thailand")
    dataIbuKota.put("thailand", "bangkok")

    println("daftar nama negara dan ibukotanya:")

    for (namaNegara in dataIbuKota.keys) {
        println("- $namaNegara : ${dataIbuKota[namaNegara]}")
    }
}