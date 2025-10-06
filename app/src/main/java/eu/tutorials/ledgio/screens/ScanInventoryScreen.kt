package eu.tutorials.ledgio.screens

import android.Manifest
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import eu.tutorials.ledgio.R
import eu.tutorials.ledgio.database.Product
import eu.tutorials.ledgio.viewmodels.InventoryViewModel
import eu.tutorials.ledgio.viewmodels.ScanInventoryViewModel
import eu.tutorials.ledgio.viewmodels.StagedInventoryItem

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun ScanInventoryScreen(
    navController: NavController,
    viewModel: ScanInventoryViewModel = viewModel(),
    inventoryViewModel: InventoryViewModel = viewModel()
) {
    val cameraPermissionState = rememberPermissionState(permission = Manifest.permission.CAMERA)
    val stagedItems = viewModel.stagedItems
    val newProductBarcode by viewModel.newProductBarcode.collectAsState()

    LaunchedEffect(Unit) {
        cameraPermissionState.launchPermissionRequest()
    }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 10.dp)
    ) {
        Spacer(Modifier.height(10.dp))
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(44.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { navController.popBackStack() },
                modifier = Modifier.size(32.dp)
            ) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
            }
            Text("Scan Inventory", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        }
        Spacer(Modifier.height(16.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(0.5f)
                .background(Color.Black, RoundedCornerShape(8.dp))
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
        Spacer(Modifier.height(18.dp))

        Row(Modifier.padding(start = 8.dp, end = 18.dp)) {
            Text("Item name", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Spacer(Modifier.weight(1f))
            Text("Qty", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
        }

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(stagedItems) { item ->
                StagedInventoryItemRow(item, viewModel)
            }
        }

        Button(
            onClick = {
                viewModel.commitInventory()
                navController.popBackStack()
            },
            modifier = Modifier
                .fillMaxWidth()
                .padding(vertical = 16.dp)
                .height(46.dp),
            shape = RoundedCornerShape(10.dp),
            colors = ButtonDefaults.buttonColors(containerColor = if (stagedItems.isNotEmpty()) Color(0xFF22426B) else Color(0xFFA5A5A5)),
            enabled = stagedItems.isNotEmpty()
        ) {
            Text("Add to Inventory", fontSize = 19.sp)
            Spacer(Modifier.width(8.dp))
            Icon(Icons.AutoMirrored.Filled.ArrowForward, contentDescription = null)
        }
    }

    newProductBarcode?.let { barcode ->
        AddNewProductDialog(
            barcode = barcode,
            onDismiss = { viewModel.clearNewProductBarcode() },
            inventoryViewModel = inventoryViewModel,
            onProductAdded = {
                viewModel.addScannedItem(it)
            }
        )
    }
}

@Composable
fun StagedInventoryItemRow(item: StagedInventoryItem, viewModel: ScanInventoryViewModel) {
    Row(
        Modifier
            .fillMaxWidth()
            .padding(vertical = 2.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            item.product.name,
            modifier = Modifier
                .weight(1f)
                .padding(start = 8.dp),
            fontSize = 17.sp
        )
        Row(
            Modifier
                .padding(end = 8.dp)
                .background(Color(0xFFF2F2F2), RoundedCornerShape(6.dp)),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(
                onClick = { viewModel.decrementQuantity(item) },
                modifier = Modifier.size(28.dp)
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_remove),
                    contentDescription = "Minus",
                    tint = Color.Black
                )
            }
            Text(item.quantity.toString(), fontSize = 15.sp)
            IconButton(
                onClick = { viewModel.incrementQuantity(item) },
                modifier = Modifier.size(28.dp)
            ) {
                Icon(Icons.Default.Add, contentDescription = "Plus", tint = Color.Black)
            }
        }
    }
}

@Composable
fun AddNewProductDialog(barcode: String, onDismiss: () -> Unit, inventoryViewModel: InventoryViewModel, onProductAdded: (Product) -> Unit) {
    var name by remember { mutableStateOf("") }
    var brand by remember { mutableStateOf("") }
    var mrp by remember { mutableStateOf("") }
    var quantity by remember { mutableStateOf("") }
    var size by remember { mutableStateOf("") }

    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Add New Product", style = MaterialTheme.typography.headlineSmall)
                Spacer(modifier = Modifier.height(16.dp))
                Text("Barcode: $barcode", style = MaterialTheme.typography.bodyLarge)
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Product Name") })
                OutlinedTextField(value = brand, onValueChange = { brand = it }, label = { Text("Brand") })
                OutlinedTextField(value = mrp, onValueChange = { mrp = it }, label = { Text("MRP") })
                OutlinedTextField(value = quantity, onValueChange = { quantity = it }, label = { Text("Quantity") })
                OutlinedTextField(value = size, onValueChange = { size = it }, label = { Text("Size") })
                Spacer(modifier = Modifier.height(16.dp))
                Row {
                    Button(onClick = onDismiss) {
                        Text("Cancel")
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Button(onClick = {
                        val product = Product(
                            barcode = barcode,
                            name = name,
                            brandName = brand,
                            mrp = mrp.toDoubleOrNull() ?: 0.0,
                            quantity = quantity.toIntOrNull() ?: 1,
                            size = size
                        )
                        inventoryViewModel.addProduct(product.barcode, product.name, product.brandName, product.mrp, product.quantity, product.size)
                        onProductAdded(product)
                    }) {
                        Text("Add")
                    }
                }
            }
        }
    }
}
