package com.example.gestionproductosoffline.ui.views

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestionproductosoffline.R
import com.example.gestionproductosoffline.data.Product
import com.example.gestionproductosoffline.model.ApiQueryState
import com.example.gestionproductosoffline.ui.components.ProductCard
import com.example.gestionproductosoffline.ui.theme.NavigationComposeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    products: List<Product>,
    apiQueryState: ApiQueryState,
    total: Double,
    onNavigateToDetail: (Int) -> Unit,
    onNavigateToCart: () -> Unit,
    retryAction: () -> Unit,
    modifier: Modifier = Modifier
) {
    val totalText = String.format("%.2f", total)

    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                modifier = Modifier.height(130.dp),
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth().padding(start = 20.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(stringResource(R.string.lista_productos), Modifier.weight(2f))
                        Column(
                            modifier = Modifier.fillMaxHeight().weight(1f),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            IconButton(onClick = onNavigateToCart) {
                                Icon(
                                    imageVector = Icons.Filled.ShoppingCart,
                                    contentDescription = stringResource(R.string.carrito)
                                )
                            }
                            Text("$totalText ${stringResource(R.string.moneda)}", fontSize = 12.sp)
                        }
                    }
                }
            )
        }
    ) { contentPadding ->
        val contentModifier = Modifier.padding(contentPadding).fillMaxSize()
        // Una pantalla distinta según el estado de la consulta a la API
        when (apiQueryState) {
            ApiQueryState.LOADING -> LoadingScreen(modifier = contentModifier)
            ApiQueryState.SUCCESS -> ProductList(
                products = products,
                onNavigateToDetail = onNavigateToDetail,
                modifier = contentModifier
            )
            ApiQueryState.ERROR -> ErrorScreen(retryAction = retryAction, modifier = contentModifier)
        }
    }
}

@Composable
fun ProductList(
    products: List<Product>,
    onNavigateToDetail: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier,
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        items(items = products, key = { product -> product.id }) { product ->
            ProductCard(product = product, onClick = onNavigateToDetail)
        }
    }
}

@Composable
fun LoadingScreen(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.loading_img),
            contentDescription = stringResource(R.string.loading),
            modifier = Modifier.size(200.dp)
        )
    }
}

@Composable
fun ErrorScreen(retryAction: () -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.ic_connection_error),
            contentDescription = null
        )
        Text(text = stringResource(R.string.loading_failed), modifier = Modifier.padding(16.dp))
        Button(onClick = retryAction) {
            Text(stringResource(R.string.retry))
        }
    }
}

/** Productos de ejemplo para las vistas previas (en ejecución los datos llegan de DummyJSON). */
private val productosEjemplo = listOf(
    Product(id = 1, title = "Essence Mascara Lash Princess", description = "Popular mascara known for its volumizing and lengthening effects.", stock = 99, price = 9.99),
    Product(id = 2, title = "Eyeshadow Palette with Mirror", description = "Versatile range of eyeshadow shades for creating stunning eye looks.", stock = 34, price = 19.99)
)

@Preview(showBackground = true, name = "Lista")
@Composable
fun HomeScreenPreview() {
    NavigationComposeTheme {
        HomeScreen(
            products = productosEjemplo,
            apiQueryState = ApiQueryState.SUCCESS,
            total = 25.47,
            onNavigateToDetail = {},
            onNavigateToCart = {},
            retryAction = {}
        )
    }
}

@Preview(showBackground = true, name = "Cargando")
@Composable
fun HomeScreenLoadingPreview() {
    NavigationComposeTheme {
        HomeScreen(
            products = emptyList(),
            apiQueryState = ApiQueryState.LOADING,
            total = 0.0,
            onNavigateToDetail = {},
            onNavigateToCart = {},
            retryAction = {}
        )
    }
}

@Preview(showBackground = true, name = "Error")
@Composable
fun HomeScreenErrorPreview() {
    NavigationComposeTheme {
        HomeScreen(
            products = emptyList(),
            apiQueryState = ApiQueryState.ERROR,
            total = 0.0,
            onNavigateToDetail = {},
            onNavigateToCart = {},
            retryAction = {}
        )
    }
}
