package com.justonedev.speakio.data.repositories

import android.content.Context
import com.google.firebase.crashlytics.buildtools.reloc.com.google.common.reflect.TypeToken
import com.google.gson.Gson
import com.justonedev.speakio.data.model.QuoteDto
import com.justonedev.speakio.domain.entity.Quote
import com.justonedev.speakio.domain.repository.QuoteRepository
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject


class QuoteRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context
) : QuoteRepository {

    override suspend fun getQuotes(): List<Quote> {
        val json = context.assets.open("quotes.json").bufferedReader().use { it.readText() }
        val type = object : TypeToken<List<QuoteDto>>() {}.type
        val dtoList: List<QuoteDto> = Gson().fromJson(json, type)
        return dtoList.map { it.toQuote() }
    }
}

