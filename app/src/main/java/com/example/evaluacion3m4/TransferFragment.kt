package com.example.evaluacion3m4

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.evaluacion3m4.databinding.FragmentTransferBinding
import com.google.android.material.snackbar.Snackbar

class TransferFragment : Fragment() {

    private var _binding: FragmentTransferBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTransferBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnTransfer.setOnClickListener {
            val recipient = binding.etRecipient.text.toString().trim()
            val amountStr = binding.etAmount.text.toString().trim()


            if (recipient.isEmpty()) {
                binding.tilRecipient.error = "Ingresa un destinatario"
                return@setOnClickListener
            } else {
                binding.tilRecipient.error = null
            }

            if (amountStr.isEmpty() || amountStr.toDoubleOrNull() == null || amountStr.toDouble() <= 0) {
                binding.tilAmount.error = "Ingresa un monto válido"
                return@setOnClickListener
            } else {
                binding.tilAmount.error = null
            }


            Snackbar.make(view, "Transferencia de $$amountStr a $recipient realizada", Snackbar.LENGTH_LONG).show()

            binding.etRecipient.text?.clear()
            binding.etAmount.text?.clear()

            binding.etRecipient.clearFocus()
            binding.etAmount.clearFocus()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}