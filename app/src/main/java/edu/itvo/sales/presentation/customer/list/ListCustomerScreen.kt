package edu.itvo.sales.presentation.customer.list

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel

@Composable
fun ListCustomerScreen(
    viewModel: ListCustomerViewModel = hiltViewModel(),
    onNavigateToCreate: () -> Unit,
    onNavigateToEdit: (Int) -> Unit // <--- Nuevo parámetro
) {
    val uiState by viewModel.uiState.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToCreate) {
                Icon(Icons.Default.Add, contentDescription = "Add Customer")
            }
        }
    ) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            when {
                uiState.isLoading -> CircularProgressIndicator(Modifier.align(Alignment.Center))
                uiState.customers.isEmpty() -> EmptyCustomersView()
                else -> ListCustomer(
                    customers = uiState.customers,
                    onDeleteCustomer = { id -> viewModel.deleteCustomer(id) },
                    onCustomerClick = onNavigateToEdit // <--- Pasamos la función
                )
            }
        }
    }
}
