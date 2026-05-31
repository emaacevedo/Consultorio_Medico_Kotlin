package com.clinicasangabriel.ui.patients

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
import com.clinicasangabriel.data.model.Patient
import com.clinicasangabriel.databinding.FragmentPatientFormBinding
import kotlinx.coroutines.launch

class PatientFormFragment : Fragment() {

    private var _binding: FragmentPatientFormBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PatientViewModel by activityViewModels()
    private val args: PatientFormFragmentArgs by navArgs()
    private var existingPatient: Patient? = null

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPatientFormBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val patientId = args.patientId
        if (patientId != -1L) {
            lifecycleScope.launch {
                existingPatient = viewModel.getPatientById(patientId)
                existingPatient?.let { populateForm(it) }
            }
        }

        binding.btnSave.setOnClickListener { savePatient() }
        
        binding.btnBackToMenu.setOnClickListener {
            findNavController().navigate(R.id.dashboardFragment)
        }
    }

    private fun populateForm(patient: Patient) {
        binding.etFirstName.setText(patient.firstName)
        binding.etLastName.setText(patient.lastName)
        binding.etDui.setText(patient.dui)
        binding.etBirthDate.setText(patient.birthDate)
        binding.etPhone.setText(patient.phone)
        binding.etEmail.setText(patient.email)
        binding.etAddress.setText(patient.address)
        binding.etBloodType.setText(patient.bloodType)
        binding.etAllergies.setText(patient.allergies)
    }

    private fun savePatient() {
        val firstName = binding.etFirstName.text.toString().trim()
        val lastName = binding.etLastName.text.toString().trim()
        val dui = binding.etDui.text.toString().trim()
        val birthDate = binding.etBirthDate.text.toString().trim()
        val phone = binding.etPhone.text.toString().trim()

        var valid = true
        if (firstName.isEmpty()) { binding.tilFirstName.error = "Requerido"; valid = false } else binding.tilFirstName.error = null
        if (lastName.isEmpty()) { binding.tilLastName.error = "Requerido"; valid = false } else binding.tilLastName.error = null
        if (dui.isEmpty()) { binding.tilDui.error = "Requerido"; valid = false } else binding.tilDui.error = null
        if (birthDate.isEmpty()) { binding.tilBirthDate.error = "Requerido"; valid = false } else binding.tilBirthDate.error = null
        if (phone.isEmpty()) { binding.tilPhone.error = "Requerido"; valid = false } else binding.tilPhone.error = null

        if (!valid) return

        val patient = Patient(
            id = existingPatient?.id ?: 0,
            firstName = firstName,
            lastName = lastName,
            dui = dui,
            birthDate = birthDate,
            phone = phone,
            email = binding.etEmail.text.toString().trim(),
            address = binding.etAddress.text.toString().trim(),
            bloodType = binding.etBloodType.text.toString().trim(),
            allergies = binding.etAllergies.text.toString().trim()
        )

        if (existingPatient == null) {
            viewModel.insertPatient(patient) {
                Toast.makeText(requireContext(), "Paciente registrado", Toast.LENGTH_SHORT).show()
                findNavController().navigateUp()
            }
        } else {
            viewModel.updatePatient(patient)
            Toast.makeText(requireContext(), "Paciente actualizado", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
