package eu.tutorials.ledgio.model

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
data class CartItem(val name: String, var quantity: Int = 1, val price: Int = 100) : Parcelable
