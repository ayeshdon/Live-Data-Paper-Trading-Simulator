package com.livedata.assignment.data.local

import androidx.room.withTransaction
import javax.inject.Inject

class RoomTransactionRunner @Inject constructor(
    private val database: PaperTradingDatabase,
) : DatabaseTransactionRunner {
    override suspend fun run(block: suspend () -> Unit) {
        database.withTransaction { block() }
    }
}
