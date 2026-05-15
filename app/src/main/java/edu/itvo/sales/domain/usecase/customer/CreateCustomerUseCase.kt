package edu.itvo.sales.domain.usecase.customer

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import javax.inject.Inject

class CreateCustomerUseCase @Inject constructor(
    private val repository: CustomerRepository
) {

    suspend operator fun invoke(customer: Customer) {
        val existing = repository.findCustomerById(customer.id)

        require(existing == null) {
            "Customer with ID ${customer.id} already exists"
        }

        repository.saveCustomer(customer)
    }
}