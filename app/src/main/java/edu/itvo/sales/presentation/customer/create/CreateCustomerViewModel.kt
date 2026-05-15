package edu.itvo.sales.presentation.customer.create

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.usecase.customer.CreateCustomerUseCase
import edu.itvo.sales.domain.usecase.customer.ListCustomersUseCase
import edu.itvo.sales.domain.validation.CustomerValidator
import edu.itvo.sales.presentation.product.ValidationResult
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CreateCustomerViewModel @Inject constructor(
    private val createCustomerUseCase: CreateCustomerUseCase,
    private val listCustomersUseCase: ListCustomersUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(CreateCustomerUiState())
    val state: StateFlow<CreateCustomerUiState> = _state

    private val _effect = Channel<CreateCustomerUiEffect>()
    val effect = _effect.receiveAsFlow()

    private fun updateState(update: CreateCustomerUiState.() -> CreateCustomerUiState) {
        _state.update(update)
    }

    fun onEvent(event: CreateCustomerUiEvent) {
        when (event) {
            is CreateCustomerUiEvent.IdChanged -> updateState { copy(id = event.value) }
            is CreateCustomerUiEvent.NameChanged -> updateState { copy(name = event.value) }
            is CreateCustomerUiEvent.LastnameChanged -> updateState { copy(lastname = event.value) }
            is CreateCustomerUiEvent.EmailChanged -> updateState { copy(email = event.value) }
            is CreateCustomerUiEvent.PhoneChanged -> updateState { copy(phone = event.value) }
            CreateCustomerUiEvent.SaveClicked -> saveCustomer()
        }
    }

    private fun saveCustomer() {
        val currentState = state.value
        val id = currentState.id.toIntOrNull() ?: 0

        viewModelScope.launch {
            updateState { copy(isLoading = true) }
            try {
                val customer = Customer(
                    id = id,
                    name = currentState.name,
                    lastname = currentState.lastname,
                    email = currentState.email,
                    phone = currentState.phone
                )

                val result = CustomerValidator().invoke(customer)
                when (result) {
                    is ValidationResult.Success -> {
                        createCustomerUseCase(customer)
                        viewModelScope.launch {
                            listCustomersUseCase().collect { lista ->
                                android.util.Log.d("CLIENTES_ITVO", "Lista actualizada:" +
                                        "\n${lista.joinToString("\n")}")
                            }
                        }
                        sendEffect(CreateCustomerUiEffect.ShowSuccess("Cliente guardado correctamente"))
                        delay(1000)
                        sendEffect(CreateCustomerUiEffect.NavigateBack)
                    }
                    is ValidationResult.Error -> {
                        sendEffect(CreateCustomerUiEffect.ShowError(result.message))
                    }
                }
            } catch (e: Exception) {
                sendEffect(CreateCustomerUiEffect.ShowError(e.message ?: "Error desconocido"))
            } finally {
                updateState { copy(isLoading = false) }
            }
        }
    }

    private fun sendEffect(effect: CreateCustomerUiEffect) {
        viewModelScope.launch { _effect.send(effect) }
    }
}