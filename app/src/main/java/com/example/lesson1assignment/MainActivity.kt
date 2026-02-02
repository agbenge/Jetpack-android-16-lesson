  package com.example.lesson1assignment

import android.R
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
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
    var userName by remember { mutableStateOf("") }
    Column() {
        StatefulInputs()
    }
}

  @Composable
  fun StatefulInputs(  ) {
      var userName by remember { mutableStateOf("") }

      var isCheck by remember { mutableStateOf(false) }
      var switchOn by remember { mutableStateOf(false) }
      var selected by remember { mutableStateOf("One") }

      Column(

          modifier=Modifier
              .padding(16.dp)
              .border(
                  width = 2.dp,
                  color = Color.Blue
              )

      ) {

          TextField(
              label = { Text("User name") },
              value = userName,
              onValueChange = {
                      str-> userName=str
              }
          )
          Checkbox(
              checked = isCheck,
              onCheckedChange = {
                  b-> isCheck=b
              }
          )

          Switch(
              checked = switchOn,
              onCheckedChange = {
                      b-> switchOn=b
              }
          )

          Column(
              modifier = Modifier.border(
                  width = 4.dp,
                  color = Color.Cyan
              )
          ) {

              RadioButton(
                  selected = selected=="One",
                  onClick = {
                      selected="One"
                  }
              )

              RadioButton(
                  selected = selected=="Two",
                  onClick = {
                      selected="Two"
                  }
              )
              RadioButton(
                  selected = selected=="Three",
                  onClick = {
                      selected="Three"
                  }
              )
          }


          Text("User name: $userName")
          Text("check is : $isCheck")
          Text("Swich on  : $switchOn")
          Text("Selected  : $selected")




          Column(
              modifier = Modifier.border(
                  width = 4.dp,
                  color = Color.Cyan
              )
          ) {

              CustomRadioButton(
                  isSelected = selected == "One",
                  label = "One",
                  onSelected =   {
                      selected="One"
                  }
              )

              CustomRadioButton(
                  isSelected = selected == "Two",
                  label = "Two",
                  onSelected =   {
                      selected="Two"
                  }
              )
              CustomRadioButton(
                  isSelected = selected == "Three",
                  label = "Three",
                  onSelected =   {
                      selected="Three"
                  }
              )
          }


          LinearProgressIndicator()
          CircularProgressIndicator( )
          LinearProgressIndicator( progress = { ->0.9f } )
          CircularProgressIndicator( progress = {-> 0.3f })

      }
  }



  @Composable
  fun CustomRadioButton(
      label:String, isSelected: Boolean, onSelected:()->Unit
  ){
      Row(verticalAlignment = Alignment.Bottom) {


          RadioButton(
              selected = isSelected,
              onClick = onSelected
          )
          Text(label)
      }

  }




@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lesson1AssignmentTheme {
        StateExample()
    }
}