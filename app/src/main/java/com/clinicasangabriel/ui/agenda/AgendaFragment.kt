package com.clinicasangabriel.ui.agenda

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
import com.clinicasangabriel.databinding.FragmentAgendaBinding
import com.clinicasangabriel.ui.appointments.AppointmentAdapter
import com.clinicasangabriel.ui.appointments.AppointmentViewModel
import com.clinicasangabriel.ui.patients.PatientViewModel
import java.util.*

class AgendaFragment : Fragment() {

    private var _binding: FragmentAgendaBinding? = null
    private val binding get() = _binding!!
    private val agendaViewModel: AgendaViewModel by viewModels()
    private val appointmentViewModel: AppointmentViewModel by activityViewModels()
    private val patientViewModel: PatientViewModel by activityViewModels()
    private lateinit var adapter: AppointmentAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAgendaBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = AppointmentAdapter(
            onItemClick = { appointment ->
                val action = AgendaFragmentDirections
                    .actionAgendaToConsultationDetail(appointment.id)
                findNavController().navigate(action)
            },
            onDeleteClick = { appointment ->
                appointmentViewModel.deleteAppointment(appointment)
            }
        )
        binding.recyclerAgenda.adapter = adapter

        agendaViewModel.selectedDate.observe(viewLifecycleOwner) { date ->
            binding.tvSelectedDate.text = date
        }

        agendaViewModel.appointmentsForDate.observe(viewLifecycleOwner) { appointments ->
            adapter.submitList(appointments)
            binding.tvEmpty.visibility = if (appointments.isEmpty()) View.VISIBLE else View.GONE
        }

        patientViewModel.allPatients.observe(viewLifecycleOwner) { patients ->
            adapter.patientNames = patients.associate { it.id to it.fullName }
        }

        agendaViewModel.holidays.observe(viewLifecycleOwner) { holidays ->
            val todayHoliday = holidays.find { it.date == agendaViewModel.selectedDate.value }
            if (todayHoliday != null) {
                binding.tvHoliday.visibility = View.VISIBLE
                binding.tvHoliday.text = "🎉 ${todayHoliday.localName}"
            } else {
                binding.tvHoliday.visibility = View.GONE
            }
        }

        binding.btnPickDate.setOnClickListener { showDatePicker() }

        binding.btnBackToMenu.setOnClickListener {
            findNavController().navigate(R.id.dashboardFragment)
        }

        val year = Calendar.getInstance().get(Calendar.YEAR)
        agendaViewModel.loadHolidays(year)
    }

    private fun showDatePicker() {
        val cal = Calendar.getInstance()
        DatePickerDialog(requireContext(), { _, year, month, day ->
            agendaViewModel.setDate(String.format("%04d-%02d-%02d", year, month + 1, day))
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
