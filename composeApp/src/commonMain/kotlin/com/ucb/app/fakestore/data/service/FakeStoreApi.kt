package com.ucb.app.fakestore.data.service

import com.ucb.app.fakestore.data.dto.StoreDto
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

class FakeStoreApi(
    private val client: HttpClient
) {
    suspend fun getProducts(): List<StoreDto> {
        return client.get("https://fakestoreapi.com/products").body()
    }
}