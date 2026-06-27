package com.trevor.moneymanager.data.models

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "accounts")
data class Account(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val name: String,
    val accountType: String, // "checking", "savings", "credit", etc.
    val balance: Double,
    val currency: String = "USD"
)
