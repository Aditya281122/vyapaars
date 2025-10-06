package eu.tutorials.ledgio.utils

import android.content.Context
import eu.tutorials.ledgio.database.Product
import java.io.BufferedReader
import java.io.InputStreamReader

fun parseCsv(context: Context, barcode: String): Product? {
    val inputStream = context.assets.open("products.csv")
    val buffer = BufferedReader(InputStreamReader(inputStream))
    buffer.readLine() // Skip header
    var line: String?
    while (buffer.readLine().also { line = it } != null) {
        val tokens = line!!.split(",")
        if (tokens.size >= 5 && tokens[4].replace("\"", "").trim() == barcode) {
            return Product(
                barcode = barcode,
                name = tokens[0].replace("\"", ""),
                brandName = tokens[1].replace("\"", ""),
                size = tokens[2].replace("\"", ""),
                mrp = tokens[3].toDoubleOrNull() ?: 0.0,
                quantity = 0 // Default quantity when found in CSV
            )
        }
    }
    return null
}
