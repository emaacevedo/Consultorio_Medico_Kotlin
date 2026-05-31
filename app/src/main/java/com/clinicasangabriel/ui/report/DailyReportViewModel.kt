package com.clinicasangabriel.ui.report

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.switchMap
import com.clinicasangabriel.data.database.AppDatabase
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.repository.AppointmentRepository
import java.text.SimpleDateFormat
import java.util.*

class DailyReportViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = AppointmentRepository(AppDatabase.getInstance(application).appointmentDao())

    private val _reportDate = MutableLiveData(
        SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date())
    )
    val reportDate: LiveData<String> = _reportDate

    val appointmentsForDate: LiveData<List<Appointment>> = _reportDate.switchMap { date ->
        repository.getAppointmentsByDate(date)
    }

    val completedCount: LiveData<Int> = _reportDate.switchMap { date ->
        repository.getCompletedCountForDate(date)
    }

    val scheduledCount: LiveData<Int> = _reportDate.switchMap { date ->
        repository.getScheduledCountForDate(date)
    }

    val cancelledCount: LiveData<Int> = _reportDate.switchMap { date ->
        repository.getCancelledCountForDate(date)
    }

    fun setDate(date: String) {
        _reportDate.value = date
    }
}
