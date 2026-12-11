package com.example.marsphotos.network

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import retrofit2.http.GET

@Serializable
data class MarsPhoto(val id: String, @SerialName("img_src") val imgSrc: String)
interface MarsApiService {
    @GET("photos") suspend fun getPhotos(): List<MarsPhoto>
}
