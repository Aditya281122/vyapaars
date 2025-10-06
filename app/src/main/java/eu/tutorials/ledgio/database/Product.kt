package eu.tutorials.ledgio.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "products")
data class Product(
    @PrimaryKey val barcode: String,
    val name: String,
    val brandName: String,
    val mrp: Double,
    var quantity: Int,
    val size: String
)
