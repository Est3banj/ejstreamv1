package com.esteban.ejtream.data.repository.impl

import com.esteban.ejtream.data.models.Product
import com.esteban.ejtream.data.repository.ProductRepository

class InMemoryProductRepository : ProductRepository {
    private val items = listOf(
        Product(1, "Canva Premium 1 mes", 2000.0, "1 Pantalla(s) · 30 Día(s)", available = 58),
        Product(2, "Canva Premium 6 meses", 10000.0, "1 Pantalla(s) · 30 Día(s)", available = 5),
        Product(3, "ChatGPT Premium", 25000.0, "1 Pantalla(s) · 30 Día(s)", available = 1),
        Product(4, "Crunchyroll", 2000.0, "5 Pantalla(s) · 30 Día(s)", available = 20),
        Product(5, "Disney Estándar sin anuncios", 3500.0, "1 Pantalla(s) · 30 Día(s)", available = 12)
    )

    override fun getAll(): List<Product> = items

    override fun search(query: String): List<Product> =
        if (query.isBlank()) items
        else items.filter { it.name.contains(query, ignoreCase = true) }
}