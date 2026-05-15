package edu.itvo.sales.presentation.customer.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.sales.domain.model.Customer
import edu.itvo.sales.domain.usecase.customer.DeleteCustomerUseCase
import edu.itvo.sales.domain.usecase.customer.ListCustomersUseCase
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ListCustomerUiState(
    val isLoading: Boolean = false,
    val customers: List<Customer> = emptyList()
)

@HiltViewModel
class ListCustomerViewModel @Inject constructor(
    private val getCustomersUseCase: ListCustomersUseCase,
    private val deleteCustomerUseCase: DeleteCustomerUseCase
) : ViewModel() {

    val uiState: StateFlow<ListCustomerUiState> = getCustomersUseCase()
        .map { customers -> ListCustomerUiState(isLoading = false, customers = customers) }
        .onStart { emit(ListCustomerUiState(isLoading = true)) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = ListCustomerUiState()
        )

    fun deleteCustomer(id: Int) {
        viewModelScope.launch {
            deleteCustomerUseCase(id)
        }
    }
}