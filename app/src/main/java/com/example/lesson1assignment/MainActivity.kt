  package com.example.lesson1assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ButtonElevation
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.lesson1assignment.ui.theme.Lesson1AssignmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lesson1AssignmentTheme {
                    Greeting(
                        name = "Master coding App",
                        modifier = Modifier
                      )
                }
            }
        }
    }


@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Column(

        modifier=Modifier.padding(16.dp)
            .border( width = 2.dp,
                color = androidx.compose.ui.graphics.Color.Blue)

    ) {

        TextButton(onClick = {}) {
            Text("Text btn")
        }
        ElevatedButton(onClick = {},
            elevation = ButtonDefaults.buttonElevation(
                5.dp
            )
        ) {
            Text("Elevated btn")
        }
        Button(onClick ={} ) {
            Text("Just btn")
        }

        OutlinedButton(onClick = {}) {
            Text("Outline btn")
        }
        FilledTonalButton(onClick = {}) {
            Text("Filled tonal btn")
        }

    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lesson1AssignmentTheme {
        Greeting("Android")
    }
}