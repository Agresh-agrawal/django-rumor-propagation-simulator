package com.healthmate.app.ui.theme

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PolicyScreen(onBack: () -> Unit) {
    val scrollState = rememberScrollState()
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        Button(onClick = onBack) {
            Text("Back to Dashboard")
        }
        Spacer(modifier = Modifier.height(16.dp))

        Text("HEALTHMATE — PRIVACY POLICY & TERMS", fontSize = 20.sp, fontWeight = FontWeight.Bold)
        Text("Last Updated: 21 Nov 2025", fontSize = 12.sp)
        Spacer(modifier = Modifier.height(16.dp))
        
        Text(
            """
1. Data We Collect

Health data from the HealthBand: heart rate, SpO₂, temperature, ECG, motion, stress index.
Profile info: name, email, age, height, weight, goals.
Usage data: analytics, crash logs, activity inside the app.
Uploaded content: medical reports, food images for AI analysis.
Authentication details: email and login tokens.

2. How Your Data Is Used

Generate real-time health dashboards and alerts.
Provide AI-based insights, nutrition analysis, and habit tracking.
Improve app performance and detection models.
Optional sharing with a family member or doctor (only if you enable it).
Keep your account secure and functioning.

3. Data Security

We use secure industry practices including:
Encrypted transmission (HTTPS/TLS 1.3).
Encrypted storage (AES-256).
Token-based authentication (JWT).
Controlled access on server and cloud systems.
No system is perfect, but we work to keep your data safe.

4. Third-Party Services

We may use trusted third-party tools for:
AI processing, cloud storage, analytics, and image understanding.
Only the necessary data is shared, and only with services following similar privacy standards.
We do not sell your data.

5. Data Control & Deletion

You can:
Delete your account anytime.
Clear your health history.
Turn off syncing.
Request an export of your data.
Deleted data is removed from active systems; anonymised data may remain for research/statistics.

6. Medical Disclaimer

HealthMate is not a medical device.
It provides informational insights only.
For real symptoms, emergencies, or medical decisions, always contact a qualified doctor or emergency services.

7. Age Requirement

You must be 13+ or have guardian permission depending on local laws.

8. Liability

Data and predictions may not always be accurate.
We are not responsible for decisions made solely from app insights.

9. Policy Updates

We may update this policy.
Major updates will appear in the app settings or through a notification.

10. Contact

For privacy or data concerns:
support@healthmate.app
            """.trimIndent()
        )
    }
}
