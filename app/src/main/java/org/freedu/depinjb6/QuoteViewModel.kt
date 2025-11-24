package org.freedu.depinjb6

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject

@HiltViewModel
class QuoteViewModel @Inject constructor(private val quoteRepository: QuoteRepository) :
    ViewModel() {   // <-- extend ViewModel
    private val _quote = MutableLiveData<Quote>()
    val quote: LiveData<Quote> = _quote

    fun loadQuote() {
        _quote.value = quoteRepository.getRandomQuote()
    }
}