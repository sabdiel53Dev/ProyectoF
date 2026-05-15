package edu.itvo.sales.data.repository

import android.util.Log
import edu.itvo.sales.data.local.datasource.CustomerLocalDataSource
import edu.itvo.sales.data.local.mapper.toDomain
import edu.itvo.sales.data.local.mapper.toEntity
import edu.itvo.sales.data.remote.datasource.CustomerRemoteDataSource
import edu.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toEntity as remoteToEntity
import edu.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toDomain as remoteToDomain
import edu.itvo.sales.data.remote.mapper.CustomerRemoteMapper.toDto
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.repository.CustomerRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emitAll
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
//hola este es el bueno
class CustomerRepositoryImpl @Inject constructor(
    private val remote: CustomerRemoteDataSource,
    private val local: CustomerLocalDataSource
) : CustomerRepository {

    override fun getCustomers(): Flow<List<Customer>> = flow {
        try {
            val customerDtos = remote.getCustomers()
            val entities = customerDtos.map { it.remoteToEntity() }
            local.replaceAll(entities)
            Log.d("CUSTOMERS", "Sincronizados: ${entities.size}")
        } catch (e: Exception) {
            Log.e("CUSTOMERS_ERROR", e.message ?: "Unknown error")
        }

        emitAll(
            local.getCustomers().map { list ->
                list.map { it.toDomain() }
            }
        )
    }

    override suspend fun findCustomerById(customerId: Int): Customer? {
        val localCustomer = local.findCustomerById(customerId)
        if (localCustomer != null) return localCustomer.toDomain()

        return try {
            val remoteDto = remote.findCustomerById(customerId)
            local.saveCustomer(remoteDto.remoteToEntity())
            remoteDto.remoteToDomain()
        } catch (e: Exception) {
            null
        }
    }

    override suspend fun saveCustomer(customer: Customer) {
        val dto = customer.toDto()
        val entity = customer.toEntity()

        try {
            val isExistingCustomer = local.findCustomerById(customer.id) != null

            if (isExistingCustomer) {
                remote.updateCustomer(dto)
                Log.d("CUSTOMER_REPO", "Cliente actualizado en el servidor")
            } else {
                remote.saveCustomer(dto)
                Log.d("CUSTOMER_REPO", "Cliente nuevo creado en el servidor")
            }
        } catch (e: Exception) {
            Log.e("CUSTOMER_REPO", "Error en servidor: ${e.message}")
        } finally {

            local.saveCustomer(entity)
        }
    }

    override suspend fun deleteCustomer(customerId: Int) {
        try {
            remote.deleteCustomer(customerId)
            local.deleteCustomer(customerId)
        } catch (e: Exception) {
            Log.e("CUSTOMER_REPO", "Error al eliminar: ${e.message}")
            local.deleteCustomer(customerId)
        }
    }
}