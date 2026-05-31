package com.clinicasangabriel.data.database.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.clinicasangabriel.data.model.Patient

@Dao
interface PatientDao {

    @Query("SELECT * FROM patients ORDER BY lastName, firstName")
    fun getAllPatients(): LiveData<List<Patient>>

    @Query("SELECT * FROM patients WHERE id = :id")
    suspend fun getPatientById(id: Long): Patient?

    @Query("SELECT * FROM patients WHERE firstName LIKE '%' || :query || '%' OR lastName LIKE '%' || :query || '%' OR dui LIKE '%' || :query || '%' ORDER BY lastName, firstName")
    fun searchPatients(query: String): LiveData<List<Patient>>

    @Query("SELECT COUNT(*) FROM patients")
    fun getPatientCount(): LiveData<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPatient(patient: Patient): Long

    @Update
    suspend fun updatePatient(patient: Patient)

    @Delete
    suspend fun deletePatient(patient: Patient)
}
