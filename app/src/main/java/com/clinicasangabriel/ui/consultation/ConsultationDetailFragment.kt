package com.clinicasangabriel.ui.consultation

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.clinicasangabriel.R
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.model.AppointmentStatus
import com.clinicasangabriel.databinding.FragmentConsultationDetailBinding
import com.clinicasangabriel.ui.appointments.AppointmentViewModel
import com.clinicasangabriel.ui.patients.PatientViewModel
import kotlinx.coroutines.launch

class ConsultationDetailFragment : Fragment() {

    private var _binding: FragmentConsultationDetailBinding? = null
    private val binding get() = _binding!!
    private val appointmentViewModel: AppointmentViewModel by activityViewModels()
    private val patientViewModel: PatientViewModel by activityViewModels()
    private val args: ConsultationDetailFragmentArgs by navArgs()
    private var appointment: Appointment? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentConsultationDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        lifecycleScope.launch {
            appointment = appointmentViewModel.getAppointmentById(args.appointmentId)
            appointment?.let { appt ->
                binding.tvDate.text = "Fecha: ${appt.date}"
                binding.tvTime.text = "Hora: ${appt.time}"
                binding.tvReason.text = "Motivo: ${appt.reason}"
                binding.etObservations.setText(appt.observations)
                binding.tvStatus.text = when (appt.status) {
                    AppointmentStatus.SCHEDULED -> "Estado: Programada"
                    AppointmentStatus.COMPLETED -> "Estado: Completada"
                    AppointmentStatus.CANCELLED -> "Estado: Cancelada"
                }

                val patient = patientViewModel.getPatientById(appt.patientId)
                binding.tvPatientName.text = "Paciente: ${patient?.fullName ?: "Desconocido"}"
                binding.tvPatientDui.text = "DUI: ${patient?.dui ?: "-"}"
                binding.tvPatientPhone.text = "Teléfono: ${patient?.phone ?: "-"}"
                binding.tvBloodType.text = "Tipo de sangre: ${patient?.bloodType?.ifEmpty { "N/D" } ?: "N/D"}"
                binding.tvAllergies.text = "Alergias: ${patient?.allergies?.ifEmpty { "Ninguna" } ?: "Ninguna"}"
            }
        }

        binding.btnMarkCompleted.setOnClickListener {
            appointment?.let { appt ->
                val observations = binding.etObservations.text.toString().trim()
                val updated = appt.copy(
                    status = AppointmentStatus.COMPLETED,
                    observations = observations
                )
                appointmentViewModel.saveAppointment(updated, false)
                Toast.makeText(requireContext(), "Consulta marcada como completada", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
        }

        binding.btnCancelAppointment.setOnClickListener {
            appointment?.let { appt ->
                appointmentViewModel.updateStatus(appt.id, AppointmentStatus.CANCELLED)
                Toast.makeText(requireContext(), "Cita cancelada", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
        }

        binding.btnSaveObservations.setOnClickListener {
            appointment?.let { appt ->
                val updated = appt.copy(observations = binding.etObservations.text.toString().trim())
                appointmentViewModel.saveAppointment(updated, false)
                Toast.makeText(requireContext(), "Observaciones guardadas", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnBackToMenu.setOnClickListener {
            findNavController().navigate(R.id.dashboardFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
