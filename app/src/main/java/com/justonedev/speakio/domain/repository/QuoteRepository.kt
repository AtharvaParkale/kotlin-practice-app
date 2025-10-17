package com.justonedev.speakio.domain.repository

import com.justonedev.speakio.domain.entity.Quote

interface QuoteRepository {
    suspend fun getQuotes(): List<Quote>
}