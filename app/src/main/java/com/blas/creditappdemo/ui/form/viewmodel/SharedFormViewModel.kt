package com.blas.creditappdemo.ui.form.viewmodel

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class SharedFormViewModel @Inject constructor() : ViewModel() {
    
    // Example form data
    private val _formData = MutableStateFlow(FormData())
    val formData: StateFlow<FormData> = _formData

    fun updateStep1(
        fullName: String,
        phoneNumber: String,
        monthlyIncome: Long,
        loanPurpose: String
    ) {
        _formData.value = _formData.value.copy(
            fullName = fullName,
            phoneNumber = phoneNumber,
            monthlyIncome = monthlyIncome,
            loanPurpose = loanPurpose
        )
    }

    // Add more update methods for other steps...
}

data class FormData(
    val fullName: String = "",
    val phoneNumber: String = "",
    val monthlyIncome: Long = 0,
    val loanPurpose: String = "",
    val address: String = "",
    val income: Long = 0,
    val creditAmount: Long = 0
)