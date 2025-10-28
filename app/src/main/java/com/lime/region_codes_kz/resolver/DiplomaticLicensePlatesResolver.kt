package com.lime.region_codes_kz.resolver

import android.content.res.Resources
import com.lime.region_codes_kz.R
import java.lang.IllegalStateException

class DiplomaticLicensePlatesResolver(
    private val resources: Resources
) : LicensePlatesResolver {
    override fun resolve(input: List<String>): String {
        if (input.size > 3)
            throw IllegalStateException("Diplomatic License Plates code can't be longer then 3 numbers")
        if (input.size < 3)
            return ""

        return when(input.joinToString(separator = "")) {
            "001" -> resources.getString(R.string.united_states)
            else -> resources.getString(R.string.diplomatic_not_defined)
        }
    }
}