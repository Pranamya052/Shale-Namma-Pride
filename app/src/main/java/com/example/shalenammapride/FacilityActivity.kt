package com.example.shalenammapride

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class FacilityActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            FacilityScreen()
        }
    }
}

@Composable
fun FacilityScreen() {

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFFF5F5F5)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "Facility Tour",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1565C0)
            )

            Spacer(modifier = Modifier.height(30.dp))

            Text(text = "📚 Library", fontSize = 22.sp)

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "🖥 Smart Classrooms", fontSize = 22.sp)

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "⚽ Playground", fontSize = 22.sp)

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "🧪 Science Labs", fontSize = 22.sp)

            Spacer(modifier = Modifier.height(10.dp))

            Text(text = "🚰 Clean Drinking Water", fontSize = 22.sp)
        }
    }
}