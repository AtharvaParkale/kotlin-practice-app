package com.justonedev.speakio.data.model

import com.justonedev.speakio.domain.entity.Quote

data class QuoteDto(
    val text: String,
    val author: String
) {
    fun toQuote() = Quote(text, author)
}