package com.example.nav_graph

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.nav_graph.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
    }


    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {

        val navController = findNavController()

        _binding = FragmentHomeBinding.inflate(inflater, container, false)


        /* binding.btnViewBalance.setOnClickListener {
             findNavController().navigate(R.id.action_home_fragment_to_viewBalanceFragment2)
         }

         binding.btnViewTransaction.setOnClickListener {
             findNavController().navigate(R.id.action_home_fragment_to_viewTransactionFragment2)
         }
         binding.btnSendMoney.setOnClickListener {
             findNavController().navigate(R.id.action_home_fragment_to_chooseRecieverFragment3)
         }

                         OR


         */
        binding.btnViewBalance.setOnClickListener {
            val action = HomeFragmentDirections.actionHomeFragmentToViewBalanceFragment2()
            navController.navigate(action)
        }

        binding.btnSendMoney.setOnClickListener{
            val action = HomeFragmentDirections.actionHomeFragmentToChooseRecieverFragment3()
            navController.navigate(action)
        }
        binding.btnViewTransaction.setOnClickListener{
            val action = HomeFragmentDirections.actionHomeFragmentToViewTransactionFragment2()
            navController.navigate(action)
        }
        return binding.root
    }


    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}