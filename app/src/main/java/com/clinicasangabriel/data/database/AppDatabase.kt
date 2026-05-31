package com.clinicasangabriel.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.clinicasangabriel.data.database.dao.AppointmentDao
import com.clinicasangabriel.data.database.dao.PatientDao
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.model.Patient

@Database(
    entities = [Patient::class, Appointment::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun patientDao(): PatientDao
    abstract fun appointmentDao(): AppointmentDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "clinica_san_gabriel_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
