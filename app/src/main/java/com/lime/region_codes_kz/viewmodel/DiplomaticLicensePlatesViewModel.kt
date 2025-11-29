package com.lime.region_codes_kz.viewmodel

import com.lime.region_codes_kz.data.repository.InAppReviewCountRepository
import com.lime.region_codes_kz.di.qualifiers.DiplomaticLicensePlatesResolverQualifier
import com.lime.region_codes_kz.resolver.LicensePlatesResolver
import com.lime.region_codes_kz.ui.model.KeyType
import com.lime.region_codes_kz.ui.model.ModernLicensePlatesState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

private const val MODERN_LICENSE_PlATES_LENGTH = 3
@HiltViewModel
class DiplomaticLicensePlatesViewModel @Inject constructor(
    @DiplomaticLicensePlatesResolverQualifier private val licensePlatesResolver: LicensePlatesResolver,
    inAppReviewCountRepository: InAppReviewCountRepository
) : BaseLicensePlatesViewModel(inAppReviewCountRepository) {
    private val _state = MutableStateFlow(ModernLicensePlatesState())
    val state = _state.asStateFlow()

    fun onKeyboardButtonClick(text: String, keyType: KeyType) {
        if (keyType == KeyType.Delete) {
            onDeleteClick()
        } else {
            processUserInput(text)
            validateAndIncreaseInAppUpdateCount()
        }
    }

    private fun onDeleteClick() {
        _state.update {
            it.copy(selectedSymbols = listOf(), regionString = "")
        }
    }

    private fun processUserInput(text: String) {
        if (!isInputAllowed())
            return
        val updatedSymbols = addSymbolToCurrentList(text)
        _state.update {
            it.copy(selectedSymbols = updatedSymbols)
        }
        updateRegionString()
    }

    private fun validateAndIncreaseInAppUpdateCount() {
        val number = state.value.selectedSymbols
        if (licensePlatesResolver.isValidNumber(number)) {
            increaseInAppReviewCount()
        }
    }

    private fun isInputAllowed(): Boolean =
        state.value.selectedSymbols.size < MODERN_LICENSE_PlATES_LENGTH

    private fun addSymbolToCurrentList(text: String): List<String> {
        return state.value.selectedSymbols.toMutableList().run {
            add(text)
            this
        }
    }

    private fun updateRegionString() {
        val regionString = licensePlatesResolver.resolve(
            state.value.selectedSymbols
        )
        if (regionString != state.value.regionString) {
            _state.update {
                it.copy(regionString = regionString)
            }
        }
    }
}
