package com.example.gradecalculator

fun operateOnNumbers(numbers: List<Int>, operation: (Int) -> Int): List<Int> {
    return numbers.map(operation)
}

fun main() {
    val numbers = listOf(1, 2, 3, 4, 5)

    val doubled = operateOnNumbers(numbers) { it * 2 }
    println("Doubled: $doubled")

    val squared = operateOnNumbers(numbers) { it * it }
    println("Squared: $squared")

    val incremented = operateOnNumbers(numbers) { it + 1 }
    println("Incremented: $incremented")
}