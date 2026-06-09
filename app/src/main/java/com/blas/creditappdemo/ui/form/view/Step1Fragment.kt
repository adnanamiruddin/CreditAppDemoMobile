package com.blas.creditappdemo.ui.form.view

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.navigation.fragment.findNavController
import com.blas.creditappdemo.R
import com.blas.creditappdemo.databinding.FragmentStep1Binding
import com.blas.creditappdemo.ui.form.viewmodel.SharedFormViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class Step1Fragment : Fragment() {

    private var _binding: FragmentStep1Binding? = null
    private val binding get() = _binding!!
    private val viewModel: SharedFormViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStep1Binding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupLoanPurposeSpinner()

        binding.buttonNext.setOnClickListener {
            val fullName = binding.editTextFullName.text.toString()
            val phoneNumber = binding.editTextPhoneNumber.text.toString()
            val monthlyIncome = binding.editTextMonthlyIncome.text.toString().toLongOrNull() ?: 0L
            val loanPurpose = binding.spinnerLoanPurpose.selectedItem?.toString() ?: ""

            viewModel.updateStep1(fullName, phoneNumber, monthlyIncome, loanPurpose)

            findNavController().navigate(
                R.id.action_step1_to_step2
            )
        }

        binding.buttonCancel.setOnClickListener {
            requireActivity().finish()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun setupLoanPurposeSpinner() {
        val loanPurposes = listOf(
            "Modal Kerja",
            "Pembelian Kendaraan",
            "Pembelian Rumah",
            "Pendidikan",
            "Renovasi Rumah",
            "Kesehatan",
            "Lainnya"
        )

        val adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_item,
            loanPurposes
        )
        adapter.setDropDownViewResource(
            android.R.layout.simple_spinner_dropdown_item
        )
        binding.spinnerLoanPurpose.adapter = adapter
    }
}