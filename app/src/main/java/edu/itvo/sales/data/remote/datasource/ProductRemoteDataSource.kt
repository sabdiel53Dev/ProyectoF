package edu.itvo.sales.data.remote.datasource

import edu.itvo.sales.data.remote.api.ProductApiService
import edu.itvo.sales.data.remote.dto.ProductDto
import javax.inject.Inject

class ProductRemoteDataSource @Inject constructor(
    private val api: ProductApiService
) {

    suspend fun findProductByCode(code: String): ProductDto {
        return api.findProductByCode(code)
    }
    suspend fun saveProduct(product: ProductDto): ProductDto {
        return api.saveProduct(product).data
    }
    suspend fun updateProduct(product: ProductDto): ProductDto {
        return api.updateProduct(product.code, product).data
    }
    suspend fun getProducts(): List<ProductDto> {
        return api.getProducts().data
    }
    suspend fun deleteProduct(code: String) {
        api.deleteProduct(code)
    }
}