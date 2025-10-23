package com.lime.region_codes_kz.resolver

import android.content.res.Resources
import com.lime.region_codes_kz.R
import java.lang.IllegalStateException

class ModernLicensePlatesResolver(private val resources: Resources) : LicensePlatesResolver {
    override fun resolve(input: List<String>): String {
        if (input.size > 2)
            throw IllegalStateException("Modern License Plates code can't be longer then 2 numbers")
        if (input.size < 2)
            return ""

        return when(input.joinToString(separator = "")) {
            "01" -> resources.getString(R.string.astana)
            "02" -> resources.getString(R.string.almaty)
            "03" -> resources.getString(R.string.akmola_region)
            "04" -> resources.getString(R.string.aktobe_region)
            "05" -> resources.getString(R.string.almaty_region)
            "06" -> resources.getString(R.string.atyrau_region)
            "07" -> resources.getString(R.string.west_kazakhstan_region)
            "08" -> resources.getString(R.string.zhambyl_region)
            "09" -> resources.getString(R.string.karagandy_region)
            "10" -> resources.getString(R.string.kostanay_region)
            "11" -> resources.getString(R.string.kyzylorda_region)
            "12" -> resources.getString(R.string.mangystau_region)
            "13" -> resources.getString(R.string.turkestan_region)
            "14" -> resources.getString(R.string.pavlodar_region)
            "15" -> resources.getString(R.string.north_kazakhstan_region)
            "16" -> resources.getString(R.string.east_kazakhstan_region)
            "17" -> resources.getString(R.string.shymkent)
            "18" -> resources.getString(R.string.abai_region)
            "19" -> resources.getString(R.string.jetisu_region)
            "20" -> resources.getString(R.string.ulytau_region)
            else -> resources.getString(R.string.region_not_defined)
        }
    }
}
