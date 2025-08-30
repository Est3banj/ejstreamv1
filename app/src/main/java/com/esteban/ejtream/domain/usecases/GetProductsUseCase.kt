package com.esteban.ejtream.domain.usecases

import com.esteban.ejtream.data.models.Product
import com.esteban.ejtream.data.repository.ProductRepository

class GetProductsUseCase(private val repo: ProductRepository) {
    operator fun invoke(query: String = ""): List<Product> =
        if (query.isBlank()) repo.getAll() else repo.search(query)
}