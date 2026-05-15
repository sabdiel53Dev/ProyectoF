package edu.itvo.sales.presentation.customer.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.usecase.customer.UpdateCustomerUseCase
import edu.itvo.sales.domain.repository.CustomerRepository
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiState
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiEvent
import edu.itvo.sales.presentation.customer.create.CreateCustomerUiEffect
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditCustomerViewModel @Inject constructor(
    private val updateCustomerUseCase: UpdateCustomerUseCase,
    private val repository: CustomerRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(CreateCustomerUiState())
    val state: StateFlow<CreateCustomerUiState> = _state

    private val _effect = Channel<CreateCustomerUiEffect>()
    val effect = _effect.receiveAsFlow()

    // Obtenemos el ID de los argumentos (en AppNavigation definimos que es Int)
    private val customerId: Int = checkNotNull(savedStateHandle["customerId"])

    init {
        loadCustomer()
    }

    private fun loadCustomer() {
        viewModelScope.launch {
            val customer = repository.findCustomerById(customerId)
            customer?.let { c ->
                _state.update { it.copy(
                    id = c.id.toString(),
                    name = c.name,
                    lastname = c.lastname,
                    email = c.email,
                    phone = c.phone
                )}
            }
        }
    }

    fun onEvent(event: CreateCustomerUiEvent) {
        when (event) {
            is CreateCustomerUiEvent.NameChanged -> _state.update { it.copy(name = event.value) }
            is CreateCustomerUiEvent.LastnameChanged -> _state.update { it.copy(lastname = event.value) }
            is CreateCustomerUiEvent.EmailChanged -> _state.update { it.copy(email = event.value) }
            is CreateCustomerUiEvent.PhoneChanged -> _state.update { it.copy(phone = event.value) }
            CreateCustomerUiEvent.SaveClicked -> updateCustomer()
            else -> {} // El ID no se edita
        }
    }

    private fun updateCustomer() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val s = _state.value
                val customer = Customer(
                    id = customerId,
                    name = s.name,
                    lastname = s.lastname,
                    email = s.email,
                    phone = s.phone
                )
                updateCustomerUseCase(customer)
                _effect.send(CreateCustomerUiEffect.ShowSuccess("Cliente actualizado correctamente"))
                _effect.send(CreateCustomerUiEffect.NavigateBack)
            } catch (e: Exception) {
                _effect.send(CreateCustomerUiEffect.ShowError(e.message ?: "Error al actualizar"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }
}