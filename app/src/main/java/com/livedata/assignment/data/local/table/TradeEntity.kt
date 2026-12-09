package com.livedata.assignment.data.local.table

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "trades")
data class TradeEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val side: String,
    val btcAmount: String,
    val priceUsd: String,
    val totalUsd: String,
    val executedAtMillis: Long,
)
