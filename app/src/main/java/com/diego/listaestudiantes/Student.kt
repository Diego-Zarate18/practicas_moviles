package com.diego.listaestudiantes

data class Student(
    val id: Int,
    val name: String,
    val description: String,
    val imageUrl: String
)

val students = listOf(
    Student(1, "Diego", "Sed", "https://example.com/image2.jpg"),
    Student(2, "Emma", "Hambre", "https://example.com/image2.jpg"),
    Student(3, "Fátima", "Sueño", "https://example.com/image3.jpg"),
    Student(4, "Diego", "Sed", "https://example.com/image2.jpg"),
    Student(5, "Emma", "Hambre", "https://example.com/image2.jpg"),
    Student(6, "Fátima", "Sueño", "https://example.com/image3.jpg")
)