package com.example.logiruta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    LogiRutaApp()
                }
            }
        }
    }
}

@Composable
fun LogiRutaApp() {
    var pestanaActiva by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(18.dp)
            .verticalScroll(rememberScrollState()),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(
            text = "LogiRuta - Logística Última Milla",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { pestanaActiva = 0 },
                modifier = Modifier.weight(1f)
            ) {
                Text("1. Cliente")
            }
            OutlinedButton(
                onClick = { pestanaActiva = 1 },
                modifier = Modifier.weight(1f)
            ) {
                Text("2. Conductor")
            }
            OutlinedButton(
                onClick = { pestanaActiva = 2 },
                modifier = Modifier.weight(1f)
            ) {
                Text("3. Despliegue")
            }
        }

        when (pestanaActiva) {
            0 -> SeccionLogiRutaCliente()
            1 -> SeccionLogiRutaConductor()
            2 -> SeccionEstrategiaDistribucion()
        }
    }
}

@Composable
fun SeccionLogiRutaCliente() {
    var numeroGuia by remember { mutableStateOf("LR-2026-8841") }
    var horarioPreferido by remember { mutableStateOf("14:00 - 17:00 hrs") }
    var estadoEnvio by remember { mutableStateOf("En ruta hacia domicilio (Monterrey, N.L.)") }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "App Pública: LogiRuta Cliente",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(text = "Canal: Google Play Store y Apple App Store (Público)", fontSize = 13.sp)
                Text(text = "Permiso ubicación: Solo en primer plano (While In Use)", fontSize = 13.sp)
            }
        }

        OutlinedTextField(
            value = numeroGuia,
            onValueChange = { numeroGuia = it },
            label = { Text("Número de Guía de Rastreo") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        OutlinedTextField(
            value = horarioPreferido,
            onValueChange = { horarioPreferido = it },
            label = { Text("Ventana de Entrega Programada") },
            modifier = Modifier.fillMaxWidth(),
            singleLine = true
        )

        Button(
            onClick = {
                estadoEnvio = "Entrega reprogramada ($horarioPreferido) para guía $numeroGuia. Notificación enviada."
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Confirmar Programación de Entrega")
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(14.dp)) {
                Text(text = "Estatus Actual del Paquete", fontWeight = FontWeight.Bold)
                Text(text = estadoEnvio, fontSize = 14.sp)
            }
        }
    }
}

@Composable
fun SeccionLogiRutaConductor() {
    var evidenciaRegistrada by remember { mutableStateOf("Pendiente de escaneo en punto de entrega") }

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(
                    text = "App Corporativa: LogiRuta Conductor",
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
                Text(text = "Canal: Managed Google Play (Privado) y Apple Business Manager", fontSize = 13.sp)
                Text(text = "Seguridad: No visible en búsquedas públicas; acceso por MDM", fontSize = 13.sp)
                Text(text = "GPS Corporativo: Telemetría activa en ruta", fontSize = 13.sp)
            }
        }

        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(text = "Ruta Asignada: Unidad #14 - Zona Norte", fontWeight = FontWeight.Bold)
                Text(text = "Paradas restantes: 8 paquetes prioritarios", fontSize = 14.sp)
                Text(text = "Evidencia: $evidenciaRegistrada", fontSize = 14.sp)
            }
        }

        Button(
            onClick = {
                evidenciaRegistrada = "Firma digital y fotografía geolocalizada capturadas correctamente."
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Registrar Evidencia de Entrega")
        }
    }
}

@Composable
fun SeccionEstrategiaDistribucion() {
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(
                modifier = Modifier.padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                Text(text = "Empaquetado y Automatización CI/CD", fontWeight = FontWeight.Bold, fontSize = 16.sp)
                Text(text = "Android: AAB (Play Store) y APK firmado (Distribución privada)", fontSize = 13.sp)
                Text(text = "iOS: Archivo IPA firmado con certificados de distribución", fontSize = 13.sp)
                Text(text = "Pipeline CI/CD: GitHub Actions + Fastlane + Firebase App Distribution", fontSize = 13.sp)
                Text(text = "Gobernanza: Cuentas corporativas con RBAC (sin usuario único)", fontSize = 13.sp)
            }
        }
    }
}
