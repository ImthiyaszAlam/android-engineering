package com.imthiyas.debouncedsearch.domain.repo

import com.imthiyas.debouncedsearch.data.dto.SearchResponse
import com.imthiyas.debouncedsearch.domain.repo.dto.SearchResult

interface SearchRepo {

    suspend fun search(query: String): List<SearchResult>
}