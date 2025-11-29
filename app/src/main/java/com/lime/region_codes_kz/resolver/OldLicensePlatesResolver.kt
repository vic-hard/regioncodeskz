package com.lime.region_codes_kz.resolver

import android.content.res.Resources
import com.lime.region_codes_kz.R
import java.lang.IllegalStateException

class OldLicensePlatesResolver(private val resources: Resources) : LicensePlatesResolver {
    override fun resolve(input: List<String>): String {
        if (input.size > 1)
            throw IllegalStateException("Modern License Plates code can't be longer then 2 numbers")
        if (input.isEmpty())
            return ""

        return when(input.firstOrNull()) {
            "A" -> resources.getString(R.string.almaty)
            "B" -> resources.getString(R.string.almaty_region)
            "C" -> resources.getString(R.string.akmola_region)
            "D" -> resources.getString(R.string.aktobe_region)
            "E" -> resources.getString(R.string.atyrau_region)
            "F" -> resources.getString(R.string.east_kazakhstan_region)
            "H" -> resources.getString(R.string.zhambyl_region)
            "K" -> resources.getString(R.string.ulytau_region)
            "L" -> resources.getString(R.string.west_kazakhstan_region)
            "M" -> resources.getString(R.string.karagandy_region)
            "N" -> resources.getString(R.string.kyzylorda_region)
            "O" -> resources.getString(R.string.akmola_region)
            "P" -> resources.getString(R.string.kostanay_region)
            "R" -> resources.getString(R.string.mangystau_region)
            "S" -> resources.getString(R.string.pavlodar_region)
            "T" -> resources.getString(R.string.north_kazakhstan_region)
            "U" -> resources.getString(R.string.east_kazakhstan_region)
            "V" -> resources.getString(R.string.almaty_region)
            "W" -> resources.getString(R.string.kostanay_region)
            "X" -> resources.getString(R.string.turkestan_region)
            "Z" -> resources.getString(R.string.astana)
            else -> resources.getString(R.string.region_not_defined)
        }
    }

    override fun isValidNumber(numericInput: List<String>): Boolean {
        if (numericInput.size != 1)
            return false

        return validNumbers.contains(
            numericInput.joinToString(separator = "")
        )
    }

    private val validNumbers = setOf(
        "A", // Almaty
        "B", // Almaty Region
        "C", // Akmola Region
        "D", // Aktobe Region
        "E", // Atyrau Region
        "F", // East Kazakhstan Region
        "H", // Zhambyl Region
        "K", // Ulytau Region
        "L", // West Kazakhstan Region
        "M", // Karagandy Region
        "N", // Kyzylorda Region
        "O", // Akmola Region
        "P", // Kostanay Region
        "R", // Mangystau Region
        "S", // Pavlodar Region
        "T", // North Kazakhstan Region
        "U", // East Kazakhstan Region
        "V", // Almaty Region
        "W", // Kostanay Region
        "X", // Turkestan Region
        "Z"  // Astana
    )
}
