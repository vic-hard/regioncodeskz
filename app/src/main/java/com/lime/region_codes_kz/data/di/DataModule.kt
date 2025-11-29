package com.lime.region_codes_kz.data.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import com.lime.region_codes_kz.data.di.qualifiers.InAppReviewCount
import com.lime.region_codes_kz.data.inAppReviewCountDataStore
import com.lime.region_codes_kz.data.repository.InAppReviewCountRepository
import com.lime.region_codes_kz.data.repository.InAppReviewCountRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.components.ViewModelComponent
import dagger.hilt.android.qualifiers.ApplicationContext

@Module
@InstallIn(ViewModelComponent::class)
class DataModule {

    @Provides
    @InAppReviewCount
    fun provideInAppReviewCountDataStore(
        @ApplicationContext context: Context
    ): DataStore<Preferences> {
        return context.inAppReviewCountDataStore
    }

    @Provides
    fun provideInAppReviewCountRepository(
        @InAppReviewCount dataStore: DataStore<Preferences>
    ): InAppReviewCountRepository {
        return InAppReviewCountRepositoryImpl(dataStore)
    }

}