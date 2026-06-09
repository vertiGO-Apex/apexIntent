package com.vertigo.apexintent

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.vertigo.apexintent.ui.theme.ApexIntentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ApexIntentTheme {
                Column(modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.LightGray),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally)
                {
                    Button(
                        modifier = Modifier
                            .padding(16.dp)
                            .fillMaxHeight(),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color.LightGray,
                            contentColor = Color.Blue),
                        onClick = {
                            /*
                             * Example of an Implicit Intent with a specific package (quasi-explicit).
                             * This attempts to launch the main entry point of the Android Calendar app.
                             */
//                           val intent = Intent(Intent.ACTION_MAIN)
//                               .apply { `package` = "com.android.calendar" }
//                            try {
//                                startActivity(intent)
//                            }catch (e: ActivityNotFoundException)  // mimi() {}
//                            {
//                                e.printStackTrace()
//                            }

                            /*
                             * Creating an Implicit Intent with ACTION_SEND.
                             * This tells the system we want to share some content.
                             * The system will look for activities that have a matching intent-filter.
                             */
                            val intent = Intent(Intent.ACTION_SEND)
                                .apply { type = "text/plain" }

                        }
                        )
                    {Text(text = "tap me")}
                }

            }
        }
    }
}





