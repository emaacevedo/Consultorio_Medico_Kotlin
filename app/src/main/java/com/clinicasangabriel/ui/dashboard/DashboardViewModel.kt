package com.clinicasangabriel.ui.dashboard

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MediatorLiveData
import com.clinicasangabriel.data.database.AppDatabase
import com.clinicasangabriel.data.repository.AppointmentRepository
import com.clinicasangabriel.data.repository.PatientRepository
import java.text.SimpleDateFormat
import java.util.*

class DashboardViewModel(application: Application) : AndroidViewModel(application) {

    private val db = AppDatabase.getInstance(application)
    private val patientRepo = PatientRepository(db.patientDao())
    private val appointmentRepo = AppointmentRepository(db.appointmentDao())

    val patientCount: LiveData<Int> = patientRepo.patientCount

    private val today: String = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        .format(Date())

    val todayScheduled: LiveData<Int> = appointmentRepo.getScheduledCountForDate(today)
    val todayCompleted: LiveData<Int> = appointmentRepo.getCompletedCountForDate(today)
    val todayCancelled: LiveData<Int> = appointmentRepo.getCancelledCountForDate(today)

    val todayTotal: MediatorLiveData<Int> = MediatorLiveData<Int>().apply {
        var scheduled = 0
        var completed = 0
        var cancelled = 0
        addSource(todayScheduled) { s -> scheduled = s ?: 0; value = scheduled + completed + cancelled }
        addSource(todayCompleted) { c -> completed = c ?: 0; value = scheduled + completed + cancelled }
        addSource(todayCancelled) { ca -> cancelled = ca ?: 0; value = scheduled + completed + cancelled }
    }
}
