package dev.himanshu.imagesearchapp.data.model

import kotlinx.serialization.Serializable
@Serializable
data class HitDTO(
    val collections: Int,
    val comments: Int,
    val downloads: Int,
    val id: Int,
    val previewURL: String,
)