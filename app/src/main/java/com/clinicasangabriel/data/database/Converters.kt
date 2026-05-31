package com.clinicasangabriel.data.database

import androidx.room.TypeConverter
import com.clinicasangabriel.data.model.AppointmentStatus

class Converters {

    @TypeConverter
    fun fromAppointmentStatus(status: AppointmentStatus): String = status.name

    @TypeConverter
    fun toAppointmentStatus(value: String): AppointmentStatus =
        AppointmentStatus.valueOf(value)
}
