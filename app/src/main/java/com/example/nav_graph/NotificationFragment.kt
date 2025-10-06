package com.example.nav_graph

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import com.example.nav_graph.databinding.FragmentNotificationBinding

class NotificationFragment : Fragment() {
    private var _binding: FragmentNotificationBinding? = null
    private val binding get() = _binding!!
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding = FragmentNotificationBinding.inflate(inflater, container, false)
        binding.notificationlist.adapter =
            ArrayAdapter(requireContext(), android.R.layout.simple_list_item_1, getNotification())







        return binding.root
    }

    private fun getNotification(): List<String> {
        val notification = mutableListOf<String>()
        for (i in 1..20) {
            notification.add("Notification $i")
        }
        return notification
    }


    override fun onDestroy() {
        super.onDestroy()
        _binding = null
    }


}