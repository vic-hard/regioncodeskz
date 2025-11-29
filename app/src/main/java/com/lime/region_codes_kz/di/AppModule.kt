package com.lime.region_codes_kz.di

import android.content.Context
import android.content.res.Resources
import com.google.android.play.core.review.ReviewManager
import com.google.android.play.core.review.ReviewManagerFactory
import com.lime.region_codes_kz.di.qualifiers.DiplomaticLicensePlatesResolverQualifier
import com.lime.region_codes_kz.di.qualifiers.ModernLicensePlatesResolverQualifier
import com.lime.region_codes_kz.di.qualifiers.OldLicensePlatesResolverQualifier
import com.lime.region_codes_kz.resolver.DiplomaticLicensePlatesResolver
import com.lime.region_codes_kz.resolver.LicensePlatesResolver
import com.lime.region_codes_kz.resolver.ModernLicensePlatesResolver
import com.lime.region_codes_kz.resolver.OldLicensePlatesResolver
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
class AppModule {
    @Provides
    fun provideResources(@ApplicationContext context: Context): Resources {
        return context.resources
    }

    @Provides
    @ModernLicensePlatesResolverQualifier
    fun provideModernLicensePlatesResolver(resources: Resources): LicensePlatesResolver {
        return ModernLicensePlatesResolver(resources)
    }

    @Provides
    @OldLicensePlatesResolverQualifier
    fun provideOldLicensePlatesResolver(resources: Resources): LicensePlatesResolver {
        return OldLicensePlatesResolver(resources)
    }

    @Provides
    @DiplomaticLicensePlatesResolverQualifier
    fun provideDiplomaticLicensePlatesResolver(resources: Resources): LicensePlatesResolver {
        return DiplomaticLicensePlatesResolver(resources)
    }

    @Provides
    fun provideInAppReviewManager(@ApplicationContext context: Context): ReviewManager {
        return ReviewManagerFactory.create(context)
    }
}
