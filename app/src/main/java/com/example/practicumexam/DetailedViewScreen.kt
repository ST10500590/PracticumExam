package com.example.practicumexam

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.practicumexam.ui.theme.PracticumExamTheme

class DetailedViewScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PracticumExamTheme()
            {

                Row()
                {
                    Text(text = "Movie")

                }

                Column()
                {
                    Button(onClick = {
                        var back = Intent(this@DetailedViewScreen, MainActivity::class.java)
                        startActivity(back)
                    })
                    {
                        Text("Back") // Text of the button to be "Back"
                    }
                }

            }
        }
    }
}

