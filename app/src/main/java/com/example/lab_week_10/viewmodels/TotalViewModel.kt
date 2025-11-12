package com.example.lab_week_10.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class TotalViewModel: ViewModel() {
    private val _total = MutableLiveData<Int>(0)

    val total: LiveData<Int>
        get() = _total


    fun incrementTotal() {
        // Get the current value, add 1, and set it as the new value
        val currentTotal = _total.value ?: 0 // Use 0 if the value is null
        _total.value = currentTotal + 1
    }
}