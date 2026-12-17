package com.imthiyas.debouncedsearch.data.dto

data class SearchResponse(

    val item: List<SearchItem>
)

data class SearchItem(
    val id: String,
    val title: String,
    val subtitle: String,
)
