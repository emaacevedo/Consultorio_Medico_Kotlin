package com.clinicasangabriel.ui.dashboard

import android.os.Bundle
import androidx.navigation.ActionOnlyNavDirections
import androidx.navigation.NavDirections
import com.clinicasangabriel.R
import kotlin.Int
import kotlin.Long

public class DashboardFragmentDirections private constructor() {
  private data class ActionDashboardToAppointmentForm(
    public val appointmentId: Long = 0L,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_dashboard_to_appointmentForm

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("appointmentId", this.appointmentId)
        return result
      }
  }

  public companion object {
    public fun actionDashboardToPatientList(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_patientList)

    public fun actionDashboardToAppointmentList(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_appointmentList)

    public fun actionDashboardToAgenda(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_agenda)

    public fun actionDashboardToReport(): NavDirections =
        ActionOnlyNavDirections(R.id.action_dashboard_to_report)

    public fun actionDashboardToAppointmentForm(appointmentId: Long = 0L): NavDirections =
        ActionDashboardToAppointmentForm(appointmentId)
  }
}
