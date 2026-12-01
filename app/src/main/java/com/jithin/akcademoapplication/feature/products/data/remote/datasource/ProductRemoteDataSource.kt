package com.jithin.akcademoapplication.feature.products.data.remote.datasource

import com.jithin.akcademoapplication.feature.products.data.remote.dto.ProductDto

interface ProductRemoteDataSource {
    suspend fun getProducts(): List<ProductDto>
}
