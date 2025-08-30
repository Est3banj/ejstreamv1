package com.esteban.ejtream.data.models

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val description: String,
    val screens: Int = 1,
    val days: Int = 30,
    val available: Int
)