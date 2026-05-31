package com.clinicasangabriel.ui.appointments

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.clinicasangabriel.R
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.model.AppointmentStatus
import com.clinicasangabriel.databinding.ItemAppointmentBinding

class AppointmentAdapter(
    private val onItemClick: (Appointment) -> Unit,
    private val onDeleteClick: (Appointment) -> Unit
) : ListAdapter<Appointment, AppointmentAdapter.AppointmentViewHolder>(DIFF_CALLBACK) {

    var patientNames: Map<Long, String> = emptyMap()
        set(value) {
            field = value
            notifyDataSetChanged()
        }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): AppointmentViewHolder {
        val binding = ItemAppointmentBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return AppointmentViewHolder(binding)
    }

    override fun onBindViewHolder(holder: AppointmentViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class AppointmentViewHolder(private val binding: ItemAppointmentBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(appointment: Appointment) {
            binding.tvPatientName.text = patientNames[appointment.patientId] ?: "Paciente"
            binding.tvDateTime.text = "${appointment.date} — ${appointment.time}"
            binding.tvReason.text = appointment.reason

            val (colorRes, label) = when (appointment.status) {
                AppointmentStatus.SCHEDULED -> Pair(R.color.status_scheduled, "Programada")
                AppointmentStatus.COMPLETED -> Pair(R.color.status_completed, "Completada")
                AppointmentStatus.CANCELLED -> Pair(R.color.status_cancelled, "Cancelada")
            }
            binding.tvStatus.text = label
            binding.tvStatus.setTextColor(ContextCompat.getColor(binding.root.context, colorRes))

            binding.root.setOnClickListener { onItemClick(appointment) }
            binding.btnDelete.setOnClickListener { onDeleteClick(appointment) }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Appointment>() {
            override fun areItemsTheSame(oldItem: Appointment, newItem: Appointment) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Appointment, newItem: Appointment) = oldItem == newItem
        }
    }
}
