package com.example.evaluacion3m4

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.evaluacion3m4.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val dummyData = listOf(
            Transaction(1, "Transferencia a Juan", "30 Mar 2026", 15000.0, false),
            Transaction(2, "Depósito de Sueldo", "28 Mar 2026", 850000.0, true),
            Transaction(3, "Pago de Internet", "25 Mar 2026", 25000.0, false),
            Transaction(4, "Compra Supermercado", "24 Mar 2026", 60000.0, false)
        )

        val adapter = TransactionAdapter(dummyData) { transaction ->
            val bundle = Bundle().apply {
                putString("title", transaction.title)
                putString("date", transaction.date)
                putDouble("amount", transaction.amount)
                putBoolean("isIncome", transaction.isIncome)
            }
            findNavController().navigate(R.id.action_homeFragment_to_detailFragment, bundle)
        }

        binding.rvMovements.layoutManager = LinearLayoutManager(requireContext())
        binding.rvMovements.adapter = adapter
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}