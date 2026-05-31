package com.clinicasangabriel.ui.patients

import android.os.Bundle
import androidx.navigation.NavDirections
import com.clinicasangabriel.R
import kotlin.Int
import kotlin.Long

public class PatientListFragmentDirections private constructor() {
  private data class ActionPatientListToPatientForm(
    public val patientId: Long = 0L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_patientList_to_patientForm

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("patientId", this.patientId)
        return result
      }
  }

  public companion object {
    public fun actionPatientListToPatientForm(patientId: Long = 0L): NavDirections =
        ActionPatientListToPatientForm(patientId)
  }
}
