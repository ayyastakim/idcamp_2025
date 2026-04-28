package com.dicoding.exam.exam4

private fun main() {
    val petrolCar = Car("Honda", 2018)
    val evCar = ElectricCar("BYD", 2025, 60)

    println(petrolCar.getCarInfo())
    println(evCar.getCarInfo())
}
