package com.imthiyas.debouncedsearch.data

import com.imthiyas.debouncedsearch.data.dto.SearchResponse
import retrofit2.http.Query

interface ApiService {

    suspend fun search(
        @Query("q") query: String
    ): SearchResponse
}