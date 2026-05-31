package com.clinicasangabriel.ui.patients

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class PatientFormFragmentArgs(
  public val patientId: Long = 0L,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("patientId", this.patientId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("patientId", this.patientId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): PatientFormFragmentArgs {
      bundle.setClassLoader(PatientFormFragmentArgs::class.java.classLoader)
      val __patientId : Long
      if (bundle.containsKey("patientId")) {
        __patientId = bundle.getLong("patientId")
      } else {
        __patientId = 0L
      }
      return PatientFormFragmentArgs(__patientId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle): PatientFormFragmentArgs {
      val __patientId : Long?
      if (savedStateHandle.contains("patientId")) {
        __patientId = savedStateHandle["patientId"]
        if (__patientId == null) {
          throw IllegalArgumentException("Argument \"patientId\" of type long does not support null values")
        }
      } else {
        __patientId = 0L
      }
      return PatientFormFragmentArgs(__patientId)
    }
  }
}
