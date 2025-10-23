package com.lime.region_codes_kz.ui.model

sealed class KeyType {
    data object Number : KeyType()
    data object Letter : KeyType()
    data object Delete : KeyType()
}
