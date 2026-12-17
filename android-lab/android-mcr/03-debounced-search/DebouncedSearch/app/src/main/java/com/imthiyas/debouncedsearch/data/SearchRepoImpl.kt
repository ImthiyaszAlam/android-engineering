package com.imthiyas.debouncedsearch.data

import com.imthiyas.debouncedsearch.data.dto.SearchResponse
import com.imthiyas.debouncedsearch.domain.repo.SearchRepo
import com.imthiyas.debouncedsearch.domain.repo.dto.SearchResult
import javax.inject.Inject

class SearchRepoImpl @Inject constructor(private val apiService: ApiService) : SearchRepo {
    override suspend fun search(query: String): List<SearchResult> {
        return apiService.search(query).item.map { item ->
            SearchResult(
                id = item.id,
                title = item.title,
                subtitle = item.subtitle,
            )
        }
    }

}