package com.lime.region_codes_kz.data.repository

import com.lime.region_codes_kz.data.InAppReviewCountData
import kotlinx.coroutines.flow.Flow

const val MAX_COUNT_BEFORE_REVIEW = 5
interface InAppReviewCountRepository {
    suspend fun increaseInAppReviewCount()
    fun getInAppReviewCount(): Flow<InAppReviewCountData>
}