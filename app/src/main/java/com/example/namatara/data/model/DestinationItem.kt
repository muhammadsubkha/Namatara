package com.example.namatara.data.model

import com.google.gson.annotations.SerializedName

data class DestinationItem(
    @SerializedName("id")
    val id: String?,

    @SerializedName("name")
    val name: String?,

    @SerializedName("description")
    val description: String?,

    @SerializedName("location")
    val location: String?,

    @SerializedName("price")
    val price: Double?,

    @SerializedName("imageUrl")
    val imageUrl: String?,

    @SerializedName("rating")
    val rating: Double?,

    @SerializedName("categoryId")
    val categoryId: String?
)