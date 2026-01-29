package com.example.myapplication.features.login.presentation.screens
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Button
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.myapplication.R
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(){
    var username by remember { mutableStateOf("")}
    var password by remember { mutableStateOf("")}

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceAround) {
        Surface() {
            Text(text = "Bienvenido")
        }
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Image(
                modifier = Modifier.size(250.dp),
                painter = painterResource(id = R.drawable.totoro),
                contentDescription = "Totoro")
            Spacer(
                modifier = Modifier.height(10.dp)
                    .padding(horizontal = 10.dp))
            TextField(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                value =  username,
                onValueChange = {it: String -> username = it},
                placeholder = {Text (text = "Username")}
            )
            TextField(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                value =  password,
                onValueChange = {it: String -> password = it},
                placeholder = {Text (text = "Password")}
            )
            Button(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 10.dp),
                onClick = {}
            ) {
                Text(text = "Iniciar Sesión")
            }
        }
        Text( text = "©Totoro y asociados")
    }
}

@Preview(showBackground = true)
@Composable
fun LoginScreenPreview(){
    LoginScreen()
}