package com.example.mytestapp

import javax.inject.Inject

class ItemRepository @Inject constructor(private val apiService: ApiService) {
    suspend fun fetchItems() = apiService.getItems("ATL")
}