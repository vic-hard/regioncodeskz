package com.lime.region_codes_kz.resolver

interface LicensePlatesResolver {
    fun resolve(input: List<String>): String
    fun isValidNumber(numericInput: List<String>): Boolean
}