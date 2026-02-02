  package com.example.lesson1assignment

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.collection.emptyLongSet
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.lesson1assignment.ui.theme.Lesson1AssignmentTheme

  class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {


            Lesson1AssignmentTheme {
                StateExample()
                }
            }
        }
    }
@Composable
fun StateExample(){
    var progress by remember { mutableFloatStateOf(0.0f) }
    Column(

    ) {
        StatefulInputs(progress=progress, info = "Current progress:${progress*100}",
            increase = {
                if(progress<1)
                    progress += 0.1f;
                else
                    progress= 0.0f
            }

            )
    }
}

  @Composable
  fun StatefulInputs( progress: Float, info :String, increase:()-> Unit ) {

      Column(
          modifier=Modifier
              .padding(16.dp)
              .border(
                  width = 2.dp,
                  color = Color.Blue
              ) .padding(16.dp)

      ) {


          LinearProgressIndicator( progress = { progress } )
          Text( info)
ElevatedButton(onClick = increase) {
    Text("$progress Increase")
}
      }
  }








@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lesson1AssignmentTheme {
        StateExample()
    }
}