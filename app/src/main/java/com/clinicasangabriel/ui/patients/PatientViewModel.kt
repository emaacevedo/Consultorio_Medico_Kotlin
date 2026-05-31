package com.clinicasangabriel.ui.patients

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.clinicasangabriel.data.database.AppDatabase
import com.clinicasangabriel.data.model.Patient
import com.clinicasangabriel.data.repository.PatientRepository
import kotlinx.coroutines.launch

class PatientViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = PatientRepository(AppDatabase.getInstance(application).patientDao())

    val allPatients: LiveData<List<Patient>> = repository.allPatients

    private val searchQuery = MutableLiveData<String>("")

    val patients: LiveData<List<Patient>> = searchQuery.switchMap { query ->
        if (query.isBlank()) repository.allPatients
        else repository.searchPatients(query)
    }

    fun setSearchQuery(query: String) {
        searchQuery.value = query
    }

    suspend fun getPatientById(id: Long): Patient? = repository.getPatientById(id)

    fun insertPatient(patient: Patient, onResult: (Long) -> Unit) {
        viewModelScope.launch {
            val id = repository.insertPatient(patient)
            onResult(id)
        }
    }

    fun updatePatient(patient: Patient) {
        viewModelScope.launch { repository.updatePatient(patient) }
    }

    fun deletePatient(patient: Patient) {
        viewModelScope.launch { repository.deletePatient(patient) }
    }
}
