package eu.tutorials.ledgio.database

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: Product)

    @Query("SELECT * FROM products WHERE barcode = :barcode")
    fun getProductByBarcode(barcode: String): Flow<Product?>

    @Query("UPDATE products SET quantity = quantity - :count WHERE barcode = :barcode")
    suspend fun decreaseQuantity(barcode: String, count: Int)

    @Query("UPDATE products SET quantity = quantity + :count WHERE barcode = :barcode")
    suspend fun increaseQuantity(barcode: String, count: Int)
}
