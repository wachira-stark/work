package com.basketke.app.data.model

data class Supermarket(
    val id: Int = 0,
    val name: String = "",
    val colorHex: String = "#00A86B",
    val branches: Int = 0,
    val rating: Double = 0.0,
    val deliveryTime: String = "",
    val hasOffer: Boolean = false,
    val logoDrawable: String = "",
    val storeDrawable: String = ""
)

data class Product(
    val id: Int = 0,
    val name: String = "",
    val category: String = "",
    val prices: Map<String, Int> = emptyMap(),
    val stock: Map<String, String> = emptyMap(),
    val imageDrawable: String = ""
)

enum class StockStatus { IN_STOCK, LOW_STOCK, OUT_OF_STOCK }

data class CartItem(
    val product: Product,
    val supermarketId: Int,
    val quantity: Int
)

data class Offer(
    val id: Int = 0,
    val supermarketName: String = "",
    val title: String = "",
    val description: String = "",
    val colorHex: String = "#00A86B",
    val offerEndDate: String = "",
    val offerEndLabel: String = "",
    val imageDrawable: String = ""
)

data class AppNotification(
    val id: Int,
    val title: String,
    val body: String,
    val time: String,
    val isUnread: Boolean
)

data class SupermarketAccount(
    val id: Int,
    val supermarketName: String,
    val colorHex: String,
    val description: String,
    val benefits: List<String>,
    val isConnected: Boolean = false,
    val points: Int = 0,
    val savedAmount: Int = 0,
    val logoDrawable: String = ""
)

data class MapMarker(
    val id: Int,
    val title: String,
    val snippet: String,
    val latitude: Double,
    val longitude: Double,
    val colorHex: String
)

data class User(
    val uid: String = "",
    val fullName: String = "",
    val email: String = "",
    val phone: String = "",
    val createdAt: Long = 0
)
