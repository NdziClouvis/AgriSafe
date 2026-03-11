package com.example.gradecalculator

data class Course(val title: String, val credits: Int)
data class Student(val name: String, val courses: List<Course>)

fun main() {
    val math = Course("Mathematics", 3)
    val physics = Course("Physics", 4)
    val cs = Course("Computer Science", 5)

    val alice = Student("Alice", listOf(math, cs))
    val bob = Student("Bob", listOf(physics, cs))

    val students = listOf(alice, bob)

    for (student in students) {
        println("${student.name} is taking:")
        for (course in student.courses) {
            println(" - ${course.title} (${course.credits} credits)")
        }
    }
}