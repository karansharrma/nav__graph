package com.example.nav_graph

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.nav_graph.databinding.FragmentSettingsBinding

class SettingsFragment : Fragment() {
    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)

        binding.defaultamount.setText(SampleData.deafultvalue.value.toString())


        binding.buttonDefault.setOnClickListener {
            val defaultamount = binding.defaultamount.text.toString().toLong()
            SampleData.deafultvalue.value = defaultamount
        }

        binding.buttonabout.setOnClickListener {
            val action = SettingsFragmentDirections.actionGlobalAboutAppFragment()
            findNavController().navigate(action)
        }






        return binding.root
    }


}