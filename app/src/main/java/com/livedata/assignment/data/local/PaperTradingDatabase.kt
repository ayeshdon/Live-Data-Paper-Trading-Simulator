package com.livedata.assignment.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.livedata.assignment.data.local.dao.PaperTradingDao
import com.livedata.assignment.data.local.table.TradeEntity
import com.livedata.assignment.data.local.table.WalletEntity

@Database(
    entities = [WalletEntity::class, TradeEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class PaperTradingDatabase : RoomDatabase() {
    abstract fun paperTradingDao(): PaperTradingDao
}
