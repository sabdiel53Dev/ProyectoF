package edu.itvo.sales.domain.repository

import edu.itvo.sales.domain.model.Customer
import kotlinx.coroutines.flow.Flow

interface CustomerRepository {
    suspend fun saveCustomer(customer: Customer)
    suspend fun deleteCustomer(id: Int)
    suspend fun findCustomerById(id: Int): Customer?
    fun getCustomers(): Flow<List<Customer>>
}