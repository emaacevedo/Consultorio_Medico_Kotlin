package com.clinicasangabriel.ui.appointments

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.clinicasangabriel.data.database.AppDatabase
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.model.AppointmentStatus
import com.clinicasangabriel.data.repository.AppointmentRepository
import kotlinx.coroutines.launch

class AppointmentViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppointmentRepository(AppDatabase.getInstance(application).appointmentDao())

    val allAppointments: LiveData<List<Appointment>> = repository.allAppointments

    private val _conflictDetected = MutableLiveData<Boolean>(false)
    val conflictDetected: LiveData<Boolean> = _conflictDetected

    private val _saveResult = MutableLiveData<Boolean>()
    val saveResult: LiveData<Boolean> = _saveResult

    fun getAppointmentsByDate(date: String): LiveData<List<Appointment>> =
        repository.getAppointmentsByDate(date)

    fun getAppointmentsByPatient(patientId: Long): LiveData<List<Appointment>> =
        repository.getAppointmentsByPatient(patientId)

    suspend fun getAppointmentById(id: Long): Appointment? = repository.getAppointmentById(id)

    fun saveAppointment(appointment: Appointment, isNew: Boolean) {
        viewModelScope.launch {
            val excludeId = if (isNew) -1L else appointment.id
            val hasConflict = repository.hasTimeConflict(
                appointment.date, appointment.time, appointment.durationMinutes, excludeId
            )
            if (hasConflict) {
                _conflictDetected.value = true
            } else {
                _conflictDetected.value = false
                if (isNew) repository.insertAppointment(appointment)
                else repository.updateAppointment(appointment)
                _saveResult.value = true
            }
        }
    }

    fun deleteAppointment(appointment: Appointment) {
        viewModelScope.launch { repository.deleteAppointment(appointment) }
    }

    fun updateStatus(id: Long, status: AppointmentStatus) {
        viewModelScope.launch { repository.updateAppointmentStatus(id, status) }
    }

    fun resetConflict() { _conflictDetected.value = false }
    fun resetSaveResult() { _saveResult.value = false }
}
