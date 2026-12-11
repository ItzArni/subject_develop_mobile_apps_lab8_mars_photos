package com.example.marsphotos

import com.example.marsphotos.network.MarsApiService
import com.example.marsphotos.data.NetworkMarsPhotosRepository
import kotlinx.coroutines.test.runTest
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.mockwebserver.MockResponse
import okhttp3.mockwebserver.MockWebServer
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import org.junit.Test
import org.junit.Assert.*

class MarsTransportTest {
    @Test fun retrofitMakesGetRequestAndDecodesImageField() = runTest {
        val server = MockWebServer(); server.start()
        try {
            server.enqueue(MockResponse().setHeader("Content-Type", "application/json")
                .setBody("""[{"id":"42","img_src":"https://example.test/mars.jpg"}]"""))
            val api = Retrofit.Builder().baseUrl(server.url("/"))
                .addConverterFactory(Json.asConverterFactory("application/json".toMediaType()))
                .build().create(MarsApiService::class.java)
            val photos = NetworkMarsPhotosRepository(api).getMarsPhotos()
            assertEquals("https://example.test/mars.jpg", photos.single().imgSrc)
            val request = server.takeRequest()
            assertEquals("GET", request.method); assertEquals("/photos", request.path)
        } finally { server.shutdown() }
    }
}
