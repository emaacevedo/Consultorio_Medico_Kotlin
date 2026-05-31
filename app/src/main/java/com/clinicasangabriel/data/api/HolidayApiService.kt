package com.clinicasangabriel.data.api

import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

/**
 * API interface to consume a public holiday/calendar API.
 * Uses the Nager.Date public holidays API (https://date.nager.at) to
 * show Salvadoran public holidays in the daily agenda.
 */
interface HolidayApiService {

    @GET("api/v3/PublicHolidays/{year}/{countryCode}")
    suspend fun getPublicHolidays(
        @Path("year") year: Int,
        @Path("countryCode") countryCode: String
    ): Response<List<PublicHoliday>>
}

data class PublicHoliday(
    val date: String,
    val localName: String,
    val name: String,
    val countryCode: String,
    val fixed: Boolean,
    val global: Boolean
)
