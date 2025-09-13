package com.example.newsappusingchatgpt

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class NewsViewModel: ViewModel() {
    private val _articles= MutableLiveData<List<Article>>()
    val articles: MutableLiveData<List<Article>> get() = _articles

    fun fetchNews(country:String, apikey:String){
        viewModelScope.launch {
            try {
                val response= NewsApiInstance.api.getTopHeadlines(country, apikey)
                println("✅ API Response: $response")
                _articles.postValue(response.articles)
            }catch(e: Exception){
                e.printStackTrace()
                println("❌ Error fetching news: ${e.localizedMessage}")
            }
        }
    }
}