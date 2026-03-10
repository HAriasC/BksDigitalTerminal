package com.bks.terminal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun App() {
    MaterialTheme {
        val deviceManager = remember { getDeviceManager() }
        val availableFeatures = remember { deviceManager.getAvailableFeatures() }
        var logText by remember { mutableStateOf("Seleccione una opción del menú") }

        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            Column(
                modifier = Modifier.fillMaxSize().padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "BKS - Terminal Digital de Autoservicio",
                    style = MaterialTheme.typography.headlineMedium
                )
                
                Spacer(Modifier.height(16.dp))
                
                Card(
                    modifier = Modifier.fillMaxWidth().height(120.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.surfaceVariant
                    )
                ) {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = logText,
                            modifier = Modifier.padding(16.dp),
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }

                Spacer(Modifier.height(24.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(availableFeatures) { feature ->
                        Button(
                            onClick = {
                                when (feature) {
                                    DeviceFeature.IP_ADDRESS -> {
                                        logText = "IP: ${deviceManager.getIpAddress()}\nHost: ${deviceManager.getHostname()}"
                                    }
                                    DeviceFeature.USB_PRINTER -> {
                                        logText = "Hardware detectado: Impresora Térmica Industrial\nEstado: Lista para impresión de tickets/vouchers."
                                    }
                                    DeviceFeature.FINGERPRINT_SCANNER -> {
                                        logText = "Hardware detectado: Lector Biométrico DigitalPersona\nAcción: Esperando validación con RENIEC..."
                                    }
                                    DeviceFeature.INTERNAL_BIOMETRICS -> {
                                        logText = "Iniciando Autenticación Nativa...\n(FaceID/TouchID/Android Biometrics)"
                                    }
                                    else -> {}
                                }
                            },
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.medium
                        ) {
                            Text(feature.displayName)
                        }
                    }
                }
            }
        }
    }
}
