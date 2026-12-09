package com.livedata.assignment.data.local.table

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wallet")
data class WalletEntity(
    @PrimaryKey val id: Int = SINGLETON_ID,
    val usdBalance: String = STARTING_USD_BALANCE,
    val btcBalance: String = STARTING_BTC_BALANCE,
) {
    companion object {
        const val SINGLETON_ID = 1
        const val STARTING_USD_BALANCE = "10000.00"
        const val STARTING_BTC_BALANCE = "0.00000000"
    }
}
