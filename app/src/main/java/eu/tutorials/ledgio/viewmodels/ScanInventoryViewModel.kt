package eu.tutorials.ledgio.viewmodels

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import eu.tutorials.ledgio.database.AppDatabase
import eu.tutorials.ledgio.database.Product
import eu.tutorials.ledgio.utils.parseCsv
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

data class StagedInventoryItem(val product: Product, val quantity: Int)

class ScanInventoryViewModel(application: Application) : AndroidViewModel(application) {
    private val productDao = AppDatabase.getDatabase(application).productDao()
    private val context = application.applicationContext

    private val _stagedItems = mutableStateListOf<StagedInventoryItem>()
    val stagedItems: List<StagedInventoryItem> = _stagedItems

    private val _newProductBarcode = MutableStateFlow<String?>(null)
    val newProductBarcode = _newProductBarcode.asStateFlow()

    fun onBarcodeScanned(barcode: String) {
        viewModelScope.launch {
            var product = productDao.getProductByBarcode(barcode).firstOrNull()

            if (product == null) {
                product = parseCsv(context, barcode)
                if (product != null) {
                    productDao.insertProduct(product) // Add to DB for future scans
                }
            }

            if (product != null) {
                val existingItem = _stagedItems.find { it.product.barcode == barcode }
                if (existingItem != null) {
                    val index = _stagedItems.indexOf(existingItem)
                    _stagedItems[index] = existingItem.copy(quantity = existingItem.quantity + 1)
                } else {
                    _stagedItems.add(StagedInventoryItem(product, 1))
                }
            } else {
                _newProductBarcode.value = barcode
            }
        }
    }

    fun addScannedItem(product: Product) {
        val existingItem = _stagedItems.find { it.product.barcode == product.barcode }
        if (existingItem != null) {
            val index = _stagedItems.indexOf(existingItem)
            _stagedItems[index] = existingItem.copy(quantity = existingItem.quantity + 1)
        } else {
            _stagedItems.add(StagedInventoryItem(product, 1))
        }
        _newProductBarcode.value = null
    }

    fun commitInventory() {
        viewModelScope.launch {
            _stagedItems.forEach { item ->
                productDao.increaseQuantity(item.product.barcode, item.quantity)
            }
            _stagedItems.clear()
        }
    }

    fun clearNewProductBarcode() {
        _newProductBarcode.value = null
    }

    fun incrementQuantity(item: StagedInventoryItem) {
        val index = _stagedItems.indexOf(item)
        if (index != -1) {
            _stagedItems[index] = item.copy(quantity = item.quantity + 1)
        }
    }

    fun decrementQuantity(item: StagedInventoryItem) {
        val index = _stagedItems.indexOf(item)
        if (index != -1 && item.quantity > 1) {
            _stagedItems[index] = item.copy(quantity = item.quantity - 1)
        }
    }
}
