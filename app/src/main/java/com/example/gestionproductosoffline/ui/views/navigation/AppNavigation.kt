package com.example.gestionproductosoffline.ui.views.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.gestionproductosoffline.ui.views.CartScreen
import com.example.gestionproductosoffline.ui.views.DetailScreenAdvanced
import com.example.gestionproductosoffline.ui.views.HomeScreen
import com.example.gestionproductosoffline.viewmodel.ProductViewModel

@Composable
fun AppNavigation(viewModel: ProductViewModel = viewModel(factory = ProductViewModel.Factory)) {

    val uiState by viewModel.uiState.collectAsState()
    val navController: NavHostController = rememberNavController()
    NavHost(navController, startDestination = Rutas.HOME) {
        composable(route = Rutas.HOME) {
            HomeScreen(
                products = uiState.products,
                apiQueryState = uiState.apiQueryState,
                total = uiState.cartItems.sumOf { it.price * it.quantity },
                onNavigateToDetail = {id -> navController.navigate(Rutas.detalle(id))},
                onNavigateToCart = {navController.navigate(Rutas.CART)},
                retryAction = viewModel::getProducts
            )
        }
        composable(route = Rutas.DETALLE,
            arguments = listOf(navArgument(Rutas.ARG_ID) {type = NavType.IntType})
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getInt(Rutas.ARG_ID) ?: 0
            val product = viewModel.getProductById(id)
            DetailScreenAdvanced(
                product = product,
                onBack = {navController.popBackStack()},
                onAddToCart = { product, quantity -> viewModel.addToCart(product,quantity)
                    navController.popBackStack()
                }
            )
        }
        composable(route = Rutas.CART) {
            CartScreen(
                cartItems = uiState.cartItems,
                onBack = {navController.popBackStack()},
                onRemoveFromCart = {id -> viewModel.removeFromCart(id)}
            )
        }
    }
}