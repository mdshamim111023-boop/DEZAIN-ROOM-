package com.example.model

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.AutoAwesome
import androidx.compose.material.icons.outlined.Badge
import androidx.compose.material.icons.outlined.Checkroom
import androidx.compose.material.icons.outlined.CreditCard
import androidx.compose.material.icons.outlined.DryCleaning
import androidx.compose.material.icons.outlined.SmartDisplay
import androidx.compose.material.icons.outlined.SportsEsports
import androidx.compose.material.icons.outlined.ViewCarousel
import androidx.compose.ui.graphics.vector.ImageVector

data class CategoryItem(
  val id: String,
  val name: String,
  val price: String,
  val priceValue: Int,
  val icon: ImageVector,
  val description: String,
  val deliveryTime: String,
  val tags: List<String>
)

val defaultCategories = listOf(
  CategoryItem(
    id = "jersey",
    name = "Jersey",
    price = "$29",
    priceValue = 29,
    icon = Icons.Outlined.Checkroom,
    description = "Custom sublimation sports jersey, esports kit, and team typography.",
    deliveryTime = "24-48 Hours",
    tags = listOf("sports", "apparel", "sublimation", "jersey")
  ),
  CategoryItem(
    id = "tshirt",
    name = "T-Shirt",
    price = "$19",
    priceValue = 19,
    icon = Icons.Outlined.DryCleaning,
    description = "Modern streetwear, typography, merchandise, and vector graphic tees.",
    deliveryTime = "24 Hours",
    tags = listOf("apparel", "clothing", "tshirt", "t-shirt")
  ),
  CategoryItem(
    id = "student_id",
    name = "Student ID",
    price = "$10",
    priceValue = 10,
    icon = Icons.Outlined.Badge,
    description = "Official academic smart ID card design with barcode and lanyard mockup.",
    deliveryTime = "12-24 Hours",
    tags = listOf("id", "student", "card", "academic")
  ),
  CategoryItem(
    id = "visiting_card",
    name = "Visiting Card",
    price = "$15",
    priceValue = 15,
    icon = Icons.Outlined.CreditCard,
    description = "Luxury business card, foil stamp preview, and minimalist corporate cards.",
    deliveryTime = "24 Hours",
    tags = listOf("business", "card", "visiting", "corporate")
  ),
  CategoryItem(
    id = "logo",
    name = "Logo",
    price = "$45",
    priceValue = 45,
    icon = Icons.Outlined.AutoAwesome,
    description = "Premium branding logo, mascot, minimalist glyphs, and vector source files.",
    deliveryTime = "48 Hours",
    tags = listOf("branding", "vector", "mascot", "logo")
  ),
  CategoryItem(
    id = "banner",
    name = "Banner",
    price = "$35",
    priceValue = 35,
    icon = Icons.Outlined.ViewCarousel,
    description = "Social media headers, outdoor flex banners, rollups, and billboard layouts.",
    deliveryTime = "24 Hours",
    tags = listOf("banner", "social", "header", "flex")
  ),
  CategoryItem(
    id = "gaming_thumb",
    name = "Gaming Thumb",
    price = "$12",
    priceValue = 12,
    icon = Icons.Outlined.SportsEsports,
    description = "High-CTR 3D gaming thumbnail with vibrant lighting and dynamic text.",
    deliveryTime = "12 Hours",
    tags = listOf("gaming", "thumbnail", "thumb", "stream")
  ),
  CategoryItem(
    id = "yt_thumb",
    name = "YT Thumb",
    price = "$12",
    priceValue = 12,
    icon = Icons.Outlined.SmartDisplay,
    description = "Viral YouTube thumbnail designed for maximum click-through rate.",
    deliveryTime = "12 Hours",
    tags = listOf("youtube", "yt", "thumbnail", "thumb", "video")
  )
)
