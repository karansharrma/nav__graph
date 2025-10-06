package com.example.nav_graph

import android.Manifest
import android.app.PendingIntent
import android.content.pm.PackageManager
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.navigation.NavController
import androidx.navigation.NavDeepLinkBuilder
import androidx.navigation.NavOptions
import androidx.navigation.createGraph
import androidx.navigation.fragment.findNavController
import com.example.nav_graph.databinding.FragmentChooseRecieverBinding

class ChooseRecieverFragment : Fragment() {
    private var _binding: FragmentChooseRecieverBinding? = null
    private val binding get() = _binding!!

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View? {


        _binding = FragmentChooseRecieverBinding.inflate(inflater, container, false)
        // Inflate the layout for this fragment

        binding.buttonnext.setOnClickListener {
            /*  to write animation manually

            val navoption = NavOptions.Builder().setEnterAnim(R.anim.slide_in_right)
                  .setExitAnim(R.anim.slide_out_left).setPopEnterAnim(R.anim.slide_in_left)
                  .setPopExitAnim(R.anim.slide_out_right).build()
  */

            val recievername = binding.recievername.text.toString()

            /*We can also write if else statement on set designation based on our needs to move user to other activity based on our notifications */
            val pendingIntent =
                findNavController().createDeepLink().setGraph(R.navigation.main_navigation_graph)
                    .setDestination(R.id.sendCashFragment)
                    .setArguments(Bundle().apply {
                        putString("Recievername", recievername)
                    })
                    .createPendingIntent()
            showNotification(pendingIntent, recievername)
            /*  val args = Bundle()
              args.putString("name", recievername)*/

            //to navigate between fragment on click
            val action =
                ChooseRecieverFragmentDirections.actionChooseRecieverFragmentToSendCashFragment(
                    recievername
                )
            findNavController().navigate(action)
        }

        binding.buttoncancel.setOnClickListener {
            findNavController().popBackStack()
        }


        return binding.root
    }

    private fun showNotification(pendingIntent: PendingIntent, recievername: String) {
        val notification = NotificationCompat.Builder(requireContext(), CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_notification)
            .setContentTitle("Complete Transaction")
            .setContentText("Send Cash to $recievername")
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        if (ActivityCompat.checkSelfPermission(
                requireContext(),
                Manifest.permission.POST_NOTIFICATIONS
            ) != PackageManager.PERMISSION_GRANTED
        ) {
              return
        }
        NotificationManagerCompat.from(requireContext()).notify(1002, notification)
    }

}