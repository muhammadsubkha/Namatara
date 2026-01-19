package com.example.namatara.data.model

data class DestinationResponse(
    val statusCode: Int,
    val message: String,
    val data: List<DestinationItem>
)