package eu.tutorials.ledgio.screens

import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import eu.tutorials.ledgio.R
import eu.tutorials.ledgio.model.CartItem
import eu.tutorials.ledgio.viewmodels.ScanCartViewModel
import java.util.ArrayList

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ScanCartScreen(
    navController: NavController,
    viewModel: ScanCartViewModel = viewModel()
) {
    val cameraPermissionState = rememberPermissionState(permission = Manifest.permission.CAMERA)
    val cartItems = viewModel.cartItems

    LaunchedEffect(Unit) {
        cameraPermissionState.launchPermissionRequest()
    }

    Column(Modifier.fillMaxSize()) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
                .background(Color.Black)
        ) {
            if (cameraPermissionState.status.isGranted) {
                CameraPreview { barcode ->
                    viewModel.onBarcodeScanned(barcode)
                }
            } else {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Camera permission is required to scan barcodes.", color = Color.White)
                }
            }
        }

        if (cartItems.isEmpty()) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Scan an item to get started. Ensure products are in the database via the Inventory screen.",
                    textAlign = TextAlign.Center
                )
            }
        } else {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Item", style = MaterialTheme.typography.titleMedium)
                Text("Quantity", style = MaterialTheme.typography.titleMedium)
            }
            Divider()
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { cartItem ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(text = cartItem.product.name, style = MaterialTheme.typography.bodyLarge)
                        Text(text = "${cartItem.quantity}", style = MaterialTheme.typography.bodyLarge)
                    }
                    Divider()
                }
            }
        }

        Button(
            onClick = {
                val parcelableCartItems = ArrayList(cartItems.map {
                    CartItem(name = it.product.name, quantity = it.quantity, price = it.product.mrp.toInt())
                })
                navController.currentBackStackEntry?.savedStateHandle?.set("cart_items", parcelableCartItems)
                navController.navigate("cart_review")
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(56.dp),
            enabled = cartItems.isNotEmpty(),
            shape = MaterialTheme.shapes.medium
        ) {
            Icon(painterResource(id = R.drawable.ic_cart), contentDescription = "Cart")
            Spacer(modifier = Modifier.width(8.dp))
            Text(text = "${cartItems.size} items")
            Spacer(modifier = Modifier.weight(1f))
            Text(text = "Review Cart")
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = "Continue")
        }
    }
}
