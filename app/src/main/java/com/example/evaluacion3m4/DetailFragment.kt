package com.example.evaluacion3m4

import android.graphics.Color
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.evaluacion3m4.databinding.FragmentDetailBinding

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val title = arguments?.getString("title") ?: "Sin Título"
        val date = arguments?.getString("date") ?: "--"
        val amount = arguments?.getDouble("amount") ?: 0.0
        val isIncome = arguments?.getBoolean("isIncome") ?: false


        binding.tvDetailTitle.text = title
        binding.tvDetailDate.text = date

        val prefix = if (isIncome) "+" else "-"
        binding.tvDetailAmount.text = "$prefix$$amount"
        binding.tvDetailAmount.setTextColor(Color.parseColor(if (isIncome) "#388E3C" else "#D32F2F"))


        binding.btnBack.setOnClickListener {
            findNavController().popBackStack()
        }

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}