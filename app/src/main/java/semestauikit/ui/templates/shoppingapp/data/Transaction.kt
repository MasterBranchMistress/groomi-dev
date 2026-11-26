package com.semestalabs.semestauikit.ui.templates.shoppingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class Transaction(
    val id: Int,
    val userId: Int,
    val date: String,
    val totalAmount: Double,
    val status: String,
    val paymentMethod: String,
    val items: List<TransactionItem>
)

data class TransactionItem(
    val productId: Int,
    val name: String,
    val quantity: Int,
    val pricePerUnit: Double,
    val totalPrice: Double,
    @DrawableRes val image: Int
)

val transactionHistory = listOf(
    Transaction(
        id = 1,
        userId = 101,
        date = "2024-12-01",
        totalAmount = 69.98,
        status = "Order in Delivery",
        paymentMethod = "Credit Card",
        items = listOf(
            TransactionItem(
                productId = 1,
                name = "Classic Canvas Tote Bag",
                quantity = 1,
                pricePerUnit = 29.99,
                totalPrice = 29.99,
                image = R.drawable.sample_image_tote_bag_fashion
            ),
            TransactionItem(
                productId = 2,
                name = "High-Waisted Straight Jeans",
                quantity = 1,
                pricePerUnit = 39.99,
                totalPrice = 39.99,
                image = R.drawable.sample_image_jeans_fashion
            )
        )
    ),
    Transaction(
        id = 2,
        userId = 102,
        date = "2024-12-05",
        totalAmount = 209.97,
        status = "Order Completed",
        paymentMethod = "PayPal",
        items = listOf(
            TransactionItem(
                productId = 3,
                name = "Leather Crossbody Bag",
                quantity = 1,
                pricePerUnit = 74.99,
                totalPrice = 74.99,
                image = R.drawable.sample_image_bag_fashion
            ),
            TransactionItem(
                productId = 4,
                name = "Cozy Knitted Shawl",
                quantity = 1,
                pricePerUnit = 34.99,
                totalPrice = 34.99,
                image = R.drawable.sample_image_knited_fashion
            ),
            TransactionItem(
                productId = 5,
                name = "Leather Ankle Boots",
                quantity = 1,
                pricePerUnit = 99.99,
                totalPrice = 99.99,
                image = R.drawable.sample_image_knited_fashion
            )
        )
    ),
    Transaction(
        id = 3,
        userId = 103,
        date = "2024-12-10",
        totalAmount = 134.97,
        status = "Order Completed",
        paymentMethod = "Cash on Delivery",
        items = listOf(
            TransactionItem(
                productId = 5,
                name = "Casual Sneakers",
                quantity = 3,
                pricePerUnit = 44.99,
                totalPrice = 134.97,
                image = R.drawable.sample_image_sport_shoes_fashion
            )
        )
    ),
    Transaction(
        id = 4,
        userId = 104,
        date = "2024-12-12",
        totalAmount = 174.97,
        status = "Order Completed",
        paymentMethod = "Credit Card",
        items = listOf(
            TransactionItem(
                productId = 6,
                name = "Classic Oxford Shirt",
                quantity = 2,
                pricePerUnit = 49.99,
                totalPrice = 99.98,
                image = R.drawable.sample_image_shirt_fashion
            ),
            TransactionItem(
                productId = 7,
                name = "Classic Bomber Jacket",
                quantity = 1,
                pricePerUnit = 74.99,
                totalPrice = 74.99,
                image = R.drawable.sample_image_jacket_fashion
            )
        )
    ),
    Transaction(
        id = 5,
        userId = 105,
        date = "2024-12-15",
        totalAmount = 99.99,
        status = "Cancelled",
        paymentMethod = "Debit Card",
        items = listOf(
            TransactionItem(
                productId = 8,
                name = "Leather Ankle Boots",
                quantity = 1,
                pricePerUnit = 99.99,
                totalPrice = 99.99,
                image = R.drawable.sample_image_boots_fashion
            )
        )
    )
)
