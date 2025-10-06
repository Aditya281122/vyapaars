package eu.tutorials.ledgio.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import eu.tutorials.ledgio.database.AppDatabase
import eu.tutorials.ledgio.database.Product
import kotlinx.coroutines.launch

class InventoryViewModel(application: Application) : AndroidViewModel(application) {
    private val productDao = AppDatabase.getDatabase(application).productDao()

    fun addProduct(barcode: String, name: String, brandName: String, mrp: Double, quantity: Int, size: String) {
        viewModelScope.launch {
            val product = Product(barcode, name, brandName, mrp, quantity, size)
            productDao.insertProduct(product)
        }
    }
}
