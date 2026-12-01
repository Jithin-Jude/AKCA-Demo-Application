package com.jithin.akcademoapplication.feature.products.domain.usecase

import com.jithin.akcademoapplication.feature.products.domain.model.Product
import com.jithin.akcademoapplication.feature.products.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {
    suspend operator fun invoke(): List<Product> {
        return repository.getProducts()
    }
}
