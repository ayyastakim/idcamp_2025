fun main() {

    // filter
    val angka = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    val genap = angka.filter { it % 2 == 0 }    // [2, 4, 6, 8, 10]
    println("bilangan genap: $genap")

    // filterNot
    val ganjil = angka.filterNot { it % 2 == 0 }    // [1, 3, 5, 7, 9]
    println("bilangan ganjil: $ganjil")

    // map
    val numberList = listOf(1, 2, 3, 4, 5)
    val multipiedList = numberList.map { it * 5 }   // [5, 10, 15, 20, 25]
    println(multipiedList)

    // firstOrNull
    val numberList2 = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
    val firstOddNumber = numberList2.firstOrNull { it % 2 == 1 }    // 1
    println(firstOddNumber)
    val numberEleven = numberList2.firstOrNull { it == 11 }     // null
    println(numberEleven)

    // lastOrNull
    val lastOddNumber = numberList2.lastOrNull { it % 2 == 1 }  // 9
    println(lastOddNumber)
    val numberEleven2 = numberList2.lastOrNull { it == 11 }     // null
    println(numberEleven2)

    // sorted (ascending)
    val kotlinChar = listOf('k', 'o', 't', 'l', 'i', 'n')
    val ascendingSort = kotlinChar.sorted()     // [i, k, l, n, o, t]
    println(ascendingSort)

    // sorted (descending)
    val listOfNumber = listOf(10, 10, 1, 2, 5, 1, 47, 2)
    val descendingSort = listOfNumber.sortedDescending()    // [47, 10, 10, 5, 2, 2, 1, 1]
    println(descendingSort)

    // count
    val totalElementInList = listOfNumber.count()
    println(totalElementInList)      // Output: 8
    val totalOddElementList = listOfNumber.count { it % 2 == 0 }
    println(totalOddElementList)    // Output: 4

    // sum
    val numberList3 = listOf(1,2,3,4,5,6,7,8,9,10)
    val total = numberList3.sum()   // total: 55
    println(total)
}