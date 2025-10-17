package com.justonedev.speakio.domain.usecases

import com.justonedev.speakio.domain.entity.Quote
import com.justonedev.speakio.domain.repository.QuoteRepository
import javax.inject.Inject

class GetQuotesUseCase @Inject constructor(
    private val repository: QuoteRepository
) {
    suspend operator fun invoke(): List<Quote> {
        return repository.getQuotes();
    }
}