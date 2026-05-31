package com.clinicasangabriel.ui.report

import android.app.DatePickerDialog
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.clinicasangabriel.R
import com.clinicasangabriel.databinding.FragmentDailyReportBinding
import com.clinicasangabriel.ui.patients.PatientViewModel
import java.util.*

class DailyReportFragment : Fragment() {

    private var _binding: FragmentDailyReportBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DailyReportViewModel by viewModels()
    private val patientViewModel: PatientViewModel by activityViewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDailyReportBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel.reportDate.observe(viewLifecycleOwner) { date ->
            binding.tvReportDate.text = "Reporte del: $date"
        }

        viewModel.completedCount.observe(viewLifecycleOwner) { count ->
            binding.tvCompleted.text = "Consultas completadas: ${count ?: 0}"
        }

        viewModel.scheduledCount.observe(viewLifecycleOwner) { count ->
            binding.tvScheduled.text = "Citas programadas: ${count ?: 0}"
        }

        viewModel.cancelledCount.observe(viewLifecycleOwner) { count ->
            binding.tvCancelled.text = "Citas canceladas: ${count ?: 0}"
        }

        viewModel.appointmentsForDate.observe(viewLifecycleOwner) { appointments ->
            val total = appointments.size
            binding.tvTotal.text = "Total de citas: $total"

            val patientNames = patientViewModel.allPatients.value?.associate { it.id to it.fullName } ?: emptyMap()
            val sb = StringBuilder()
            appointments.forEachIndexed { index, appt ->
                val name = patientNames[appt.patientId] ?: "Paciente ${appt.patientId}"
                sb.append("${index + 1}. ${appt.time} — $name (${appt.status.name})\n")
            }
            binding.tvDetail.text = if (sb.isEmpty()) "Sin citas registradas." else sb.toString()
        }

        binding.btnPickDate.setOnClickListener {
            val cal = Calendar.getInstance()
            DatePickerDialog(requireContext(), { _, year, month, day ->
                viewModel.setDate(String.format("%04d-%02d-%02d", year, month + 1, day))
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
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
