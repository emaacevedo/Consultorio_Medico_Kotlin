package com.clinicasangabriel.ui.appointments

import android.os.Bundle
import androidx.navigation.NavDirections
import com.clinicasangabriel.R
import kotlin.Int
import kotlin.Long

public class AppointmentListFragmentDirections private constructor() {
  private data class ActionAppointmentListToAppointmentForm(
    public val appointmentId: Long = 0L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_appointmentList_to_appointmentForm

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("appointmentId", this.appointmentId)
        return result
      }
  }

  private data class ActionAppointmentListToConsultationDetail(
    public val appointmentId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_appointmentList_to_consultationDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("appointmentId", this.appointmentId)
        return result
      }
  }

  public companion object {
    public fun actionAppointmentListToAppointmentForm(appointmentId: Long = 0L): NavDirections =
        ActionAppointmentListToAppointmentForm(appointmentId)

    public fun actionAppointmentListToConsultationDetail(appointmentId: Long): NavDirections =
        ActionAppointmentListToConsultationDetail(appointmentId)
  }
}
