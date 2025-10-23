package com.lime.region_codes_kz.viewmodel

import androidx.lifecycle.ViewModel
import com.lime.region_codes_kz.ui.model.KeyType
import com.lime.region_codes_kz.ui.model.ModernLicensePlatesState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ModernLicensePlatesViewModel @Inject constructor() : ViewModel() {
    private val _state = MutableStateFlow(ModernLicensePlatesState())
    val state = _state.asStateFlow()

    fun onKeyboardButtonClick(text: String, keyType: KeyType) {

    }
}
