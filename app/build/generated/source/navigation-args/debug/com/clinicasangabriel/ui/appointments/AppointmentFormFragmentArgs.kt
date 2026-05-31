package com.clinicasangabriel.ui.appointments

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class AppointmentFormFragmentArgs(
  public val appointmentId: Long = 0L,
) : NavArgs {
  public fun toBundle(): Bundle {
    val result = Bundle()
    result.putLong("appointmentId", this.appointmentId)
    return result
  }

  public fun toSavedStateHandle(): SavedStateHandle {
    val result = SavedStateHandle()
    result.set("appointmentId", this.appointmentId)
    return result
  }

  public companion object {
    @JvmStatic
    public fun fromBundle(bundle: Bundle): AppointmentFormFragmentArgs {
      bundle.setClassLoader(AppointmentFormFragmentArgs::class.java.classLoader)
      val __appointmentId : Long
      if (bundle.containsKey("appointmentId")) {
        __appointmentId = bundle.getLong("appointmentId")
      } else {
        __appointmentId = 0L
      }
      return AppointmentFormFragmentArgs(__appointmentId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle):
        AppointmentFormFragmentArgs {
      val __appointmentId : Long?
      if (savedStateHandle.contains("appointmentId")) {
        __appointmentId = savedStateHandle["appointmentId"]
        if (__appointmentId == null) {
          throw IllegalArgumentException("Argument \"appointmentId\" of type long does not support null values")
        }
      } else {
        __appointmentId = 0L
      }
      return AppointmentFormFragmentArgs(__appointmentId)
    }
  }
}
