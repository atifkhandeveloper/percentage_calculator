package com.akapps.percentage.calulator

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.fragment.app.Fragment

class SettingsFragment : Fragment(R.layout.fragment_settings) {


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)


        val rate = view.findViewById<Button>(R.id.rate)
        val share = view.findViewById<Button>(R.id.share)
        val privacy = view.findViewById<Button>(R.id.privacy)
        val howtouse = view.findViewById<Button>(R.id.howToUse)


        rate.setOnClickListener {
            startActivity(
                Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse("market://details?id=" + requireContext().packageName)
                )
            )
        }

        privacy.setOnClickListener {
            val intent = Intent(requireContext(), PrivacyPolicyActivity::class.java)
            startActivity(intent)
        }

        howtouse.setOnClickListener {
            val intent = Intent(requireContext(), OnboardingActivity::class.java)
            startActivity(intent)
        }


        share.setOnClickListener {
            val i = Intent(Intent.ACTION_SEND)
            i.type = "text/plain"
            i.putExtra(Intent.EXTRA_TEXT,
                "Try this calculator app: https://play.google.com/store/apps/details?id=" + requireContext().packageName)
            startActivity(Intent.createChooser(i, "Share App"))
        }
    }
}