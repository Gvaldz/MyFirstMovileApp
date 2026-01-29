package com.example.myapplication.count.presentation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun CountSreen(viewModel: CountViewModel = viewModel()){
    val count = viewModel.count.collectAsStateWithLifecycle()

    Column(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.SpaceAround,)
    {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ){
                Text(text = "Count: ${count.value}",
                    fontSize = 30.sp
                    )
        }

        Row (
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth(),
            ){
            Button(
                modifier = Modifier.padding(10.dp),
                onClick = { viewModel.Increment()}
            ) {
                Text(text = "Aumentar")
            }
            Button(
                modifier = Modifier.padding(10.dp),
                onClick = { viewModel.Decrement()}
            ) {
                Text(text = "Disminuir")
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CountPreview(){
    CountSreen()
}