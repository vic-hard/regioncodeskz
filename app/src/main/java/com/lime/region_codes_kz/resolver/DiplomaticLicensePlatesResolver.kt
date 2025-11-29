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
            "002" -> resources.getString(R.string.iran)
            "003" -> resources.getString(R.string.china)
            "004" -> resources.getString(R.string.turkey)
            "005" -> resources.getString(R.string.germany)
            "006" -> resources.getString(R.string.pakistan)
            "007" -> resources.getString(R.string.israel)
            "008" -> resources.getString(R.string.india)
            "009" -> resources.getString(R.string.canada)
            "010" -> resources.getString(R.string.north_korea)
            "011" -> resources.getString(R.string.france)
            "012" -> resources.getString(R.string.mongolia)
            "013" -> resources.getString(R.string.italy)
            "014" -> resources.getString(R.string.cuba)
            "015" -> resources.getString(R.string.hungary)
            "016" -> resources.getString(R.string.libya)
            "017" -> resources.getString(R.string.romania)
            "018" -> resources.getString(R.string.united_kingdom)
            "019" -> resources.getString(R.string.russia)
            "020" -> resources.getString(R.string.armenia)
            "021" -> resources.getString(R.string.japan)
            "022" -> resources.getString(R.string.switzerland)
            "023" -> resources.getString(R.string.uzbekistan)
            "024" -> resources.getString(R.string.palestine)
            "025" -> resources.getString(R.string.south_korea)
            "026" -> resources.getString(R.string.egypt)
            "027" -> resources.getString(R.string.czech_republic)
            "028" -> resources.getString(R.string.lithuania)
            "029" -> resources.getString(R.string.georgia)
            "031" -> resources.getString(R.string.tajikistan)
            "032" -> resources.getString(R.string.poland)
            "033" -> resources.getString(R.string.bulgaria)
            "034" -> resources.getString(R.string.ukraine)
            "035" -> resources.getString(R.string.afghanistan)
            "036" -> resources.getString(R.string.central_asia_recep)
            "037" -> resources.getString(R.string.unicef)
            "038" -> resources.getString(R.string.lebanon)
            "039" -> resources.getString(R.string.kyrgyzstan)
            "040" -> resources.getString(R.string.european_union)
            "041" -> resources.getString(R.string.vatican_city)
            "042" -> resources.getString(R.string.netherlands)
            "043" -> resources.getString(R.string.croatia)
            "044" -> resources.getString(R.string.australia)
            "045" -> resources.getString(R.string.unhcr)
            "046" -> resources.getString(R.string.unesco)
            "047" -> resources.getString(R.string.mir)
            "048" -> resources.getString(R.string.aral_fund)
            "049" -> resources.getString(R.string.malaysia)
            "050" -> resources.getString(R.string.greece)
            "051" -> resources.getString(R.string.belgium)
            "052" -> resources.getString(R.string.saudi_arabia)
            "053" -> resources.getString(R.string.islamic_dev_bank)
            "054" -> resources.getString(R.string.belarus)
            "055" -> resources.getString(R.string.asian_dev_bank)
            "056" -> resources.getString(R.string.iom)
            "057" -> resources.getString(R.string.eurasian_econ_comm)
            "058" -> resources.getString(R.string.osce)
            "059" -> resources.getString(R.string.thailand)
            "060" -> resources.getString(R.string.latvia)
            "061" -> resources.getString(R.string.turkmenistan)
            "062" -> resources.getString(R.string.spain)
            "063" -> resources.getString(R.string.unodc)
            "064" -> resources.getString(R.string.red_cross)
            "065" -> resources.getString(R.string.united_nations)
            "067" -> resources.getString(R.string.sweden)
            "068" -> resources.getString(R.string.austria)
            "069" -> resources.getString(R.string.yemen)
            "070" -> resources.getString(R.string.malta)
            "071" -> resources.getString(R.string.south_africa)
            "072" -> resources.getString(R.string.norway)
            "073" -> resources.getString(R.string.azerbaijan)
            "074" -> resources.getString(R.string.slovakia)
            "075" -> resources.getString(R.string.denmark)
            "076" -> resources.getString(R.string.finland)
            "078" -> resources.getString(R.string.ifc)
            "079" -> resources.getString(R.string.uae)
            "080" -> resources.getString(R.string.cica)
            "081" -> resources.getString(R.string.eurasian_dev_bank)
            "082" -> resources.getString(R.string.brazil)
            "083" -> resources.getString(R.string.aids_project)
            "084" -> resources.getString(R.string.oman)
            "085" -> resources.getString(R.string.jordan)
            "086" -> resources.getString(R.string.who)
            "087" -> resources.getString(R.string.vietnam)
            "088" -> resources.getString(R.string.qatar)
            "089" -> resources.getString(R.string.iraq)
            "097" -> resources.getString(R.string.undp)
            "100" -> resources.getString(R.string.mfa)
            else -> resources.getString(R.string.diplomatic_not_defined)
        }
    }

    override fun isValidNumber(numericInput: List<String>): Boolean {
        if (numericInput.size != 3)
            return false

        return validNumbers.contains(
            numericInput.joinToString(separator = "")
        )
    }

    private val validNumbers = setOf(
        "001", // United States
        "002", // Iran
        "003", // China
        "004", // Turkey
        "005", // Germany
        "006", // Pakistan
        "007", // Israel
        "008", // India
        "009", // Canada
        "010", // North Korea
        "011", // France
        "012", // Mongolia
        "013", // Italy
        "014", // Cuba
        "015", // Hungary
        "016", // Libya
        "017", // Romania
        "018", // United Kingdom
        "019", // Russia
        "020", // Armenia
        "021", // Japan
        "022", // Switzerland
        "023", // Uzbekistan
        "024", // Palestine
        "025", // South Korea
        "026", // Egypt
        "027", // Czech Republic
        "028", // Lithuania
        "029", // Georgia
        "031", // Tajikistan
        "032", // Poland
        "033", // Bulgaria
        "034", // Ukraine
        "035", // Afghanistan
        "036", // Central Asia Recep
        "037", // UNICEF
        "038", // Lebanon
        "039", // Kyrgyzstan
        "040", // European Union
        "041", // Vatican City
        "042", // Netherlands
        "043", // Croatia
        "044", // Australia
        "045", // UNHCR
        "046", // UNESCO
        "047", // MIR
        "048", // Aral Fund
        "049", // Malaysia
        "050", // Greece
        "051", // Belgium
        "052", // Saudi Arabia
        "053", // Islamic Development Bank
        "054", // Belarus
        "055", // Asian Development Bank
        "056", // IOM
        "057", // Eurasian Economic Commission
        "058", // OSCE
        "059", // Thailand
        "060", // Latvia
        "061", // Turkmenistan
        "062", // Spain
        "063", // UNODC
        "064", // Red Cross
        "065", // United Nations
        "067", // Sweden
        "068", // Austria
        "069", // Yemen
        "070", // Malta
        "071", // South Africa
        "072", // Norway
        "073", // Azerbaijan
        "074", // Slovakia
        "075", // Denmark
        "076", // Finland
        "078", // IFC
        "079", // UAE
        "080", // CICA
        "081", // Eurasian Development Bank
        "082", // Brazil
        "083", // AIDS Project
        "084", // Oman
        "085", // Jordan
        "086", // WHO
        "087", // Vietnam
        "088", // Qatar
        "089", // Iraq
        "097", // UNDP
        "100"  // Ministry of Foreign Affairs (MFA)
    )
}