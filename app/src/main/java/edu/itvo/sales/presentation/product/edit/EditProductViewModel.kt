package edu.itvo.sales.presentation.product.edit

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import edu.itvo.sales.domain.model.Product
import edu.itvo.sales.domain.usecase.product.UpdateProductUseCase
import edu.itvo.sales.domain.repository.ProductRepository
import edu.itvo.sales.presentation.product.create.CreateProductUiState
import edu.itvo.sales.presentation.product.create.CreateProductUiEvent
import edu.itvo.sales.presentation.product.create.CreateProductUiEffect
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class EditProductViewModel @Inject constructor(
    private val updateProductUseCase: UpdateProductUseCase,
    private val repository: ProductRepository,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(CreateProductUiState())
    val state: StateFlow<CreateProductUiState> = _state

    private val _effect = Channel<CreateProductUiEffect>()
    val effect = _effect.receiveAsFlow()

    // Obtenemos el código de los argumentos de navegación
    private val productCode: String = checkNotNull(savedStateHandle["productCode"])

    init {
        loadProduct()
    }

    private fun loadProduct() {
        viewModelScope.launch {
            val product = repository.findProductByCode(productCode)
            product?.let { p ->
                _state.update { it.copy(
                    code = p.code,
                    description = p.description,
                    category = p.category,
                    price = p.price.toString(),
                    stock = p.stock.toString(),
                    taxable = p.taxable
                )}
            }
        }
    }

    fun onEvent(event: CreateProductUiEvent) {
        when (event) {
            is CreateProductUiEvent.DescriptionChanged -> _state.update { it.copy(description = event.value) }
            is CreateProductUiEvent.CategoryChanged -> _state.update { it.copy(category = event.value) }
            is CreateProductUiEvent.PriceChanged -> _state.update { it.copy(price = event.value) }
            is CreateProductUiEvent.StockChanged -> _state.update { it.copy(stock = event.value) }
            is CreateProductUiEvent.TaxableChanged -> _state.update { it.copy(taxable = event.value) }
            CreateProductUiEvent.SaveClicked -> updateProduct()
            else -> {} // El código no se edita
        }
    }

    private fun updateProduct() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true) }
            try {
                val s = _state.value
                val product = Product(
                    code = s.code,
                    description = s.description,
                    category = s.category,
                    price = s.price.toDoubleOrNull() ?: 0.0,
                    stock = s.stock.toIntOrNull() ?: 0,
                    taxable = s.taxable
                )
                updateProductUseCase(product)
                _effect.send(CreateProductUiEffect.ShowSuccess("Producto actualizado"))
                _effect.send(CreateProductUiEffect.NavigateBack)
            } catch (e: Exception) {
                _effect.send(CreateProductUiEffect.ShowError(e.message ?: "Error"))
            } finally {
                _state.update { it.copy(isLoading = false) }
            }
        }
    }
}