package com.livedata.assignment.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.livedata.assignment.data.local.table.TradeEntity
import com.livedata.assignment.data.local.table.WalletEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface PaperTradingDao {
    @Query("SELECT * FROM wallet WHERE id = :id")
    suspend fun getWallet(id: Int = WalletEntity.SINGLETON_ID): WalletEntity?

    @Query("SELECT * FROM wallet WHERE id = :id")
    fun observeWallet(id: Int = WalletEntity.SINGLETON_ID): Flow<WalletEntity?>

    @Insert
    suspend fun insertWalletIfMissing(wallet: WalletEntity)

    @Update
    suspend fun updateWallet(wallet: WalletEntity)

    @Insert
    suspend fun insertTrade(trade: TradeEntity)

    @Query("SELECT * FROM trades ORDER BY executedAtMillis DESC, id DESC")
    fun observeTrades(): Flow<List<TradeEntity>>
}
