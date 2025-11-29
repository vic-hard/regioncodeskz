package com.lime.region_codes_kz.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.lime.region_codes_kz.data.repository.InAppReviewCountRepository
import kotlinx.coroutines.launch

abstract class BaseLicensePlatesViewModel(
    private val inAppReviewCountRepository: InAppReviewCountRepository
) : ViewModel() {
    protected fun increaseInAppReviewCount() {
        viewModelScope.launch {
            inAppReviewCountRepository.increaseInAppReviewCount()
        }
    }
}