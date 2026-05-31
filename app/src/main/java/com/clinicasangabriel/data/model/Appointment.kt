package com.clinicasangabriel.data.model

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(
    tableName = "appointments",
    foreignKeys = [
        ForeignKey(
            entity = Patient::class,
            parentColumns = ["id"],
            childColumns = ["patientId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index(value = ["patientId"]), Index(value = ["date", "time"])]
)
data class Appointment(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val patientId: Long,
    val date: String,           // yyyy-MM-dd
    val time: String,           // HH:mm
    val reason: String,
    val observations: String = "",
    val status: AppointmentStatus = AppointmentStatus.SCHEDULED,
    val durationMinutes: Int = 30,
    val createdAt: Long = System.currentTimeMillis()
)

enum class AppointmentStatus {
    SCHEDULED, COMPLETED, CANCELLED
}
