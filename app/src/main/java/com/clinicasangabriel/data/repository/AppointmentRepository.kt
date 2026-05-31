package com.clinicasangabriel.data.repository

import androidx.lifecycle.LiveData
import com.clinicasangabriel.data.database.dao.AppointmentDao
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.model.AppointmentStatus

class AppointmentRepository(private val appointmentDao: AppointmentDao) {

    val allAppointments: LiveData<List<Appointment>> = appointmentDao.getAllAppointments()

    fun getAppointmentsByDate(date: String): LiveData<List<Appointment>> =
        appointmentDao.getAppointmentsByDate(date)

    fun getAppointmentsByPatient(patientId: Long): LiveData<List<Appointment>> =
        appointmentDao.getAppointmentsByPatient(patientId)

    fun getCompletedCountForDate(date: String): LiveData<Int> =
        appointmentDao.getCompletedCountForDate(date)

    fun getScheduledCountForDate(date: String): LiveData<Int> =
        appointmentDao.getScheduledCountForDate(date)

    fun getCancelledCountForDate(date: String): LiveData<Int> =
        appointmentDao.getCancelledCountForDate(date)

    suspend fun getAppointmentById(id: Long): Appointment? =
        appointmentDao.getAppointmentById(id)

    /**
     * Checks if a given time slot conflicts with existing appointments on the same date.
     * A conflict occurs when the proposed appointment overlaps with an existing one.
     */
    suspend fun hasTimeConflict(date: String, time: String, durationMinutes: Int, excludeId: Long = -1): Boolean {
        val existing = appointmentDao.getAppointmentsForDateExcluding(date, excludeId)
        val proposed = timeToMinutes(time)
        val proposedEnd = proposed + durationMinutes

        return existing.any { appt ->
            val start = timeToMinutes(appt.time)
            val end = start + appt.durationMinutes
            proposed < end && proposedEnd > start
        }
    }

    suspend fun insertAppointment(appointment: Appointment): Long =
        appointmentDao.insertAppointment(appointment)

    suspend fun updateAppointment(appointment: Appointment) =
        appointmentDao.updateAppointment(appointment)

    suspend fun deleteAppointment(appointment: Appointment) =
        appointmentDao.deleteAppointment(appointment)

    suspend fun updateAppointmentStatus(id: Long, status: AppointmentStatus) =
        appointmentDao.updateAppointmentStatus(id, status)

    private fun timeToMinutes(time: String): Int {
        val parts = time.split(":")
        return parts[0].toInt() * 60 + parts[1].toInt()
    }
}
