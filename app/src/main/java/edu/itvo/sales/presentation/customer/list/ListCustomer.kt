package edu.itvo.sales.presentation.customer.list

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.sales.domain.model.Customer

@Composable
fun ListCustomer(
    customers: List<Customer>,
    onDeleteCustomer: (Int) -> Unit,
    onCustomerClick: (Int) -> Unit
) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = customers, key = { it.id }) { customer ->
            CustomerItem(customer = customer, onDeleteCustomer = onDeleteCustomer,
                onCustomerClick = onCustomerClick)

        }
    }
}