package com.clinicasangabriel.ui.consultation

import android.os.Bundle
import androidx.lifecycle.SavedStateHandle
import androidx.navigation.NavArgs
import java.lang.IllegalArgumentException
import kotlin.Long
import kotlin.jvm.JvmStatic

public data class ConsultationDetailFragmentArgs(
  public val appointmentId: Long,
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
    public fun fromBundle(bundle: Bundle): ConsultationDetailFragmentArgs {
      bundle.setClassLoader(ConsultationDetailFragmentArgs::class.java.classLoader)
      val __appointmentId : Long
      if (bundle.containsKey("appointmentId")) {
        __appointmentId = bundle.getLong("appointmentId")
      } else {
        throw IllegalArgumentException("Required argument \"appointmentId\" is missing and does not have an android:defaultValue")
      }
      return ConsultationDetailFragmentArgs(__appointmentId)
    }

    @JvmStatic
    public fun fromSavedStateHandle(savedStateHandle: SavedStateHandle):
        ConsultationDetailFragmentArgs {
      val __appointmentId : Long?
      if (savedStateHandle.contains("appointmentId")) {
        __appointmentId = savedStateHandle["appointmentId"]
        if (__appointmentId == null) {
          throw IllegalArgumentException("Argument \"appointmentId\" of type long does not support null values")
        }
      } else {
        throw IllegalArgumentException("Required argument \"appointmentId\" is missing and does not have an android:defaultValue")
      }
      return ConsultationDetailFragmentArgs(__appointmentId)
    }
  }
}
