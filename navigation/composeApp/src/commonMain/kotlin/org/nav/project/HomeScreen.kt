package org.nav.project

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.runtime.Composable
import  androidx.compose.ui.Modifier

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp


@Composable
fun HomeScreen(onNext: (String, String) -> Unit) {
    Column(Modifier.fillMaxSize()) {

        Text("Home Screen", modifier = Modifier.padding(16.dp))

        Button(
            onClick = { onNext("1", "Pankaj") },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Open Pankaj Details")
        }

        Button(
            onClick = { onNext("2", "Rahul") },
            modifier = Modifier.padding(16.dp)
        ) {
            Text("Open Rahul Details")
        }
    }
}
