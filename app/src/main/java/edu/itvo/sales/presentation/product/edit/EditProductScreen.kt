package edu.itvo.sales.presentation.product.edit

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import edu.itvo.sales.presentation.product.create.CreateProductUiEffect
import edu.itvo.sales.presentation.product.create.CreateProductUiEvent

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun EditProductScreen(
    viewModel: EditProductViewModel = hiltViewModel(),
    onNavigateBack: () -> Unit
) {
    val state by viewModel.state.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                CreateProductUiEffect.NavigateBack -> onNavigateBack()
                is CreateProductUiEffect.ShowError -> snackbarHostState.showSnackbar(effect.message)
                is CreateProductUiEffect.ShowSuccess -> snackbarHostState.showSnackbar(effect.message)
            }
        }
    }

    Scaffold(
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            // EL CÓDIGO ES SOLO LECTURA (Primary Key)
            OutlinedTextField(
                value = state.code,
                onValueChange = { },
                label = { Text("Código (No editable)") },
                modifier = Modifier.fillMaxWidth(),
                readOnly = true,
                enabled = false
            )

            OutlinedTextField(
                value = state.description,
                onValueChange = { viewModel.onEvent(CreateProductUiEvent.DescriptionChanged(it)) },
                label = { Text("Descripción") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.category,
                onValueChange = { viewModel.onEvent(CreateProductUiEvent.CategoryChanged(it)) },
                label = { Text("Categoría") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.price,
                onValueChange = { viewModel.onEvent(CreateProductUiEvent.PriceChanged(it)) },
                label = { Text("Precio") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = state.stock,
                onValueChange = { viewModel.onEvent(CreateProductUiEvent.StockChanged(it)) },
                label = { Text("Stock") },
                modifier = Modifier.fillMaxWidth()
            )

            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Text("¿Aplica impuesto?")
                Switch(
                    checked = state.taxable,
                    onCheckedChange = { viewModel.onEvent(CreateProductUiEvent.TaxableChanged(it)) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.onEvent(CreateProductUiEvent.SaveClicked) },
                modifier = Modifier.fillMaxWidth(),
                enabled = !state.isLoading
            ) {
                if (state.isLoading) CircularProgressIndicator()
                else Text("Actualizar Producto")
            }
        }
    }
}