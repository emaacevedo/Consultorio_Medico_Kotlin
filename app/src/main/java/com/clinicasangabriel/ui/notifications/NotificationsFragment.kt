package com.clinicasangabriel.ui.notifications

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.clinicasangabriel.databinding.FragmentNotificationsBinding
import com.clinicasangabriel.ui.appointments.AppointmentAdapter
import com.clinicasangabriel.ui.appointments.AppointmentViewModel
import com.clinicasangabriel.ui.patients.PatientViewModel
import java.text.SimpleDateFormat
import java.util.*

class NotificationsFragment : Fragment() {

    private var _binding: FragmentNotificationsBinding? = null
    private val binding get() = _binding!!
    private val appointmentViewModel: AppointmentViewModel by activityViewModels()
    private val patientViewModel: PatientViewModel by activityViewModels()
    private lateinit var adapter: AppointmentAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentNotificationsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AppointmentAdapter(
            onItemClick = { appointment ->
                val action = NotificationsFragmentDirections
                    .actionNotificationsToConsultationDetail(appointment.id)
                findNavController().navigate(action)
            },
            onDeleteClick = { appointment ->
                appointmentViewModel.deleteAppointment(appointment)
            }
        )
        binding.recyclerNotifications.adapter = adapter

        patientViewModel.allPatients.observe(viewLifecycleOwner) { patients ->
            adapter.patientNames = patients.associate { it.id to it.fullName }
        }

        // Show only today's and tomorrow's scheduled appointments as "pending notifications"
        appointmentViewModel.allAppointments.observe(viewLifecycleOwner) { all ->
            val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
            val today = sdf.format(Date())
            val tomorrow = sdf.format(Date(System.currentTimeMillis() + 86_400_000L))

            val pending = all.filter { appt ->
                appt.status.name == "SCHEDULED" && (appt.date == today || appt.date == tomorrow)
            }.sortedWith(compareBy({ it.date }, { it.time }))

            adapter.submitList(pending)
            binding.tvEmpty.visibility = if (pending.isEmpty()) View.VISIBLE else View.GONE
            binding.tvSubtitle.text = "Citas próximas (hoy y mañana): ${pending.size}"
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
