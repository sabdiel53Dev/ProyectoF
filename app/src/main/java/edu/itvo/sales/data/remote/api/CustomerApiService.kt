package edu.itvo.sales.data.remote.api

import edu.itvo.sales.data.remote.dto.CustomerDto
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface CustomerApiService {
    @GET("customers")
    suspend fun getCustomers(): List<CustomerDto>

    @GET("customers/{id}")
    suspend fun findCustomerById(
        @Path("id") id: String
    ): CustomerDto

    @POST("customers")
    suspend fun saveCustomer(
        @Body customer: CustomerDto
    ): Any

    @PUT("customers/{id}")
    suspend fun updateCustomer(
        @Path("id") id: String,
        @Body customer: CustomerDto
    ): Any

    @DELETE("customers/{id}")
    suspend fun deleteCustomer(
        @Path("id") id: String
    ): Any
}