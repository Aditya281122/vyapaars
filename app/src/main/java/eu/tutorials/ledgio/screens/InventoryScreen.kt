package eu.tutorials.ledgio.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.viewmodel.compose.viewModel
import eu.tutorials.ledgio.R
import eu.tutorials.ledgio.viewmodels.InventoryViewModel

@Composable
fun InventoryScreen(
    onBack: () -> Unit,
    onNavigateToScan: () -> Unit,
    viewModel: InventoryViewModel = viewModel()
) {
    var searchText by remember { mutableStateOf("") }
    var showRecent by remember { mutableStateOf(false) }
    var recentSearches by remember { mutableStateOf(listOf("biscuit", "lays", "soap")) }
    val focusManager = LocalFocusManager.current
    var showAddProductDialog by remember { mutableStateOf(false) }
    val stockList = remember { mutableStateListOf("Eggs", "Soy milk", "Soy milk", "Soy milk") }

    Column(
        Modifier
            .fillMaxSize()
            .background(Color.White)
            .padding(horizontal = 16.dp)
    ) {
        Spacer(Modifier.height(18.dp))
        Row(
            Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            IconButton(onClick = {
                focusManager.clearFocus()
                onBack()
            }) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back", tint = Color.Black)
            }
            Spacer(Modifier.width(4.dp))
            Text("Inventory", fontWeight = FontWeight.Bold, fontSize = 24.sp)
            Spacer(Modifier.weight(1f))
            Box(
                Modifier
                    .size(28.dp)
                    .background(Color(0xFFE0E0E0), shape = CircleShape)
            )
        }

        Spacer(Modifier.height(24.dp))
        OutlinedTextField(
            value = searchText,
            onValueChange = { searchText = it },
            placeholder = { Text("Search item", color = Color.Gray, fontSize = 15.sp) },
            singleLine = true,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp)
                .clickable { showRecent = true },
            shape = RoundedCornerShape(12.dp),
            trailingIcon = {
                IconButton(onClick = {
                    if (searchText.isNotBlank()) {
                        if (!recentSearches.contains(searchText))
                            recentSearches = listOf(searchText) + recentSearches
                        showRecent = true
                        searchText = ""
                        focusManager.clearFocus()
                    } else {
                        showRecent = true
                        focusManager.clearFocus()
                    }
                }) {
                    Icon(
                        painter = painterResource(R.drawable.ic_search),
                        contentDescription = "Search",
                        tint = Color.Gray
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                unfocusedBorderColor = Color(0xFFD1D1D1),
                focusedBorderColor = Color(0xFF516182),
                unfocusedContainerColor = Color(0xFFF3F3F3),
                focusedContainerColor = Color(0xFFF3F3F3)
            )
        )

        Spacer(Modifier.height(12.dp))

        if (showRecent && recentSearches.isNotEmpty()) {
            Column {
                Row(
                    Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        "Recent search",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 16.sp,
                        color = Color.Black
                    )
                    Spacer(Modifier.weight(1f))
                    Text(
                        "clear all",
                        color = Color.Gray,
                        fontSize = 13.sp,
                        modifier = Modifier.clickable {
                            recentSearches = emptyList()
                        }
                    )
                }
                Spacer(Modifier.height(6.dp))
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    recentSearches.forEach { item ->
                        Row(
                            Modifier
                                .background(Color(0xFFF3F3F3), RoundedCornerShape(10.dp))
                                .padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(item, color = Color.Gray, fontSize = 13.sp)
                            Spacer(Modifier.width(4.dp))
                            Icon(
                                Icons.Default.Close,
                                contentDescription = "Remove",
                                tint = Color.Gray,
                                modifier = Modifier
                                    .size(16.dp)
                                    .clickable {
                                        recentSearches = recentSearches.filter { it != item }
                                    }
                            )
                        }
                    }
                }
            }
            Spacer(Modifier.height(18.dp))
        }

        Text(
            "Low stock alerts",
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp,
            color = Color.Black
        )
        Spacer(Modifier.height(10.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            StockAlertChip("Kachighani")
            StockAlertChip("tonned milk")
            StockAlertChip("Soy milk")
        }

        Spacer(Modifier.height(26.dp))

        Text("Stock", fontWeight = FontWeight.SemiBold, fontSize = 15.sp, color = Color.Black)
        Spacer(Modifier.height(10.dp))

        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            stockList.forEach { item ->
                StockChip(item)
            }
        }

        Spacer(Modifier.weight(1f))

        Row(
            Modifier
                .fillMaxWidth()
                .padding(bottom = 24.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            IconButton(
                onClick = { showAddProductDialog = true },
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFF3F3F3), RoundedCornerShape(12.dp))
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_add),
                    contentDescription = "Add",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp),
                )
            }
            Spacer(Modifier.width(20.dp))
            IconButton(
                onClick = { onNavigateToScan() },
                modifier = Modifier
                    .size(50.dp)
                    .background(Color(0xFFF3F3F3), RoundedCornerShape(12.dp))
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_scan),
                    contentDescription = "Scan",
                    tint = Color.Black,
                    modifier = Modifier.size(24.dp)
                )
            }
        }

        if (showAddProductDialog) {
            AddProductDialog(
                onDismiss = { showAddProductDialog = false },
                onAddProduct = { barcode, name, brand, mrp, quantity, size ->
                    viewModel.addProduct(barcode, name, brand, mrp, quantity, size)
                    showAddProductDialog = false
                }
            )
        }
    }
}

