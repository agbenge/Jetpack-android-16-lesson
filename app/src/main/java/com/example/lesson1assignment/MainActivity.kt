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
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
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
Box(

    modifier=Modifier.padding(16.dp)
        .border( width = 5.dp,
            color = androidx.compose.ui.graphics.Color.Red)

) {
    Column(

        modifier=Modifier.padding(16.dp)
            .border( width = 2.dp,
                color = androidx.compose.ui.graphics.Color.Blue)

    ) {
        Text(
            fontSize = 20.sp,
           style =  TextStyle(
               color = androidx.compose.ui.graphics.Color.Red,
               textDecoration = TextDecoration.combine(
               listOf(
                   TextDecoration.Underline,
                   TextDecoration.LineThrough
               )
           )),
            text = "Hello $name",
            modifier = Modifier.padding(start = 35.dp,
                top = 5.dp , end = 5.dp)
        )
        Text(
            text = "Download it from PlayStore",
            modifier = modifier.padding(all = 5.dp ,),
                    style =  TextStyle(
            textDecoration = TextDecoration.combine(
                listOf(
                    TextDecoration.Underline,
                )
            )),
        )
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