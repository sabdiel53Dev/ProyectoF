package edu.itvo.sales.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import edu.itvo.sales.presentation.product.create.CreateProductScreen
import edu.itvo.sales.presentation.product.list.ListProductScreen
import edu.itvo.sales.presentation.product.edit.EditProductScreen
import edu.itvo.sales.presentation.customer.create.CreateCustomerScreen
import edu.itvo.sales.presentation.customer.list.ListCustomerScreen
import edu.itvo.sales.presentation.customer.edit.EditCustomerScreen

@Composable
fun AppNavigation() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "home"
    ) {

        composable("home") {
            HomeScreen(
                onNavigateToProducts = { navController.navigate("product_list") },
                onNavigateToCustomers = { navController.navigate("customer_list") }
            )
        }

        // --- PRODUCTOS ---
        composable("product_list") {
            ListProductScreen(
                onNavigateToCreate = { navController.navigate("create_product") },
                onNavigateToEdit = { code -> navController.navigate("edit_product/$code") }
            )
        }

        composable("create_product") {
            CreateProductScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "edit_product/{productCode}",
            arguments = listOf(navArgument("productCode") { type = NavType.StringType })
        ) {
            EditProductScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        // --- CLIENTES ---
        composable("customer_list") {
            ListCustomerScreen(
                onNavigateToCreate = { navController.navigate("create_customer") },
                onNavigateToEdit = { id -> navController.navigate("edit_customer/$id") }
            )
        }

        composable("create_customer") {
            CreateCustomerScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(
            route = "edit_customer/{customerId}",
            arguments = listOf(navArgument("customerId") { type = NavType.IntType })
        ) {
            EditCustomerScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}

@Composable
fun HomeScreen(
    onNavigateToProducts: () -> Unit,
    onNavigateToCustomers: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Sistema de Ventas ITVO", modifier = Modifier.padding(bottom = 32.dp))

        Button(
            onClick = onNavigateToProducts,
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Gestionar Productos")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = onNavigateToCustomers,
            modifier = Modifier.fillMaxWidth(0.7f)
        ) {
            Text("Gestionar Clientes")
        }
    }
}