@Composable
fun AddProductDialog(
    onDismiss: () -> Unit,
    onAddProduct: (String, String, String, Double, Int, String) -> Unit
) {
    Dialog(onDismissRequest = onDismiss) {
        Surface(
            shape = RoundedCornerShape(18.dp),
            color = Color(0xFFD3D3D3),
            shadowElevation = 12.dp,
            modifier = Modifier
                .width(300.dp)
                .wrapContentHeight()
        ) {
            var barcode by remember { mutableStateOf("") }
            var name by remember { mutableStateOf("") }
            var brand by remember { mutableStateOf("") }
            var mrp by remember { mutableStateOf("") }
            var quantity by remember { mutableStateOf("") }
            var size by remember { mutableStateOf("") }

            Column(
                Modifier.padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Row(
                    Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("New Product", fontWeight = FontWeight.Bold, fontSize = 21.sp)
                    IconButton(onClick = onDismiss) {
                        Icon(Icons.Default.Close, contentDescription = "Dismiss")
                    }
                }

                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = barcode,
                    onValueChange = { barcode = it },
                    placeholder = { Text("Barcode") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    placeholder = { Text("Product Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = brand,
                    onValueChange = { brand = it },
                    placeholder = { Text("Brand Name") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = mrp,
                    onValueChange = { mrp = it },
                    placeholder = { Text("MRP") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = quantity,
                    onValueChange = { quantity = it },
                    placeholder = { Text("Quantity") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(Modifier.height(10.dp))

                OutlinedTextField(
                    value = size,
                    onValueChange = { size = it },
                    placeholder = { Text("Size") },
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(20.dp))

                Button(
                    onClick = {
                        if (barcode.isNotBlank() && name.isNotBlank()) {
                            onAddProduct(
                                barcode,
                                name,
                                brand,
                                mrp.toDoubleOrNull() ?: 0.0,
                                quantity.toIntOrNull() ?: 0,
                                size
                            )
                        }
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Add Product")
                }
            }
        }
    }
}

@Composable
fun StockAlertChip(label: String) {
    Row(
        Modifier
            .background(Color(0xFFFFEAEA), RoundedCornerShape(18.dp))
            .padding(horizontal = 12.dp, vertical = 7.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, color = Color(0xFFE24444), fontSize = 15.sp)
        Spacer(Modifier.width(7.dp))
        Text(
            "!",
            color = Color.White,
            fontWeight = FontWeight.Bold,
            fontSize = 15.sp,
            modifier = Modifier
                .background(Color(0xFFE24444), CircleShape)
                .padding(horizontal = 7.dp, vertical = 2.dp)
        )
    }
}

@Composable
fun StockChip(label: String) {
    Text(
        label,
        modifier = Modifier
            .background(Color(0xFFF3F3F3), RoundedCornerShape(18.dp))
            .padding(horizontal = 18.dp, vertical = 9.dp),
        color = Color.Black,
        fontSize = 15.sp
    )
}
