package com.example.shalenammapride

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ShaleNammaPrideApp()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShaleNammaPrideApp() {

    val context = LocalContext.current

    Scaffold(

        topBar = {

            TopAppBar(

                title = {
                    Text(
                        text = "Shale Namma Pride"
                    )
                },

                navigationIcon = {

                    IconButton(onClick = { }) {

                        Icon(
                            imageVector = Icons.Default.Menu,
                            contentDescription = "Menu"
                        )
                    }
                }
            )
        }

    ) { paddingValues ->

        LazyColumn(

            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color(0xFFF5F5F5))
                .padding(16.dp)

        ) {

            item {

                Text(
                    text = "Welcome",
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF1565C0)
                )

                Spacer(modifier = Modifier.height(20.dp))

                Button(
                    onClick = {

                        context.startActivity(
                            Intent(context, MealActivity::class.java)
                        )

                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text("Daily Meal Updates")
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = {

                        context.startActivity(
                            Intent(context, FacilityActivity::class.java)
                        )

                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text("Facility Tour")
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = {

                        context.startActivity(
                            Intent(context, StudentStarsActivity::class.java)
                        )

                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text("Student Stars")
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = {

                        context.startActivity(
                            Intent(context, FeedbackActivity::class.java)
                        )

                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text("Feedback")
                }

                Spacer(modifier = Modifier.height(15.dp))

                Button(
                    onClick = {

                        context.startActivity(
                            Intent(context, ProfileActivity::class.java)
                        )

                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {

                    Text("Profile")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PreviewApp() {

    ShaleNammaPrideApp()
}