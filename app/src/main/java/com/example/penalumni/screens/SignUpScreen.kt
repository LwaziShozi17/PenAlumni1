package com.example.penalumni.screens

import android.widget.Toast
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.penalumni.R
import com.example.penalumni.Routes
import com.example.penalumni.data.User
import com.example.penalumni.viewmodel.UserViewModel

@Composable
fun SignUpScreen(navController: NavController, viewModel: UserViewModel) {
    val context = LocalContext.current

    var studentNumber by remember { mutableStateOf("") }
    var name by remember { mutableStateOf("") }
    var surname by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(R.drawable.fitness),
            contentDescription = "Logo Image",
            modifier = Modifier.size(200.dp)
        )

        Text(text = "Sign Up", fontSize = 30.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = "Create a new account", fontSize = 15.sp)

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(value = studentNumber, onValueChange = { studentNumber = it }, label = { Text("Username") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Name") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = surname, onValueChange = { surname = it }, label = { Text("Surname") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            visualTransformation = PasswordVisualTransformation()
        )

        Spacer(modifier = Modifier.height(20.dp))

        Button(
            onClick = {
                if (studentNumber.isBlank() || name.isBlank() || surname.isBlank() || email.isBlank() || password.isBlank()) {
                    Toast.makeText(context, "Please fill in all fields", Toast.LENGTH_SHORT).show()
                    return@Button
                }

                val user = User(studentNumber, name, surname, email, password)
                viewModel.registerUser(user)
                Toast.makeText(context, "Account Created!", Toast.LENGTH_SHORT).show()
                navController.navigate(Routes.login)
            },
            modifier = Modifier.size(width = 250.dp, height = 50.dp)
        ) {
            Text("Register", fontSize = 20.sp)
        }

        Spacer(modifier = Modifier.height(25.dp))

        Text(
            text = "Already have an account? Login",
            fontSize = 15.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.clickable {
                navController.navigate(Routes.login)
            }
        )
    }
}
