package com.esteban.ejtream.data.repository

import com.esteban.ejtream.data.models.Product

interface ProductRepository {
    fun getAll(): List<Product>
    fun search(query: String): List<Product>
}