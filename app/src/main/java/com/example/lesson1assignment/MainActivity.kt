package com.example.lesson1assignment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.lesson1assignment.ui.theme.Lesson1AssignmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lesson1AssignmentTheme {
                val navController = rememberNavController()
                NavHost(navController = navController, startDestination = "home") {
                    composable("home") {
                        HomeComposer(navController)
                    }

                    // 1. Defining the route with an argument placeholder: {count}
                    composable(
                        route = "layout/{count}",
                        arguments = listOf(
                            // 2. Specifying the argument type (IntType) for safer extraction
                            navArgument("count") { 
                                type = NavType.IntType 
                                defaultValue = 2
                            }
                        )
                    ) { backStackEntry ->
                        // 3. Extracting the argument from the backStackEntry using the key "count"
                        val count = backStackEntry.arguments?.getInt("count")
                        LayoutComponents(nav = navController, count = count)
                    }
                }
            }
        }
    }
}

@Composable
fun HomeComposer(nav: NavController) {
    var progress by remember { mutableFloatStateOf(0.0f) }
    Column {
        Button(
            onClick = {
                // 4. Passing the argument by appending it to the destination route.
                // We convert the float progress to an Integer count for the next screen.
                val countValue = (progress * 100).toInt()
                nav.navigate("layout/$countValue")
            },
            modifier = Modifier.padding(30.dp)
        ) {
            Text("Go to layout")
        }

        StatefulInputs(
            progress = progress,
            info = "Current progress: ${(progress * 100).toInt()}%",
            increase = {
                if (progress < 1f)
                    progress += 0.1f
                else
                    progress = 0.0f
            }
        )
    }
}

@Composable
fun StatefulInputs(progress: Float, info: String, increase: () -> Unit) {
    Column(
        modifier = Modifier
            .padding(16.dp)
            .border(width = 2.dp, color = Color.Blue)
            .padding(16.dp)
    ) {
        LinearProgressIndicator(progress = { progress })
        Text(info)
        ElevatedButton(onClick = increase) {
            Text("${(progress * 100).toInt()}% Increase")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Lesson1AssignmentTheme {
        val nav = rememberNavController()
        HomeComposer(nav = nav)
    }
}
