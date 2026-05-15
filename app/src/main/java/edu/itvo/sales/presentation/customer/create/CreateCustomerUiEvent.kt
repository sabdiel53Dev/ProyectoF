package edu.itvo.sales.presentation.customer.create

sealed interface CreateCustomerUiEvent {
    data class IdChanged(val value: String) : CreateCustomerUiEvent
    data class NameChanged(val value: String) : CreateCustomerUiEvent
    data class LastnameChanged(val value: String) : CreateCustomerUiEvent
    data class EmailChanged(val value: String) : CreateCustomerUiEvent
    data class PhoneChanged(val value: String) : CreateCustomerUiEvent
    object SaveClicked : CreateCustomerUiEvent
}