package com.jithin.akcademoapplication.feature.products.data.remote.dto

import com.google.gson.annotations.SerializedName

data class RatingDto(
    @SerializedName("rate") val rate: Double,
    @SerializedName("count") val count: Int
)
