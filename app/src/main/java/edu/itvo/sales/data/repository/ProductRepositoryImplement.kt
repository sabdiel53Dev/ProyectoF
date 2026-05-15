package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow

class ProductRepositoryImplement: ProductRepository {

    override suspend fun saveProduct(product: Product) {
        TODO("Not yet implemented")
    }

    override suspend fun deleteProduct(productCode: String) {
        TODO("Not yet implemented")
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        TODO("Not yet implemented")
    }

    override fun getProducts(): Flow<List<Product>> {
        TODO("Not yet implemented")
    }
}