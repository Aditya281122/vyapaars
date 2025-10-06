package eu.tutorials.ledgio.viewmodels

import android.app.Application
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import eu.tutorials.ledgio.database.AppDatabase
import eu.tutorials.ledgio.database.Product
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.launch

data class CartItemState(val product: Product, val quantity: Int)

class ScanCartViewModel(application: Application) : AndroidViewModel(application) {
    private val productDao = AppDatabase.getDatabase(application).productDao()

    private val _cartItems = mutableStateListOf<CartItemState>()
    val cartItems: List<CartItemState> = _cartItems

    fun onBarcodeScanned(barcode: String) {
        viewModelScope.launch {
            val productFromDb = productDao.getProductByBarcode(barcode).firstOrNull()

            if (productFromDb != null && productFromDb.quantity > 0) {
                productDao.decreaseQuantity(barcode, 1)

                val existingCartItem = _cartItems.find { it.product.barcode == barcode }

                if (existingCartItem != null) {
                    val index = _cartItems.indexOf(existingCartItem)
                    _cartItems[index] = existingCartItem.copy(quantity = existingCartItem.quantity + 1)
                } else {
                    _cartItems.add(CartItemState(product = productFromDb, quantity = 1))
                }
            }
        }
    }
}
