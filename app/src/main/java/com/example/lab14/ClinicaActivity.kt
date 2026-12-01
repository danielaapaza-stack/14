package com.example.lab14

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.lab14.ui.theme.Lab14Theme

class ClinicaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        // El widget envía la sección como "extra" del Intent
        val seccion = intent.getStringExtra("seccion") ?: "Pacientes"

        setContent {
            Lab14Theme {
                Column(modifier = Modifier.fillMaxSize().systemBarsPadding().padding(24.dp)) {
                    Text("Clínica Dental", style = MaterialTheme.typography.labelLarge)
                    Text(seccion, style = MaterialTheme.typography.headlineMedium)
                    Spacer(Modifier.height(16.dp))

                    if (seccion == "Nueva cita") {
                        OutlinedTextField(value = "", onValueChange = {}, label = { Text("Paciente") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = "", onValueChange = {}, label = { Text("Fecha y hora") }, modifier = Modifier.fillMaxWidth())
                        OutlinedTextField(value = "", onValueChange = {}, label = { Text("Motivo") }, modifier = Modifier.fillMaxWidth())
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = { finish() }, modifier = Modifier.fillMaxWidth()) { Text("Guardar cita") }
                    } else {
                        listOf("Ana Quispe Mamani", "Luis Condori Flores", "María Flores Ccama").forEach { nombre ->
                            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp)) {
                                Text(nombre, modifier = Modifier.padding(16.dp))
                            }
                        }
                        Spacer(Modifier.height(16.dp))
                        Button(onClick = { finish() }, modifier = Modifier.fillMaxWidth()) { Text("Volver") }
                    }
                }
            }
        }
    }
}