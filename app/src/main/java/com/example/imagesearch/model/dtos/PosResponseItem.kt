package com.example.imagesearch.model.dtos

// Data class that represents one post from the API response
data class PosResponseItem(

    val body: String,   // Content of the post
    val id: Int,        // Unique ID of the post
    val title: String,  // Title of the post
    val userId: Int     // ID of the user who created the post
)

// this data class act as a template for jason data