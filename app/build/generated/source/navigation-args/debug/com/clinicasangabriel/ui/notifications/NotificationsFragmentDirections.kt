package com.clinicasangabriel.ui.notifications

import android.os.Bundle
import androidx.navigation.NavDirections
import com.clinicasangabriel.R
import kotlin.Int
import kotlin.Long

public class NotificationsFragmentDirections private constructor() {
  private data class ActionNotificationsToConsultationDetail(
    public val appointmentId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_notifications_to_consultationDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("appointmentId", this.appointmentId)
        return result
      }
  }

  public companion object {
    public fun actionNotificationsToConsultationDetail(appointmentId: Long): NavDirections =
        ActionNotificationsToConsultationDetail(appointmentId)
  }
}
