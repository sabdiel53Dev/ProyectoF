package edu.itvo.sales.data.local.mapper

import edu.itvo.sales.data.local.entity.CustomerEntity
import edu.itvo.sales.domain.model.Customer

fun CustomerEntity.toDomain(): Customer {
    return Customer(
        id = id,
        name = name,
        lastname = lastname,
        email = email,
        phone = phone
    )
}

fun Customer.toEntity(): CustomerEntity {
    return CustomerEntity(
        id = id,
        name = name,
        lastname = lastname,
        email = email,
        phone = phone
    )
}