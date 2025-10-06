package com.example.nav_graph

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.nav_graph.databinding.FragmentSendCashBinding

class SendCashFragment : Fragment() {
    private var _binding: FragmentSendCashBinding? = null
    private val binding get() = _binding!!

    private val args: SendCashFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        _binding = FragmentSendCashBinding.inflate(inflater, container, false)

        val receiverName = args.recievername
        binding.recievername.text = "Send Cash To $receiverName"


        binding.enteramount.setText(SampleData.deafultvalue.value.toString())
        SampleData.deafultvalue.observe(viewLifecycleOwner) {
            binding.enteramount.setText(it.toString())
        }


        binding.send.setOnClickListener {
            val amountText = binding.enteramount.text.toString()

            // Check if the input is empty or invalid
            if (amountText.isEmpty()) {
                Toast.makeText(context, "Enter some amount", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val amount: Long = try {
                amountText.toLong()
            } catch (e: NumberFormatException) {
                Toast.makeText(context, "Enter a valid number", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val action = SendCashFragmentDirections.actionSendCashFragmentToBottomSheetDialogue(
                receiverName,
                amount
            )
            findNavController().navigate(action)
        }

        binding.cancel.setOnClickListener {
            findNavController().popBackStack(R.id.HomeFragment, true)
        }


        binding.Done.setOnClickListener {
            val action = SendCashFragmentDirections.actionSendCashFragmentToHomeFragment()
            findNavController().navigate(action)
        }

        return binding.root
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
