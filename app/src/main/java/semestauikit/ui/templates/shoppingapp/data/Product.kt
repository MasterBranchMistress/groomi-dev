package com.semestalabs.semestauikit.ui.templates.shoppingapp.data

import androidx.annotation.DrawableRes
import com.dev.groomi.R

data class Product(
    val id: Int,
    val name: String,
    val brand: String,
    val rating: Float,
    val totalRating: Int,
    val normalPrice: Double,
    val specialPrice: Double,
    val discount: Int,
    val description: String,
    @DrawableRes val image: Int
)

val fashionProducts = listOf(
    Product(
        id = 1,
        name = "Classic Canvas Tote Bag",
        brand = "CarryAll",
        rating = 4.5f,
        totalRating = 7078,
        normalPrice = 39.99,
        specialPrice = 29.99,
        discount = 25,
        description = "A versatile and spacious canvas tote bag designed for daily use. Crafted from " +
                "durable, eco-friendly fabric with sturdy handles and a minimalist design. Perfect " +
                "for shopping, work, or casual outings."
        ,
        image = R.drawable.sample_image_tote_bag_fashion
    ),
    Product(
        id = 2,
        name = "High-Waisted Straight Jeans",
        brand = "DenimEase",
        rating = 4.8f,
        totalRating = 1245,
        normalPrice = 49.99,
        specialPrice = 39.99,
        discount = 20,
        description = "Classic high-waisted straight jeans that hug your curves in all the right places. " +
                "Durable stretch denim for all-day wear.",
        image = R.drawable.sample_image_jeans_fashion
    ),
    Product(
        id = 3,
        name = "Leather Crossbody Bag",
        brand = "Bagora",
        rating = 4.2f,
        totalRating = 2345,
        normalPrice = 99.99,
        specialPrice = 74.99,
        discount = 25,
        description = "Stylish and compact leather crossbody bag with adjustable straps. Perfect for " +
                "daily use or weekend outings.",
        image = R.drawable.sample_image_bag_fashion
    ),
    Product(
        id = 4,
        name = "Cozy Knitted Shawl",
        brand = "WarmWeave",
        rating = 4.7f,
        totalRating = 1567,
        normalPrice = 49.99,
        specialPrice = 34.99,
        discount = 30,
        description = "A soft and elegant knitted shawl made from premium wool-blend yarn, providing " +
                "ultimate warmth and comfort. Designed with intricate patterns and a versatile style, " +
                "perfect for layering during chilly evenings or cozy indoor moments.",
        image = R.drawable.sample_image_knited_fashion
    ),
    Product(
        id = 5,
        name = "Casual Sneakers",
        brand = "StrideFlex",
        rating = 4.6f,
        totalRating = 987,
        normalPrice = 59.99,
        specialPrice = 44.99,
        discount = 25,
        description = "Lightweight and breathable sneakers for everyday wear. Stylish design combined " +
                "with cushioned insoles for comfort.",
        image = R.drawable.sample_image_sport_shoes_fashion
    ),
    Product(
        id = 6,
        name = "Classic Oxford Shirt",
        brand = "StyleForm",
        rating = 4.9f,
        totalRating = 3456,
        normalPrice = 69.99,
        specialPrice = 49.99,
        discount = 29,
        description = "A timeless classic Oxford shirt made from premium cotton for superior comfort " +
                "and style. Perfect for formal occasions or casual outings, featuring a tailored fit " +
                "and breathable fabric.",
        image = R.drawable.sample_image_shirt_fashion
    ),
    Product(
        id = 7,
        name = "Classic Bomber Jacket",
        brand = "AeroStyle",
        rating = 4.3f,
        totalRating = 5678,
        normalPrice = 99.99,
        specialPrice = 74.99,
        discount = 25,
        description = "A sleek and modern bomber jacket crafted with lightweight, water-resistant " +
                "fabric. Features ribbed cuffs, a zip-front closure, and a soft inner lining for " +
                "warmth and style. Perfect for casual outings or evening wear.",
        image = R.drawable.sample_image_jacket_fashion
    ),
    Product(
        id = 8,
        name = "Leather Ankle Boots",
        brand = "StepCraft",
        rating = 4.4f,
        totalRating = 890,
        normalPrice = 129.99,
        specialPrice = 99.99,
        discount = 23,
        description = "Stylish and durable leather ankle boots designed for both comfort and elegance. " +
                "Featuring a cushioned insole, slip-resistant sole, and a sleek design with side zippers " +
                "for easy wear. Perfect for casual and semi-formal outfits.",
        image = R.drawable.sample_image_boots_fashion
    ),
    Product(
        id = 9,
        name = "Casual Cotton T-Shirt",
        brand = "ComfiWear",
        rating = 4.1f,
        totalRating = 4567,
        normalPrice = 29.99,
        specialPrice = 0.0,
        discount = 0,
        description = "A soft and breathable casual T-shirt made from 100% premium cotton. Features " +
                "a classic crew neck, relaxed fit, and durable fabric perfect for everyday wear. " +
                "Available in multiple colors to suit your style.",
        image = R.drawable.sample_image_tshirt_fashion
    ),
    Product(
        id = 10,
        name = "Rugged Leather Work Boots",
        brand = "ToughStride",
        rating = 4.5f,
        totalRating = 6789,
        normalPrice = 149.99,
        specialPrice = 0.0,
        discount = 0,
        description = "Durable and rugged work boots made from premium full-grain leather. Designed " +
                "with a sturdy slip-resistant sole, padded collar for comfort, and reinforced stitching " +
                "for long-lasting wear. Ideal for outdoor adventures or heavy-duty work.",
        image = R.drawable.sample_image_man_boots_fashion
    )
)
