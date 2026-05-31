package com.clinicasangabriel.data.repository

import androidx.lifecycle.LiveData
import com.clinicasangabriel.data.database.dao.PatientDao
import com.clinicasangabriel.data.model.Patient

class PatientRepository(private val patientDao: PatientDao) {

    val allPatients: LiveData<List<Patient>> = patientDao.getAllPatients()
    val patientCount: LiveData<Int> = patientDao.getPatientCount()

    fun searchPatients(query: String): LiveData<List<Patient>> =
        patientDao.searchPatients(query)

    suspend fun getPatientById(id: Long): Patient? = patientDao.getPatientById(id)

    suspend fun insertPatient(patient: Patient): Long = patientDao.insertPatient(patient)

    suspend fun updatePatient(patient: Patient) = patientDao.updatePatient(patient)

    suspend fun deletePatient(patient: Patient) = patientDao.deletePatient(patient)
}
