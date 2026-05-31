package com.clinicasangabriel.ui.patients

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.clinicasangabriel.data.model.Patient
import com.clinicasangabriel.databinding.ItemPatientBinding

class PatientAdapter(
    private val onItemClick: (Patient) -> Unit,
    private val onDeleteClick: (Patient) -> Unit
) : ListAdapter<Patient, PatientAdapter.PatientViewHolder>(DIFF_CALLBACK) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PatientViewHolder {
        val binding = ItemPatientBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PatientViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PatientViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    inner class PatientViewHolder(private val binding: ItemPatientBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(patient: Patient) {
            binding.tvPatientName.text = patient.fullName
            binding.tvPatientDui.text = "DUI: ${patient.dui}"
            binding.tvPatientPhone.text = patient.phone
            binding.root.setOnClickListener { onItemClick(patient) }
            binding.btnDelete.setOnClickListener { onDeleteClick(patient) }
        }
    }

    companion object {
        private val DIFF_CALLBACK = object : DiffUtil.ItemCallback<Patient>() {
            override fun areItemsTheSame(oldItem: Patient, newItem: Patient) = oldItem.id == newItem.id
            override fun areContentsTheSame(oldItem: Patient, newItem: Patient) = oldItem == newItem
        }
    }
}
