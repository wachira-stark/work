package com.basketke.app.data

import com.basketke.app.data.model.*

object MockData {
    val SUPERMARKETS = listOf(
        Supermarket(
            id = 1, name = "Naivas",
            colorHex = "#E8621A", branches = 106,
            rating = 4.5, deliveryTime = "30-45 min",
            hasOffer = true,
            logoDrawable  = "naivas",
            storeDrawable = "naivas_supermarket_kenya_store"
        ),
        Supermarket(
            id = 2, name = "Quickmart",
            colorHex = "#E8192C", branches = 51,
            rating = 4.3, deliveryTime = "25-40 min",
            hasOffer = true,
            logoDrawable  = "quickmart",
            storeDrawable = "quickmart_supermarket_kenya_store"
        ),
        Supermarket(
            id = 3, name = "Carrefour",
            colorHex = "#0055A5", branches = 12,
            rating = 4.6, deliveryTime = "40-60 min",
            hasOffer = false,
            logoDrawable  = "carrefour",
            storeDrawable = "carrefour_supermarket_kenya_store"
        ),
        Supermarket(
            id = 4, name = "Cleanshelf",
            colorHex = "#2E7D32", branches = 20,
            rating = 4.1, deliveryTime = "35-50 min",
            hasOffer = true,
            logoDrawable  = "cleanshelf",
            storeDrawable = "cleanshelf_supermarket_kenya_store"
        ),
        Supermarket(
            id = 5, name = "Foodplus",
            colorHex = "#1B5E20", branches = 15,
            rating = 4.0, deliveryTime = "30-45 min",
            hasOffer = false,
            logoDrawable  = "foodplus",
            storeDrawable = "chandarana_foodplus_supermarket_kenya_store"
        ),
        Supermarket(
            id = 6, name = "Magunas",
            colorHex = "#1A1A1A", branches = 18,
            rating = 4.2, deliveryTime = "35-55 min",
            hasOffer = true,
            logoDrawable  = "maguna",
            storeDrawable = "magunas_supermarket_kenya_store"
        ),
        Supermarket(
            id = 7, name = "Mathais",
            colorHex = "#F9C900", branches = 10,
            rating = 4.0, deliveryTime = "30-50 min",
            hasOffer = false,
            logoDrawable  = "mathais",
            storeDrawable = "mathais_supermarket_kenya_store"
        )
    )

    val PRODUCTS = listOf(
        Product(
            id = 1, name = "Brookside Milk 500ml",
            category = "Dairy",
            prices = mapOf("1" to 60,"2" to 55,"3" to 65,
                           "4" to 58,"5" to 62,"6" to 57,"7" to 60),
            stock  = mapOf("1" to "IN_STOCK","2" to "IN_STOCK",
                           "3" to "LOW_STOCK","4" to "IN_STOCK",
                           "5" to "IN_STOCK","6" to "IN_STOCK","7" to "IN_STOCK"),
            imageDrawable = "brookside"
        ),
        Product(
            id = 2, name = "Jogoo Unga 2kg",
            category = "Grains",
            prices = mapOf("1" to 180,"2" to 175,"3" to 190,
                           "4" to 178,"5" to 185,"6" to 172,"7" to 180),
            stock  = mapOf("1" to "IN_STOCK","2" to "IN_STOCK",
                           "3" to "OUT_OF_STOCK","4" to "IN_STOCK",
                           "5" to "IN_STOCK","6" to "IN_STOCK","7" to "IN_STOCK"),
            imageDrawable = "jogoo"
        ),
        Product(
            id = 3, name = "Azam Sugar 1kg",
            category = "Essentials",
            prices = mapOf("1" to 145,"2" to 140,"3" to 150,
                           "4" to 142,"5" to 148,"6" to 138,"7" to 145),
            stock  = mapOf("1" to "IN_STOCK","2" to "IN_STOCK",
                           "3" to "IN_STOCK","4" to "IN_STOCK",
                           "5" to "IN_STOCK","6" to "IN_STOCK","7" to "IN_STOCK"),
            imageDrawable = "azam"
        ),
        Product(
            id = 4, name = "Sunlight Soap 200g",
            category = "Household",
            prices = mapOf("1" to 85,"2" to 80,"3" to 90,
                           "4" to 83,"5" to 87,"6" to 79,"7" to 85),
            stock  = mapOf("1" to "LOW_STOCK","2" to "IN_STOCK",
                           "3" to "IN_STOCK","4" to "IN_STOCK",
                           "5" to "IN_STOCK","6" to "IN_STOCK","7" to "IN_STOCK"),
            imageDrawable = "sunlight"
        ),
        Product(
            id = 5, name = "Tusker Bread",
            category = "Bakery",
            prices = mapOf("1" to 55,"2" to 50,"3" to 60,
                           "4" to 52,"5" to 58,"6" to 49,"7" to 55),
            stock  = mapOf("1" to "IN_STOCK","2" to "IN_STOCK",
                           "3" to "IN_STOCK","4" to "IN_STOCK",
                           "5" to "IN_STOCK","6" to "IN_STOCK","7" to "IN_STOCK"),
            imageDrawable = "tusker"
        ),
        Product(
            id = 6, name = "Coca-Cola 500ml",
            category = "Drinks",
            prices = mapOf("1" to 70,"2" to 65,"3" to 75,
                           "4" to 68,"5" to 72,"6" to 64,"7" to 70),
            stock  = mapOf("1" to "IN_STOCK","2" to "IN_STOCK",
                           "3" to "LOW_STOCK","4" to "IN_STOCK",
                           "5" to "IN_STOCK","6" to "IN_STOCK","7" to "IN_STOCK"),
            imageDrawable = "coca_cola"
        )
    )

