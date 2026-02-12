package com.akapps.percentage.calulator

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import android.widget.TextView

class PrivacyPolicyActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_privacy_policy)



        // Load privacy text (can be from raw file or string resource)
        val privacyTextView = findViewById<TextView>(R.id.privacyText)
        privacyTextView.text = """
            Privacy Policy

            Your privacy is important to us. This app does not collect any personal data.

            1. Data Collection
            We do not collect or share your personal information. All calculations and data remain on your device.

            2. Usage of Information
            Any data you input is only used locally to provide the app's features.

            3. Third-Party Services
            This app may include ads via AdMob or other providers. These services may collect anonymous data as per their policies.
        """.trimIndent()
    }

    // Handle back button in toolbar
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
