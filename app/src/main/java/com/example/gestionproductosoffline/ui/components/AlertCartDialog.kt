package com.example.gestionproductosoffline.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.gestionproductosoffline.R
import com.example.gestionproductosoffline.ui.theme.NavigationComposeTheme

/**
 * Diálogo para elegir cuántas unidades se añaden al carrito.
 * La cantidad es estado local del diálogo; al confirmar se devuelve con onConfirm.
 */
@Composable
fun AddToCartDialog(
    onDismiss: () -> Unit,
    onConfirm: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var quantity by remember { mutableStateOf(1) }

    AlertDialog(
        modifier = modifier,
        onDismissRequest = onDismiss,
        confirmButton = {
            TextButton(onClick = { onConfirm(quantity) }) {
                Text(stringResource(R.string.anadir))
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.cancelar))
            }
        },
        title = {
            Text(stringResource(R.string.selecciona_cantidad))
        },
        text = {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = { if (quantity > 1) quantity-- }) {
                    Icon(imageVector = Icons.Default.KeyboardArrowDown, contentDescription = stringResource(R.string.menos))
                }

                Text(text = quantity.toString())

                IconButton(onClick = { quantity++ }) {
                    Icon(imageVector = Icons.Default.KeyboardArrowUp, contentDescription = stringResource(R.string.mas))
                }
            }
        }
    )
}

@Preview
@Composable
fun AddToCartDialogPreview() {
    NavigationComposeTheme {
        AddToCartDialog(onDismiss = {}, onConfirm = {})
    }
}
