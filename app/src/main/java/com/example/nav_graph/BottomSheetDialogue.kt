package com.example.nav_graph

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.navArgs
import com.example.nav_graph.databinding.FragmentBottomSheetDialogueBinding
import com.google.android.material.bottomsheet.BottomSheetDialogFragment

class BottomSheetDialogue : BottomSheetDialogFragment() {
    private var _binding: FragmentBottomSheetDialogueBinding? = null
    private val binding get() = _binding!!
    private val args: BottomSheetDialogueArgs by navArgs()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentBottomSheetDialogueBinding.inflate(inflater, container, false)

        val amount = args.amount
        val recievername = args.recievername



        binding.text.text = "Do You Want To Send Rs. $amount to $recievername"


        binding.buttonyes.setOnClickListener {
            Toast.makeText(context, "Amount(Rs.$amount) has been sent to $recievername",Toast.LENGTH_SHORT).show()
            dismiss()
        }
        binding.nobutton.setOnClickListener{
            dismiss()
        }





        return binding.root
    }

    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }

}