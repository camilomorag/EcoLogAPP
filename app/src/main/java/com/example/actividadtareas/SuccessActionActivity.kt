package com.example.actividadtareas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.actividadtareas.ui.theme.ActividadTareasTheme

class SuccessActionActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val activityName = intent.getStringExtra("activity_name") ?: "tu acción"

        setContent {
            ActividadTareasTheme {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "¡Guardado exitosamente!",
                        style = MaterialTheme.typography.headlineMedium
                    )

                    Text(
                        text = "Gracias por registrar \"$activityName\".",
                        modifier = Modifier.padding(top = 12.dp),
                        style = MaterialTheme.typography.bodyLarge
                    )

                    Text(
                        text = "Tu compromiso ambiental genera conciencia y cambio.",
                        modifier = Modifier.padding(top = 8.dp),
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Button(
                        onClick = { finish() },
                        modifier = Modifier.padding(top = 24.dp)
                    ) {
                        Text("Finalizar")
                    }
                }
            }
        }
    }
}