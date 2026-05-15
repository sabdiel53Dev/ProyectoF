package edu.itvo.sales.presentation.customer.list

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit // Importado para el icono de editar
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import edu.itvo.sales.domain.model.Customer

@Composable
fun CustomerItem(
    customer: Customer,
    onDeleteCustomer: (Int) -> Unit,
    onCustomerClick: (Int) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCustomerClick(customer.id) },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "${customer.name} ${customer.lastname}",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = "ID: ${customer.id}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }

                // Fila de acciones para botones
                Row {
                    IconButton(
                        onClick = { onCustomerClick(customer.id) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Edit customer",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }

                    IconButton(
                        onClick = { onDeleteCustomer(customer.id) }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Delete customer"
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(text = "Email: ${customer.email}", style = MaterialTheme.typography.bodyMedium)
            Text(text = "Phone: ${customer.phone}", style = MaterialTheme.typography.bodyMedium)
        }
    }
}