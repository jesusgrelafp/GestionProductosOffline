package com.example.gestionproductosoffline.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.gestionproductosoffline.R
import com.example.gestionproductosoffline.data.Product
import com.example.gestionproductosoffline.ui.theme.NavigationComposeTheme

/**
 * Tarjeta de un producto en la lista: imagen, título, descripción, stock y precio.
 * Al pulsarla avisa con el id del producto.
 */
@Composable
fun ProductCard(
    product: Product,
    onClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 4.dp)
            .clickable { onClick(product.id) },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = CardDefaults.elevatedShape
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(8.dp)
        ) {
            // Imagen: se descarga de Internet con Coil
            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(product.thumbnail)
                    .crossfade(true)
                    .build(),
                contentDescription = product.title,
                placeholder = painterResource(R.drawable.loading_img),
                error = painterResource(R.drawable.ic_broken_image),
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
            )

            // Título y descripción
            Column(
                modifier = Modifier
                    .weight(1f)
                    .padding(horizontal = 8.dp)
            ) {
                Text(
                    text = product.title,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = product.description,
                    fontSize = 12.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                    modifier = Modifier.padding(top = 4.dp)
                )
            }

            // Stock y precio
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.width(80.dp)
            ) {
                Text(
                    text = stringResource(R.string.stock),
                    fontSize = 12.sp
                )
                Text(
                    text = "${product.stock} ${stringResource(R.string.unidades)}",
                    color = colorResource(R.color.dato_destacado),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )

                HorizontalDivider(
                    thickness = 1.dp,
                    modifier = Modifier.padding(vertical = 4.dp)
                )

                Text(
                    text = stringResource(R.string.precio),
                    fontSize = 12.sp
                )
                Text(
                    text = "${product.price} ${stringResource(R.string.moneda)}",
                    color = colorResource(R.color.dato_destacado),
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}


/** Producto de ejemplo para las vistas previas (en ejecución los datos llegan de DummyJSON). */
private val productoEjemplo = Product(
    id = 1,
    title = "Essence Mascara Lash Princess",
    description = "The Essence Mascara Lash Princess is a popular mascara known for its volumizing and lengthening effects.",
    category = "beauty",
    stock = 99,
    price = 9.99,
    sku = "BEA-ESS-ESS-001",
    availabilityStatus = "In Stock",
    thumbnail = "https://cdn.dummyjson.com/product-images/beauty/essence-mascara-lash-princess/thumbnail.webp"
)

@Preview(showBackground = true)
@Composable
fun ProductCardPreview() {
    NavigationComposeTheme {
        ProductCard(
            product = productoEjemplo,
            onClick = {}
        )
    }
}
