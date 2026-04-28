package org.example

enum class Color(val hexValue: Int) {
    RED(0xFF0000),
    GREEN(0x00FF00),
    BLUE(0x0000FF)
}

fun main() {
    val color: Color = Color.RED
    println(color)
    println(color.hexValue)
    println(color.hexValue.toString(16))

    // built-in function: values
    val colors: Array<Color> = Color.values()
    for (color in colors) {
        println(color)
    }

    // built-in function: valueOf
    val color2: Color = Color.valueOf("RED")
    println("color is $color2")

    // built-in property: ordinal
    val color3: Color = Color.GREEN
    println("Position $color3 is ${color3.ordinal}")

    val colorIndex = Color.GREEN.ordinal
    val color4 = Color.values()[colorIndex]
    println(color4)
}