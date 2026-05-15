package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow

class CustomerRepositoryImplement: CustomerRepository {

    override suspend fun saveCustomer(customer: Customer) {
        TODO("Not yet implemented")
    }

    override suspend fun deleteCustomer(id: Int) {
        TODO("Not yet implemented")
    }

    override suspend fun findCustomerById(id: Int): Customer? {
        TODO("Not yet implemented")
    }

    override fun getCustomers(): Flow<List<Customer>> {
        TODO("Not yet implemented")
    }
}