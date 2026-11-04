package com.example.gestionproductosoffline.ui.views

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestionproductosoffline.R
import com.example.gestionproductosoffline.data.CartItem
import com.example.gestionproductosoffline.ui.components.CartListComponent
import com.example.gestionproductosoffline.ui.theme.NavigationComposeTheme

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    cartItems: List<CartItem>,
    onBack: () -> Unit,
    onRemoveFromCart: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            TopAppBar(
                title = {
                    Text(stringResource(R.string.carrito_compra))
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.volver))
                    }
                }
            )
        }
    ) { contentPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(contentPadding)
                .padding(16.dp)
        ) {

            if (cartItems.isEmpty()) {
                Column(
                    modifier = Modifier
                        .fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(stringResource(R.string.carrito_vacio), fontSize = 16.sp)
                }
            } else {
                val total = cartItems.sumOf { it.price * it.quantity }
                val totalText = String.format("%.2f", total)
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${stringResource(R.string.total)} $totalText ${stringResource(R.string.moneda)}",
                        textAlign = TextAlign.End,
                        fontSize = 24.sp
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .weight(1f)
                ) {
                    items(items = cartItems, key = { cartItem -> cartItem.id }) { cartItem ->
                        CartListComponent(
                            cartItem = cartItem,
                            onRemoveFromCart = onRemoveFromCart
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true, name = "Carrito con productos")
@Composable
fun CartScreenPreview() {
    NavigationComposeTheme {
        CartScreen(
            cartItems = listOf(
                CartItem(id = 34, title = "Café Nescafé", image = R.drawable.nescafe, price = 7.99, quantity = 2),
                CartItem(id = 31, title = "Limón", image = R.drawable.lemon, price = 0.79, quantity = 5)
            ),
            onBack = {},
            onRemoveFromCart = {}
        )
    }
}

@Preview(showBackground = true, name = "Carrito vacío")
@Composable
fun CartScreenVacioPreview() {
    NavigationComposeTheme {
        CartScreen(cartItems = emptyList(), onBack = {}, onRemoveFromCart = {})
    }
}
