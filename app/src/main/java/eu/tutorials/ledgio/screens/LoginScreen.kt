package eu.tutorials.ledgio.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import eu.tutorials.ledgio.R
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.BorderStroke

@Composable
fun LoginScreen(
    onLoginClick: () -> Unit,
    onCreateClick: () -> Unit,
    onForgotPasswordClick: () -> Unit
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordWarning by remember { mutableStateOf("") }

    fun isPasswordValid(pw: String): Boolean {
        return pw.length >= 6 && pw.all { it.isLetterOrDigit() }
    }

    val isLoginEnabled = username.isNotBlank() && password.isNotBlank()

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF9F9F9))
    ) {
        Column(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .fillMaxWidth()
                .padding(top = 72.dp), // Increased top padding
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Image(
                painter = painterResource(id = R.drawable.ledgio_logo),
                contentDescription = "App Logo",
                modifier = Modifier.size(120.dp) // slightly bigger logo if desired
            )
            Spacer(modifier = Modifier.height(44.dp)) // Increased space after logo
            Text(
                text = "Welcome !",
                style = TextStyle(fontSize = 26.sp, fontWeight = FontWeight.Medium, color = Color(0xFF516182)),
                modifier = Modifier.padding(bottom = 36.dp)
            )
            OutlinedTextField(
                value = username,
                onValueChange = { username = it },
                label = { Text("Username", fontSize = 14.sp, color = Color(0xFF8CA1BE)) },
                singleLine = true,
                modifier = Modifier
                    .fillMaxWidth(0.80f)
                    .height(56.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF8CA1BE),
                    unfocusedBorderColor = Color(0xFF8CA1BE)
                )
            )
            Spacer(modifier = Modifier.height(24.dp)) // Increased space between fields
            OutlinedTextField(
                value = password,
                onValueChange = {
                    password = it
                    passwordWarning = if (it.isNotEmpty() && !isPasswordValid(it)) {
                        "Password must be 6+ characters and alphanumeric"
                    } else {
                        ""
                    }
                },
                label = { Text("Password", fontSize = 14.sp, color = Color(0xFF8CA1BE)) },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                modifier = Modifier
                    .fillMaxWidth(0.80f)
                    .height(56.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = Color(0xFF8CA1BE),
                    unfocusedBorderColor = Color(0xFF8CA1BE)
                )
            )

            if (passwordWarning.isNotEmpty()) {
                Text(
                    text = passwordWarning,
                    color = MaterialTheme.colorScheme.error,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(start = 20.dp)
                )
            }
            Spacer(modifier = Modifier.height(44.dp)) // Bigger space before buttons
            Button(
                onClick = { if (isLoginEnabled) onLoginClick() },
                enabled = isLoginEnabled,
                colors = if (isLoginEnabled) {
                    ButtonDefaults.buttonColors(containerColor = Color.Transparent)
                } else {
                    ButtonDefaults.buttonColors(
                        containerColor = Color.Transparent,
                        contentColor = Color.LightGray
                    )
                },
                border = BorderStroke(1.dp, if (isLoginEnabled) Color(0xFF516182) else Color.Gray),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth(0.60f)
                    .height(48.dp)
            ) {
                Text("Log in", color = if (isLoginEnabled) Color(0xFF516182) else Color.LightGray, fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(32.dp)) // Extra space before create section
            Text(
                text = "Don't Have a store?",
                color = Color(0xFF516182),
                fontSize = 16.sp
            )
            Spacer(modifier = Modifier.height(12.dp))
            Button(
                onClick = { onCreateClick() },
                colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                border = BorderStroke(1.dp, Color(0xFF516182)),
                shape = RoundedCornerShape(20.dp),
                modifier = Modifier
                    .fillMaxWidth(0.60f)
                    .height(48.dp)
            ) {
                Text("Create", color = Color(0xFF516182), fontSize = 18.sp)
            }
            Spacer(modifier = Modifier.height(48.dp)) // More space before forgot password link
            TextButton(onClick = { onForgotPasswordClick() }) {
                Text(
                    text = "Forgot Password",
                    color = Color(0xFF516182),
                    fontSize = 16.sp,
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

