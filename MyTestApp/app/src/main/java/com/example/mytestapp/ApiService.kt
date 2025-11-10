package com.example.mytestapp

import retrofit2.http.GET
import retrofit2.http.Query

data class ItemResponse(val items: List<Item>)
data class Item(val name: String, val description: String)

interface ApiService {
    @GET("repositories") // Replace with your endpoint
    suspend fun getItems(@Query("q") query: String): ItemResponse
}