package com.example.marsphotos.fake

import com.example.marsphotos.network.MarsPhoto
object FakeDataSource {
    val photosList = listOf(MarsPhoto("img1", "https://example.test/1.jpg"), MarsPhoto("img2", "https://example.test/2.jpg"))
}
