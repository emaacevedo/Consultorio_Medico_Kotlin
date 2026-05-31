package com.clinicasangabriel.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "patients")
data class Patient(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val firstName: String,
    val lastName: String,
    val dui: String,
    val birthDate: String,
    val phone: String,
    val email: String = "",
    val address: String = "",
    val bloodType: String = "",
    val allergies: String = "",
    val createdAt: Long = System.currentTimeMillis()
) {
    val fullName: String get() = "$firstName $lastName"
}
