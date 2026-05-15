package edu.itvo.sales.data.repository

import edu.itvo.sales.data.local.dao.CustomerDao
import edu.itvo.sales.data.mapper.toDomain
import edu.itvo.sales.data.mapper.toEntity
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RoomCustomerRepository @Inject constructor(
    private val dao: CustomerDao
) : CustomerRepository {

    override fun getCustomers(): Flow<List<Customer>> {
        return dao.getCustomers()
            .map { list -> list.map { it.toDomain() } }
    }

    override suspend fun findCustomerById(id: Int): Customer? {
        return dao.findById(id)?.toDomain()
    }

    override suspend fun saveCustomer(customer: Customer) {
        dao.insert(customer.toEntity())
    }

    override suspend fun deleteCustomer(id: Int) {
        dao.deleteById(id)
    }
}