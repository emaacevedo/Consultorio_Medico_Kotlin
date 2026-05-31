package com.clinicasangabriel.ui.agenda

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.clinicasangabriel.data.api.PublicHoliday
import com.clinicasangabriel.data.api.RetrofitClient
import com.clinicasangabriel.data.database.AppDatabase
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.repository.AppointmentRepository
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*

class AgendaViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppointmentRepository(AppDatabase.getInstance(application).appointmentDao())

    private val _selectedDate = MutableLiveData(
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    )
    val selectedDate: LiveData<String> = _selectedDate

    val appointmentsForDate: LiveData<List<Appointment>> = _selectedDate.switchMap { date ->
        repository.getAppointmentsByDate(date)
    }

    private val _holidays = MutableLiveData<List<PublicHoliday>>(emptyList())
    val holidays: LiveData<List<PublicHoliday>> = _holidays

    fun setDate(date: String) {
        _selectedDate.value = date
    }

    fun loadHolidays(year: Int) {
        viewModelScope.launch {
            try {
                val response = RetrofitClient.holidayApiService.getPublicHolidays(year, "SV")
                if (response.isSuccessful) {
                    _holidays.value = response.body() ?: emptyList()
                }
            } catch (e: Exception) {
                // Network error — holidays remain empty; app works offline
            }
        }
    }
}
