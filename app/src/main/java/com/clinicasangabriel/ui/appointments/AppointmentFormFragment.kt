package com.clinicasangabriel.ui.appointments

import android.app.DatePickerDialog
import android.app.TimePickerDialog
import android.os.Bundle
import android.view.*
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.core.view.MenuHost
import androidx.core.view.MenuProvider
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.clinicasangabriel.R
import com.clinicasangabriel.data.model.Appointment
import com.clinicasangabriel.data.model.Patient
import com.clinicasangabriel.databinding.FragmentAppointmentFormBinding
import com.clinicasangabriel.ui.patients.PatientViewModel
import kotlinx.coroutines.launch
import java.util.*

class AppointmentFormFragment : Fragment() {

    private var _binding: FragmentAppointmentFormBinding? = null
    private val binding get() = _binding!!
    private val appointmentViewModel: AppointmentViewModel by activityViewModels()
    private val patientViewModel: PatientViewModel by activityViewModels()
    private val args: AppointmentFormFragmentArgs by navArgs()

    private var existingAppointment: Appointment? = null
    private var patientList: List<Patient> = emptyList()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAppointmentFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Configurar menú superior
        val menuHost: MenuHost = requireActivity()
        menuHost.addMenuProvider(object : MenuProvider {
            override fun onCreateMenu(menu: Menu, menuInflater: MenuInflater) {
                menuInflater.inflate(R.menu.menu_appointment_form, menu)
            }

            override fun onMenuItemSelected(menuItem: MenuItem): Boolean {
                return when (menuItem.itemId) {
                    R.id.action_save -> {
                        saveAppointment()
                        true
                    }
                    else -> false
                }
            }
        }, viewLifecycleOwner, Lifecycle.State.RESUMED)

        patientViewModel.allPatients.observe(viewLifecycleOwner) { patients ->
            patientList = patients
            val names = patients.map { it.fullName }
            val adapter = ArrayAdapter(requireContext(), android.R.layout.simple_dropdown_item_1line, names)
            binding.actvPatient.setAdapter(adapter)
        }

        val appointmentId = args.appointmentId
        if (appointmentId != -1L) {
            lifecycleScope.launch {
                existingAppointment = appointmentViewModel.getAppointmentById(appointmentId)
                existingAppointment?.let { populateForm(it) }
            }
        }

        binding.etDate.setOnClickListener { showDatePicker() }
        binding.etTime.setOnClickListener { showTimePicker() }
        binding.btnSave.setOnClickListener { saveAppointment() }
        
        binding.btnBackToMenu.setOnClickListener {
            findNavController().navigate(R.id.dashboardFragment)
        }

        appointmentViewModel.conflictDetected.observe(viewLifecycleOwner) { conflict ->
            if (conflict == true) {
                Toast.makeText(requireContext(), "Conflicto de horario: ya existe una cita en ese período", Toast.LENGTH_LONG).show()
                appointmentViewModel.resetConflict()
            }
        }

        appointmentViewModel.saveResult.observe(viewLifecycleOwner) { success ->
            if (success == true) {
                val msg = if (existingAppointment == null) "Cita programada exitosamente" else "Cita actualizada"
                Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
                appointmentViewModel.resetSaveResult()
                findNavController().navigateUp()
            }
        }
    }

    private fun populateForm(appointment: Appointment) {
        binding.etDate.setText(appointment.date)
        binding.etTime.setText(appointment.time)
        binding.etReason.setText(appointment.reason)
        binding.etObservations.setText(appointment.observations)
        val patient = patientList.find { it.id == appointment.patientId }
        patient?.let { binding.actvPatient.setText(it.fullName, false) }
    }

    private fun showDatePicker() {
        val cal = Calendar.getInstance()
        DatePickerDialog(requireContext(), { _, year, month, day ->
            binding.etDate.setText(String.format("%04d-%02d-%02d", year, month + 1, day))
        }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show()
    }

    private fun showTimePicker() {
        val cal = Calendar.getInstance()
        TimePickerDialog(requireContext(), { _, hour, minute ->
            binding.etTime.setText(String.format("%02d:%02d", hour, minute))
        }, cal.get(Calendar.HOUR_OF_DAY), cal.get(Calendar.MINUTE), true).show()
    }

    private fun saveAppointment() {
        val patientName = binding.actvPatient.text.toString().trim()
        val date = binding.etDate.text.toString().trim()
        val time = binding.etTime.text.toString().trim()
        val reason = binding.etReason.text.toString().trim()

        var valid = true
        if (patientName.isEmpty()) { binding.tilPatient.error = "Seleccione un paciente"; valid = false } else binding.tilPatient.error = null
        if (date.isEmpty()) { binding.tilDate.error = "Seleccione la fecha"; valid = false } else binding.tilDate.error = null
        if (time.isEmpty()) { binding.tilTime.error = "Seleccione la hora"; valid = false } else binding.tilTime.error = null
        if (reason.isEmpty()) { binding.tilReason.error = "Ingrese el motivo"; valid = false } else binding.tilReason.error = null

        if (!valid) return

        val selectedPatient = patientList.find { it.fullName == patientName }
        if (selectedPatient == null) {
            binding.tilPatient.error = "Paciente no encontrado"
            return
        }

        val appointment = Appointment(
            id = existingAppointment?.id ?: 0,
            patientId = selectedPatient.id,
            date = date,
            time = time,
            reason = reason,
            observations = binding.etObservations.text.toString().trim()
        )

        appointmentViewModel.saveAppointment(appointment, existingAppointment == null)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
