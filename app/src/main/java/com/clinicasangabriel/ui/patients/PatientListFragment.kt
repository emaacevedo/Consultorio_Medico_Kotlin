package com.clinicasangabriel.ui.patients

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.appcompat.widget.SearchView
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.clinicasangabriel.R
import com.clinicasangabriel.databinding.FragmentPatientListBinding
import com.google.android.material.dialog.MaterialAlertDialogBuilder

class PatientListFragment : Fragment() {

    private var _binding: FragmentPatientListBinding? = null
    private val binding get() = _binding!!
    private val viewModel: PatientViewModel by activityViewModels()
    private lateinit var adapter: PatientAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentPatientListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        adapter = PatientAdapter(
            onItemClick = { patient ->
                val action = PatientListFragmentDirections.actionPatientListToPatientForm(patient.id)
                findNavController().navigate(action)
            },

            onDeleteClick = { patient ->
                MaterialAlertDialogBuilder(requireContext())
                    .setTitle("Eliminar paciente")
                    .setMessage("¿Desea eliminar a ${patient.fullName}? Esta acción no se puede deshacer.")
                    .setPositiveButton("Eliminar") { _, _ -> viewModel.deletePatient(patient) }
                    .setNegativeButton("Cancelar", null)
                    .show()
            }
        )

        binding.recyclerPatients.adapter = adapter

        viewModel.patients.observe(viewLifecycleOwner) { patients ->
            adapter.submitList(patients)
            binding.tvEmpty.visibility = if (patients.isEmpty()) View.VISIBLE else View.GONE
        }

        binding.searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?) = false
            override fun onQueryTextChange(newText: String?): Boolean {
                viewModel.setSearchQuery(newText ?: "")
                return true
            }
        })

        binding.fabAddPatient.setOnClickListener {
            val action = PatientListFragmentDirections.actionPatientListToPatientForm(-1L)
            findNavController().navigate(action)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
