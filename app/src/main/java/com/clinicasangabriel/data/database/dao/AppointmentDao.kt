package com.clinicasangabriel.data.database.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.model.AppointmentStatus

@Dao
interface AppointmentDao {

    @Query("SELECT * FROM appointments ORDER BY date DESC, time ASC")
    fun getAllAppointments(): LiveData<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE date = :date ORDER BY time ASC")
    fun getAppointmentsByDate(date: String): LiveData<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE patientId = :patientId ORDER BY date DESC, time ASC")
    fun getAppointmentsByPatient(patientId: Long): LiveData<List<Appointment>>

    @Query("SELECT * FROM appointments WHERE id = :id")
    suspend fun getAppointmentById(id: Long): Appointment?

    @Query("""
        SELECT * FROM appointments
        WHERE date = :date
          AND status != 'CANCELLED'
          AND id != :excludeId
        ORDER BY time ASC
    """)
    suspend fun getAppointmentsForDateExcluding(date: String, excludeId: Long): List<Appointment>

    @Query("SELECT COUNT(*) FROM appointments WHERE date = :date AND status = 'COMPLETED'")
    fun getCompletedCountForDate(date: String): LiveData<Int>

    @Query("SELECT COUNT(*) FROM appointments WHERE date = :date AND status = 'SCHEDULED'")
    fun getScheduledCountForDate(date: String): LiveData<Int>

    @Query("SELECT COUNT(*) FROM appointments WHERE date = :date AND status = 'CANCELLED'")
    fun getCancelledCountForDate(date: String): LiveData<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAppointment(appointment: Appointment): Long

    @Update
    suspend fun updateAppointment(appointment: Appointment)

    @Delete
    suspend fun deleteAppointment(appointment: Appointment)

    @Query("UPDATE appointments SET status = :status WHERE id = :id")
    suspend fun updateAppointmentStatus(id: Long, status: AppointmentStatus)
}
