package com.livedata.assignment.di

import android.content.Context
import androidx.room.Room
import com.livedata.assignment.data.local.dao.PaperTradingDao
import com.livedata.assignment.data.local.DatabaseTransactionRunner
import com.livedata.assignment.data.local.PaperTradingDatabase
import com.livedata.assignment.data.local.RoomTransactionRunner
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun providePaperTradingDatabase(
        @ApplicationContext context: Context,
    ): PaperTradingDatabase =
        Room.databaseBuilder(
            context,
            PaperTradingDatabase::class.java,
            DATABASE_NAME,
        ).build()

    @Provides
    fun providePaperTradingDao(database: PaperTradingDatabase): PaperTradingDao =
        database.paperTradingDao()

    @Provides
    fun provideDatabaseTransactionRunner(
        runner: RoomTransactionRunner,
    ): DatabaseTransactionRunner = runner

    private const val DATABASE_NAME = "paper_trading.db"
}
