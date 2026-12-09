package com.livedata.assignment.data.local

interface DatabaseTransactionRunner {
    suspend fun run(block: suspend () -> Unit)
}
