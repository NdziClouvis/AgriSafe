package com.example.gradecalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

data class Student(val name: String, val score: Int?)

fun calculateGrade(score: Int?): String {
    return when {
        score == null -> "N/A"
        score >= 90 -> "A"
        score >= 80 -> "B"
        score >= 70 -> "C"
        score >= 60 -> "D"
        else -> "F"
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                GradeCalculatorUI()
            }
        }
    }
}

@Composable
fun GradeCalculatorUI() {
    val students = listOf(
        Student("Alice", 95),
        Student("Bob", 82),
        Student("Charlie", null),
        Student("Diana", 47)
    )

    Column(modifier = Modifier.padding(16.dp)) {
        Text("Grade Calculator", style = MaterialTheme.typography.headlineMedium)
        Spacer(modifier = Modifier.height(8.dp))
        for (s in students) {
            Text("${s.name}: ${calculateGrade(s.score)}")
        }
    }
}