package edu.itvo.sales.data.repository

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InMemoryCustomerRepository @Inject constructor()
    : BaseInMemoryRepository<Customer, Int>(
    initialData = listOf(
        Customer(1, "Francisco",  "fran@example.com", "9511234567"),
        Customer(2, "Ana",  "ana@example.com", "9517654321")
    )
), CustomerRepository {

    override fun getId(item: Customer): Int = item.id

    override fun observeAll(): Flow<List<Customer>> = state

    override suspend fun findCustomerById(id: Int): Customer? {
        return findById(id)
    }

    override suspend fun saveCustomer(customer: Customer) {
        save(customer)
    }

    override suspend fun deleteCustomer(id: Int) {
        deleteById(id)
    }

    override fun getCustomers(): Flow<List<Customer>> = observeAll()
}