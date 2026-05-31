package com.clinicasangabriel.ui.agenda

import android.os.Bundle
import androidx.navigation.NavDirections
import com.clinicasangabriel.R
import kotlin.Int
import kotlin.Long

public class AgendaFragmentDirections private constructor() {
  private data class ActionAgendaToConsultationDetail(
    public val appointmentId: Long,
  ) : NavDirections {
    public override val actionId: Int = R.id.action_agenda_to_consultationDetail

    public override val arguments: Bundle
      get() {
        val result = Bundle()
        result.putLong("appointmentId", this.appointmentId)
        return result
      }
  }

  public companion object {
    public fun actionAgendaToConsultationDetail(appointmentId: Long): NavDirections =
        ActionAgendaToConsultationDetail(appointmentId)
  }
}
