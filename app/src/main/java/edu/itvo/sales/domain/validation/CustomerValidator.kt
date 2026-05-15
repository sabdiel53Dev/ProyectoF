package edu.itvo.sales.domain.validation

import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.presentation.product.ValidationResult

class CustomerValidator {

    operator fun invoke(customer: Customer): ValidationResult =
        listOfNotNull(
            "Name required".takeIf { customer.name.isBlank() },
            "Lastname required".takeIf { customer.lastname.isBlank() },
            "Email required".takeIf { customer.email.isBlank() },
            "Invalid email format".takeIf { !customer.email.contains("@") && customer.email.isNotBlank() },
            "Phone required".takeIf { customer.phone.isBlank() },
            "Phone must be 10 digits".takeIf { customer.phone.length != 10 && customer.phone.isNotBlank() }
        ).firstOrNull()
            ?.let { ValidationResult.Error(it) }
            ?: ValidationResult.Success
}