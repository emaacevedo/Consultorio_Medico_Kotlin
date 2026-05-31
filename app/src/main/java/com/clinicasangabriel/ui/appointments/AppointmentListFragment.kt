package com.clinicasangabriel.ui.appointments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.clinicasangabriel.databinding.FragmentAppointmentListBinding
import com.clinicasangabriel.ui.patients.PatientViewModel
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class AppointmentListFragment : Fragment() {

    private var _binding: FragmentAppointmentListBinding? = null
    private val binding get() = _binding!!
    private val appointmentViewModel: AppointmentViewModel by activityViewModels()
    private val patientViewModel: PatientViewModel by activityViewModels()
    private lateinit var adapter: AppointmentAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAppointmentListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AppointmentAdapter(
            onItemClick = { appointment ->
                val action = AppointmentListFragmentDirections
                    .actionAppointmentListToConsultationDetail(appointment.id)
                findNavController().navigate(action)
            },
            onDeleteClick = { appointment ->
                MaterialAlertDialogBuilder(requireContext())
                    .setTitle("Cancelar cita")
                    .setMessage("¿Desea cancelar esta cita?")
                    .setPositiveButton("Cancelar cita") { _, _ ->
                        appointmentViewModel.deleteAppointment(appointment)
                    }
                    .setNegativeButton("No", null)
                    .show()
            }
        )

        binding.recyclerAppointments.adapter = adapter

        patientViewModel.allPatients.observe(viewLifecycleOwner) { patients ->
            adapter.patientNames = patients.associate { it.id to it.fullName }
        }

        appointmentViewModel.allAppointments.observe(viewLifecycleOwner) { appointments ->
            adapter.submitList(appointments)
            binding.tvEmpty.visibility = if (appointments.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.fabAddAppointment.setOnClickListener {
            val action = AppointmentListFragmentDirections.actionAppointmentListToAppointmentForm(-1L)
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
