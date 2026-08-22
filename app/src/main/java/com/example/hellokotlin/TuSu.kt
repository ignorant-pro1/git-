package com.example.hellokotlin

data class TuSu(
    val id: Int,
    val name: String,
    val description: String,
    val category: String = "",
    val potency: Int = 0
)
