package edu.itvo.sales.data.remote.datasource

import edu.itvo.sales.data.remote.dto.CustomerDto
import edu.itvo.sales.data.remote.api.CustomerApiService
import javax.inject.Inject

class CustomerRemoteDataSource @Inject constructor(
    private val apiService: CustomerApiService
) {
    suspend fun getCustomers(): List<CustomerDto> {
        return apiService.getCustomers()
    }

    suspend fun findCustomerById(id: Int): CustomerDto {
        return apiService.findCustomerById(id.toString())
    }
    suspend fun saveCustomer(customer: CustomerDto) {
        apiService.saveCustomer(customer)
    }
    suspend fun updateCustomer(customer: CustomerDto) {
        apiService.updateCustomer(customer.id.toString(), customer)
    }
    suspend fun deleteCustomer(id: Int) {
        apiService.deleteCustomer(id.toString())
    }
}