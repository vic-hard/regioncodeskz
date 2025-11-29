package com.lime.region_codes_kz.viewmodel

import com.lime.region_codes_kz.data.repository.InAppReviewCountRepository
import com.lime.region_codes_kz.di.qualifiers.OldLicensePlatesResolverQualifier
import com.lime.region_codes_kz.resolver.LicensePlatesResolver
import com.lime.region_codes_kz.ui.model.KeyType
import com.lime.region_codes_kz.ui.model.OldLicensePlatesState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class OldLicensePlatesViewModel @Inject constructor(
    @OldLicensePlatesResolverQualifier private val licensePlatesResolver: LicensePlatesResolver,
    inAppReviewCountRepository: InAppReviewCountRepository
) : BaseLicensePlatesViewModel(inAppReviewCountRepository) {
   private val _state = MutableStateFlow(OldLicensePlatesState())
   val state = _state.asStateFlow()

   fun onKeyboardButtonClick(text: String, keyType: KeyType) {
       when(keyType) {
           KeyType.Delete -> {
               onDeleteCLick()
           }
           else -> {
               processUserInput(text)
               validateAndIncreaseInAppUpdateCount()
           }
       }
   }

    private fun onDeleteCLick() {
        _state.update {
            it.copy(selectedSymbol = "", regionString = "")
        }
    }

    private fun processUserInput(text: String) {
        _state.update {
            it.copy(selectedSymbol = text)
        }
        val regionString = licensePlatesResolver.resolve(
            listOf(state.value.selectedSymbol)
        )
        _state.update {
            it.copy(regionString = regionString)
        }
    }

    private fun validateAndIncreaseInAppUpdateCount() {
        val number = listOf(state.value.selectedSymbol)
        if (licensePlatesResolver.isValidNumber(number)) {
            increaseInAppReviewCount()
        }
    }
}
