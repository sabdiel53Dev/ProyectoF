package edu.itvo.sales.data.remote.mapper

import edu.itvo.sales.data.local.entity.CustomerEntity
import edu.itvo.sales.data.remote.dto.CustomerDto
import edu.itvo.sales.domain.model.Customer

object CustomerRemoteMapper {

    fun CustomerDto.toDomain(): Customer = Customer(
        id = id.toInt(),
        name = name,
        lastname = lastname,
        email = email,
        phone = phone
    )

    fun CustomerDto.toEntity(): CustomerEntity = CustomerEntity(
        id = id.toInt(),
        name = name,
        lastname = lastname,
        email = email,
        phone = phone
    )

    fun Customer.toDto(): CustomerDto = CustomerDto(
        id = id.toString(),
        name = name,
        lastname = lastname,
        email = email,
        phone = phone
    )
}