package edu.itvo.sales.data.remote.dto

import com.google.gson.annotations.SerializedName

data class CustomerDto(
    val id: String,
    val name: String,
    val lastname: String,
    val email: String,
    val phone: String
)