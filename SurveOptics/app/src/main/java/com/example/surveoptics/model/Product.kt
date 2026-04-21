package com.example.surveoptics.model

import com.example.surveoptics.R

data class Product(
    val id: Int,
    val name: String,
    val category: String,
    val price: String,
    val imageRes: Int, // Changed from String to Int
    val description: String
)

val sampleProducts = listOf(
    Product(1, "Aviator Classic", "Sunglasses", "₹1200", R.drawable.g1, "Timeless gold frames."),
    Product(2, "Wayfarer Retro", "Sunglasses", "₹950", R.drawable.g2, "Bold black frames."),
    Product(3, "Titanium Square", "Eyeglasses", "₹1500", R.drawable.g3, "Lightweight and durable."),
    Product(4, "Crystal Clear Square", "Eyeglasses", "₹1,599", R.drawable.g4, "Modern transparent frames for a clean look."),
    Product(5, "Matte Blue Rectangle", "Eyeglasses", "₹2,100", R.drawable.g5, "Professional rectangle frames in navy."),
    Product(6, "Round Harry Style", "Eyeglasses", "₹1,750", R.drawable.g6, "Classic round frames in vintage gold."),
    Product(7, "Polarized Sports", "Sunglasses", "₹2,999", R.drawable.g7, "Wrap-around protection for athletes.")
)