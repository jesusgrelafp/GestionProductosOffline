package com.example.gestionproductosoffline.ui.views

import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestionproductosoffline.R
import com.example.gestionproductosoffline.data.Product
import com.example.gestionproductosoffline.ui.components.AddToCartDialog

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun  DetailScreenAdvanced(product: Product,
                          onBack: () -> Unit,
                          onAddToCart: (Product, Int) -> Unit
) {
    val mContext = LocalContext.current
    val scrollState = rememberScrollState()
    var showDialog by remember { mutableStateOf(false) }
    Scaffold(
        topBar = {
            TopAppBar(title = {
                Column() {
                    Text(stringResource(R.string.detalle_producto))
                    Text("${stringResource(R.string.sku)} ${product.sku}", fontSize = 12.sp)
                }
            },
            navigationIcon = {
                IconButton(onClick = {onBack()}) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = stringResource(R.string.volver))
                }
            })
        }
    ) { contentPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(scrollState)
                .padding(contentPadding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Imagen principal
            Image(
                painter = painterResource(product.image),
                contentDescription = product.description
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Título
            Text(
                text = product.title,
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                textAlign = TextAlign.Center
            )

            Spacer(modifier = Modifier.height(4.dp))

            // Categoría
            Text(
                text = product.category.uppercase(),
                fontSize = 16.sp,
                modifier = Modifier.padding(top = 4.dp)
            )

            HorizontalDivider(modifier = Modifier.padding(16.dp))

            // Descripción
            Text(
                text = product.description,
                fontSize = 16.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(start = 4.dp, end = 4.dp)
            )

            HorizontalDivider(modifier = Modifier.padding(16.dp))

            // Precio + Estado + Stock
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(10.dp)
            ) {
                val stockDisponible = if (product.stock != 0) true else false
                val availabilityStatus = stringResource(if (stockDisponible) R.string.en_stock else R.string.agotado)

                Text(
                    text = "${product.price} ${stringResource(R.string.moneda)}",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = colorResource(R.color.dato_destacado)
                )

                val color = colorResource(if (stockDisponible) R.color.en_stock else R.color.agotado)
                Text(
                    text = availabilityStatus,
                    fontSize = 20.sp,
                    color = color
                )

                if (stockDisponible) {
                    Text(
                        "${product.stock} ${stringResource(R.string.unidades)}",
                        fontSize = 20.sp
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            Row (
                horizontalArrangement = Arrangement.Center,
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(4.dp)
            ) {

                Button(
                    onClick = { showDialog = true}
                ) {
                    Text(stringResource(R.string.anadir_carrito))
                }

                if (showDialog) {
                    if ( product.stock == 0) {
                        mensajeToast(mContext, stringResource(R.string.sin_stock))
                        showDialog = false
                    } else {
                        AddToCartDialog(
                            onDismiss = { showDialog = false },
                            onConfirm = { quantity ->
                                showDialog = false
                                onAddToCart(product, quantity)
                            }
                        )
                    }
                }
            }
        }
    }
}

fun mensajeToast(context: Context, text: String) {
    Toast.makeText(context, text, Toast.LENGTH_SHORT).show()
}


