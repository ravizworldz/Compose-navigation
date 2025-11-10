package com.example.mytestapp

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(private val repository: ItemRepository) : ViewModel() {

    private val _items = MutableStateFlow(ItemResponse(emptyList()))
    val items: StateFlow<ItemResponse>  get() = _items

    fun fetchItems() {
        Log.e("======", "fetchItems called")
        viewModelScope.launch {
            try {
                Log.e("======", "fetchItems called try")
                _items.value = repository.fetchItems()
            } catch (e: Exception) {
                e.printStackTrace()
                Log.e("======", "fetchItems called e : " + e.message)
            }
        }
    }
}