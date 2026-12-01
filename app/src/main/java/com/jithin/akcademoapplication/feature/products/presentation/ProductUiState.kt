package com.jithin.akcademoapplication.feature.products.presentation

import com.jithin.akcademoapplication.feature.products.domain.model.Product

sealed interface ProductUiState {
    data object Loading : ProductUiState
    data class Success(
        val products: List<Product>,
        val categories: List<String> = emptyList(),
        val selectedCategory: String = "All"
    ) : ProductUiState
    data class Error(val message: String) : ProductUiState
    data object Empty : ProductUiState
}
