fun main() {
    val numberList = listOf(1,2,3,4,5,6)

    // drop
    val drop = numberList.drop(3)   // [4, 5, 6]
    println(drop)

    // dropLast
    val drop2 = numberList.dropLast(3)  // [1, 2, 3]
    println(drop2)

    // take
    val take = numberList.take(3)   // [1, 2, 3]
    println(take)

    // takeLast
    val take2 = numberList.takeLast(3)  // [4, 5, 6]
    println(take2)

    // slice
    val total = listOf(1,2,3,4,5,6,7,8,9,10)
    val slice = total.slice(3..6)   // [4, 5, 6, 7]
    println(slice)

    // step
    val slice2 = total.slice(3..6 step 2)   // [4, 6]
    println(slice2)

    // distinct
    val total2 = listOf(1,2,1,3,4,5,2,3,4,5)
    val disticnt = total2.distinct()    // [1, 2, 3, 4, 5]
    println(disticnt)

    // distinctBy
    val text = listOf("A", "B", "CC", "DD", "EEE", "F", "GGGG")
    val distinct2 = text.distinctBy { it.length }
    println(distinct2)   // Output: [A, CC, EEE, GGGG]
}