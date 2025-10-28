package com.lime.region_codes_kz.ui.drawer

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.lime.region_codes_kz.R
import com.lime.region_codes_kz.ui.navigation.destinations.Destination
import com.lime.region_codes_kz.ui.navigation.destinations.DiplomaticLicensePlates
import com.lime.region_codes_kz.ui.navigation.destinations.ModernLicensePlates
import com.lime.region_codes_kz.ui.navigation.destinations.OldLicensePlates

sealed class DrawerItem<T : Destination>(val route: T, @DrawableRes val iconResId: Int, @StringRes val titleResId: Int) {
    data object NewNumbers : DrawerItem<ModernLicensePlates>(
        ModernLicensePlates,
        R.drawable.ic_new_numbers_drawer24dp,
        R.string.modern_plates_drawer_item_title
    )

    data object OldNumbers : DrawerItem<OldLicensePlates>(
        OldLicensePlates,
        R.drawable.ic_old_numbers_drawer24dp,
        R.string.old_plates_drawer_item_title
    )

    data object DiplomaticNumbers : DrawerItem<DiplomaticLicensePlates>(
        DiplomaticLicensePlates,
        R.drawable.ic_diplomatic_numbers_drawer24dp,
        R.string.diplomatic_plates_drawer_item_title
    )
}
