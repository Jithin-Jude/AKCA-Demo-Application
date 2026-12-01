package com.jithin.akcademoapplication.feature.products.domain.repository

import com.jithin.akcademoapplication.feature.products.domain.model.Product

interface ProductRepository {
    suspend fun getProducts(): List<Product>
}
