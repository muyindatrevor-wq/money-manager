package com.trevor.moneymanager.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val amount: Double,
    val category: String,
    val transactionType: String, // "income" or "expense"
    val date: Long = System.currentTimeMillis(),
    val accountId: Int
)