    val OFFERS = listOf(
        Offer(id=1, supermarketName="Naivas",
            title="Weekend Special!",
            description="20% off all dairy products",
            colorHex="#E8621A",
            offerEndDate="2024-02-10", offerEndLabel="Feb 10",
            imageDrawable="dairy_product_milk_kenya"),

        Offer(id=2, supermarketName="Quickmart",
            title="Flash Sale!",
            description="Buy 2 get 1 free on household items",
            colorHex="#E8192C",
            offerEndDate="2024-02-18", offerEndLabel="Feb 18",
            imageDrawable="household_cleaning_products"),

        Offer(id=3, supermarketName="Cleanshelf",
            title="New Store Special!",
            description="15% off on all groceries",
            colorHex="#2E7D32",
            offerEndDate="2024-02-20", offerEndLabel="Feb 20",
            imageDrawable="grocery_shoping_basket"),

        Offer(id=4, supermarketName="Magunas",
            title="Weekend Deals!",
            description="Buy 3 pay for 2 on selected items",
            colorHex="#1A1A1A",
            offerEndDate="2024-02-25", offerEndLabel="Feb 25",
            imageDrawable="supermarket_shopping_deals")
    )

    val NOTIFICATIONS = listOf(
        AppNotification(1, "Naivas Weekend Special!", "20% off all dairy products this weekend!", "2 min ago", true),
        AppNotification(2, "Quickmart Flash Sale!", "Buy 2 get 1 free on household items", "1 hr ago", true),
        AppNotification(3, "Price Drop Alert!", "Jogoo Unga dropped to KSh 175 at Quickmart", "3 hr ago", false)
    )

    val MAP_MARKERS = listOf(
        MapMarker(1, "Naivas", "Main Branch", -1.2900, 36.8150, "#E8621A"),
        MapMarker(2, "Quickmart", "Main Branch", -1.2950, 36.8280, "#E8192C"),
        MapMarker(3, "Carrefour", "Main Branch", -1.3000, 36.8100, "#0055A5"),
        MapMarker(4, "Cleanshelf", "Main Branch", -1.2870, 36.8200, "#2E7D32"),
        MapMarker(5, "Foodplus", "Main Branch", -1.2980, 36.8320, "#1B5E20"),
        MapMarker(6, "Magunas", "Main Branch", -1.3020, 36.8050, "#1A1A1A"),
        MapMarker(7, "Mathais", "Main Branch", -1.2850, 36.8250, "#F9C900")
    )

    val supermarketAccounts = listOf(
        SupermarketAccount(
            id = 1,
            supermarketName = "Naivas",
            colorHex = "#E8621A",
            description = "Connect your Naivas account",
            benefits = listOf(
                "View your loyalty points",
                "Access exclusive member deals",
                "Track your order history"
            ),
            isConnected = true,
            points = 1250,
            savedAmount = 450,
            logoDrawable = "naivas"
        ),
        SupermarketAccount(
            id = 2,
            supermarketName = "Quickmart",
            colorHex = "#E8192C",
            description = "Connect your Quickmart account",
            benefits = listOf(
                "Sync your Quickmart rewards",
                "Get member-only discounts",
                "One-tap reorder previous items"
            ),
            isConnected = false,
            logoDrawable = "quickmart"
        ),
        SupermarketAccount(
            id = 3,
            supermarketName = "Carrefour",
            colorHex = "#0055A5",
            description = "Connect your Carrefour account",
            benefits = listOf(
                "Link your My Carrefour card",
                "Access Carrefour exclusive deals",
                "View digital receipts"
            ),
            isConnected = true,
            points = 3200,
            savedAmount = 1200,
            logoDrawable = "carrefour"
        )
    )
}
