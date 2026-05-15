package edu.itvo.sales.data.local.mapper

import edu.itvo.sales.data.local.entity.ProductEntity
import edu.itvo.sales.domain.model.Product

fun ProductEntity.toDomain(): Product {
    return Product(
        code,
        description,
        category,
        price,
        stock,
        taxable
    )
}

fun Product.toEntity(): ProductEntity {
    return ProductEntity(
        code,
        description,
        category,
        price,
        stock,
        taxable
    )
}