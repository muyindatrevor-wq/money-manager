package com.trevor.moneymanager.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "budgets")
data class Budget(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val category: String,
    val limit: Double,
    val spent: Double = 0.0,
    val month: Int,
    val year: Int
)
