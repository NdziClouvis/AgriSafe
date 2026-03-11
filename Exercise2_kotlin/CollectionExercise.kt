package com.example.gradecalculator

fun main() {
    val fruits = listOf("Apple", "Banana", "Cherry", "Date")
    println("Fruits list: $fruits")

    val numbers = mutableListOf(1, 2, 3, 4, 5)
    numbers.add(6)
    println("Numbers after adding: $numbers")

    val scores = mapOf("Alice" to 95, "Bob" to 82, "Diana" to 47)
    println("Scores map: $scores")

    for ((name, score) in scores) {
        println("$name scored $score")
    }
}