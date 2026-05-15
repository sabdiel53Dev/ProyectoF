package edu.itvo.sales.domain.usecase.customer

import edu.itvo.sales.domain.repository.CustomerRepository
import javax.inject.Inject

class DeleteCustomerUseCase @Inject constructor(
    private val repository: CustomerRepository
) {

    suspend operator fun invoke(id: Int) {
        repository.deleteCustomer(id)
    }
}