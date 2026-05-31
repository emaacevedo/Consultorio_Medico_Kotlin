package com.clinicasangabriel.ui.dashboard

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.clinicasangabriel.R
import com.clinicasangabriel.databinding.FragmentDashboardBinding
import java.text.SimpleDateFormat
import java.util.*

class DashboardFragment : Fragment() {

    private var _binding: FragmentDashboardBinding? = null
    private val binding get() = _binding!!
    private val viewModel: DashboardViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentDashboardBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dateFormat = SimpleDateFormat("EEEE, d 'de' MMMM 'de' yyyy", Locale("es"))
        binding.tvDate.text = dateFormat.format(Date()).replaceFirstChar { it.uppercase() }

        viewModel.patientCount.observe(viewLifecycleOwner) { count ->
            binding.tvPatientCount.text = count?.toString() ?: "0"
        }

        viewModel.todayScheduled.observe(viewLifecycleOwner) { count ->
            binding.tvScheduledCount.text = count?.toString() ?: "0"
        }

        viewModel.todayCompleted.observe(viewLifecycleOwner) { count ->
            binding.tvCompletedCount.text = count?.toString() ?: "0"
        }

        viewModel.todayCancelled.observe(viewLifecycleOwner) { count ->
            binding.tvCancelledCount.text = count?.toString() ?: "0"
        }

        viewModel.todayTotal.observe(viewLifecycleOwner) { total ->
            binding.tvTotalCount.text = total?.toString() ?: "0"
        }

        binding.cardPatients.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_patientList)
        }

        binding.cardAppointments.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_appointmentList)
        }

        binding.cardAgenda.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_agenda)
        }

        binding.cardReport.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_report)
        }

        binding.fabNewAppointment.setOnClickListener {
            findNavController().navigate(R.id.action_dashboard_to_appointmentForm)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
