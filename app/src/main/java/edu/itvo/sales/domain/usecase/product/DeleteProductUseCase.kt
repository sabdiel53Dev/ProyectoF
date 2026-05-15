package edu.itvo.sales.domain.usecase.product

import edu.itvo.sales.domain.repository.ProductRepository
import javax.inject.Inject

class DeleteProductUseCase @Inject constructor(
    private val repository: ProductRepository
) {

    suspend operator fun invoke(code: String) {
        repository.deleteProduct(code)
    }

}