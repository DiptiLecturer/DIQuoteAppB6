package org.freedu.depinjb6

import jakarta.inject.Inject


interface QuoteRepository {
    fun getRandomQuote(): Quote
}

class QuoteRepositoryImpl@Inject constructor(): QuoteRepository {

    private val quote = listOf(
        Quote("The only way to do great work is to love what you do.", "Steve Jobs"),
        Quote(
            "Success is not final, failure is not fatal: it is the courage to continue that counts.",
            "Winston Churchill"
        ),
        Quote("Believe you can and you're halfway there.", "Theodore Roosevelt"),
        Quote("It always seems impossible until it’s done.", "Nelson Mandela"),
        Quote("Dream big and dare to fail.", "Norman Vaughan"),

        )

    override fun getRandomQuote(): Quote {

        return quote.random()
    }

}