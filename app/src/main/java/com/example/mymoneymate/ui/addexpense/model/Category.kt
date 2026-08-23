package com.example.mymoneymate.ui.addexpense.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.DirectionsCar
import androidx.compose.material.icons.outlined.HealthAndSafety
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.material.icons.outlined.Payments
import androidx.compose.material.icons.outlined.Restaurant
import androidx.compose.material.icons.outlined.ShoppingBag
import androidx.compose.material.icons.outlined.Theaters
import androidx.compose.ui.graphics.vector.ImageVector

data class Category(
    val id: String,
    val name: String,
    val icon: ImageVector
)

fun defaultCategories(): List<Category> = listOf(
    Category(id = "food", name = "Food", icon = Icons.Outlined.Restaurant),
    Category(id = "transit", name = "Transit", icon = Icons.Outlined.DirectionsCar),
    Category(id = "shopping", name = "Shopping", icon = Icons.Outlined.ShoppingBag),
    Category(id = "entertainment", name = "Entertainment", icon = Icons.Outlined.Theaters),
    Category(id = "housing", name = "Housing", icon = Icons.Outlined.Home),
    Category(id = "health", name = "Health", icon = Icons.Outlined.HealthAndSafety),
    Category(id = "bills", name = "Bills", icon = Icons.Outlined.Payments),
    Category(id = "other", name = "Other", icon = Icons.Outlined.MoreHoriz)
)
