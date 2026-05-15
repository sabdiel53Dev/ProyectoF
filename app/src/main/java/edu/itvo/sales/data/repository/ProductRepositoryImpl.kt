package edu.itvo.sales.data.repository

import android.util.Log
import edu.itvo.sales.data.local.datasource.ProductLocalDataSource
import edu.itvo.sales.data.local.mapper.toDomain
import edu.itvo.sales.data.local.mapper.toEntity
import edu.itvo.sales.data.remote.datasource.ProductRemoteDataSource
import edu.itvo.sales.data.remote.mapper.ProductRemoteMapper.toEntity
import edu.itvo.sales.data.remote.mapper.ProductRemoteMapper.toDomain
import edu.itvo.sales.data.remote.mapper.ProductRemoteMapper.toDto
import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val remote: ProductRemoteDataSource,
    private val local: ProductLocalDataSource
) : ProductRepository {

    override fun getProducts(): Flow<List<Product>> = flow {
        try {
            val products = remote.getProducts()
                .map { it.toDomain() }

            local.replaceAll(products.map { it.toEntity() })
        } catch (e: Exception) {
            Log.e("PRODUCTS_ERROR", e.message ?: "Unknown error", e)
        }

        emitAll(
            local.getProducts()
                .map { list -> list.map { it.toDomain() } }
        )
    }

    override suspend fun findProductByCode(productCode: String): Product? {
        val localProduct = local.findProductByCode(productCode)
        if (localProduct != null) {
            return localProduct.toDomain()
        }

        return try {
            val remoteProduct = remote.findProductByCode(productCode)
            local.saveProduct(remoteProduct.toEntity())
            remoteProduct.toDomain()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveProduct(product: Product) {
        val productDto = product.toDto()
        val productEntity = product.toEntity()

        try {
            val isExistingProduct = local.findProductByCode(product.code) != null

            if (isExistingProduct) {
                remote.updateProduct(productDto)
                Log.d("SAVE_PRODUCT", "Producto actualizado en servidor con éxito")
            } else {
                remote.saveProduct(productDto)
                Log.d("SAVE_PRODUCT", "Producto nuevo guardado en servidor con éxito")
            }

        } catch (e: Exception) {
            Log.e("SAVE_PRODUCT_ERROR", "Error remoto: ${e.message}. El cambio se guardará solo en local.")
        } finally {
            local.saveProduct(productEntity)
        }
    }

    override suspend fun deleteProduct(productCode: String) {
        try {
            remote.deleteProduct(productCode)
            local.deleteProduct(productCode)
            Log.d("DELETE_PRODUCT", "Producto $productCode borrado con éxito")
        } catch (e: Exception) {
            Log.e("DELETE_PRODUCT_ERROR", "Fallo al borrar: ${e.message}")
        }
    }
}