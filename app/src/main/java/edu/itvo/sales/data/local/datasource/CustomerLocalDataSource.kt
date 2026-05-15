package edu.itvo.sales.data.local.datasource

import edu.itvo.sales.data.local.dao.CustomerDao
import edu.itvo.sales.data.local.entity.CustomerEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CustomerLocalDataSource @Inject constructor(
    private val dao: CustomerDao
) {

    fun getCustomers(): Flow<List<CustomerEntity>> {
        return dao.getCustomers()
    }

    suspend fun findCustomerById(customerId: Int): CustomerEntity? {
        return dao.findById(customerId)
    }

    suspend fun saveCustomer(customer: CustomerEntity) {
        dao.insert(customer)
    }

    suspend fun deleteCustomer(customerId: Int) {
        dao.deleteById(customerId)
    }

    suspend fun saveCustomers(customers: List<CustomerEntity>) {
        dao.insertAll(customers)
    }

    suspend fun replaceAll(customers: List<CustomerEntity>) {
        dao.replaceAll(customers)
    }
}