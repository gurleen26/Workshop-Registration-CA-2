package com.example.ca_2

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.ca_2.ui.theme.CA2Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavigation()
        }
    }
}

@Composable
fun WorkshopRegistrationScreen(navController: NavController) {

    val context = LocalContext.current

    var title by remember { mutableStateOf("") }
    var workshopId by remember { mutableStateOf("") }
    var sessions by remember { mutableStateOf("") }
    var isChecked by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        TextField(
            value = title,
            onValueChange = { title = it },
            label = { Text("Workshop Title") }
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = workshopId,
            onValueChange = { workshopId = it },
            label = { Text("Workshop ID") }
        )
        Spacer(modifier = Modifier.height(10.dp))
        TextField(
            value = sessions,
            onValueChange = { sessions = it },
            label = { Text("Number of Sessions") }
        )
        Spacer(modifier = Modifier.height(10.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Checkbox(
                checked = isChecked,
                onCheckedChange = { isChecked = it }
            )
            Text("Confirm registration details")
        }

        Button(onClick = {
            val sessionCount = sessions.toIntOrNull() ?: 0

            if (sessionCount > 0 && isChecked) {
                navController.navigate(
                    "confirm/$title/$workshopId/$sessionCount"
                )
            } else {
                Toast.makeText(
                    context,
                    "Please enter valid details and confirm the registration.",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }) {
            Text("Register")
        }
    }
}


@Composable
fun ConfirmationScreen(title: String, id: String, sessions: String) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center
    ) {
        Text("Workshop Title: $title")
        Text("Workshop ID: $id")
        Text("Number of Sessions: $sessions")
    }
}
@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    NavHost(navController, startDestination = "register") {

        composable("register") {
            WorkshopRegistrationScreen(navController)
        }

        composable("confirm/{title}/{id}/{sessions}") { backStackEntry ->
            ConfirmationScreen(
                title = backStackEntry.arguments?.getString("title") ?: "",
                id = backStackEntry.arguments?.getString("id") ?: "",
                sessions = backStackEntry.arguments?.getString("sessions") ?: ""
            )
        }
    }
}
