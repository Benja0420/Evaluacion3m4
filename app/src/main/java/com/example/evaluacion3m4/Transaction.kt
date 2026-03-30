package com.example.evaluacion3m4

data class Transaction(
    val id: Int,
    val title: String,
    val date: String,
    val amount: Double,
    val isIncome: Boolean
)