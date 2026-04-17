package com.example.biometrico.activitys

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.biometrico.ui.theme.*

@Composable
fun GraphScreen(onVolver: () -> Unit) {
    var verKilometros by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .padding(24.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Spacer(modifier = Modifier.height(16.dp))

        // --- ENCABEZADO ---
        Row(verticalAlignment = Alignment.CenterVertically) {
            Column(modifier = Modifier.weight(1f)) {
                Text("ANÁLISIS", color = NeonGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold, letterSpacing = 2.sp)
                Text("RENDIMIENTO", color = TextWhite, fontSize = 28.sp, fontWeight = FontWeight.Black)
            }
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceDark)
                    .padding(horizontal = 8.dp, vertical = 4.dp)
            ) {
                Text("LIVE", color = NeonGreen, fontSize = 10.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- DASHBOARD DE BURBUJAS ---
        Box(modifier = Modifier.fillMaxWidth().height(180.dp)) {
            MetricBubble(valor = "315.0", label = "KMS", color = NeonGreen, size = 110.dp, modifier = Modifier.align(Alignment.TopStart))
            MetricBubble(valor = "11", label = "SESIONES", color = ElectricBlue, size = 85.dp, modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 10.dp))
            MetricBubble(valor = "1.8", label = "PACE", color = SunsetOrange, size = 75.dp, modifier = Modifier.align(Alignment.TopEnd).padding(top = 20.dp))
        }

        Spacer(modifier = Modifier.height(40.dp))

        // --- SELECTOR CIRCULAR ---
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.Center) {
            TabCircular(activo = verKilometros, icon = Icons.Default.Straighten, label = "KM") { verKilometros = true }
            Spacer(modifier = Modifier.width(24.dp))
            TabCircular(activo = !verKilometros, icon = Icons.Default.Timer, label = "MIN") { verKilometros = false }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- ÁREA DE GRÁFICA CON DATOS REALES ---
        Text(
            text = if (verKilometros) "FLUJO DE DISTANCIA (7D)" else "FLUJO DE TIEMPO (7D)",
            color = TextGray, fontSize = 11.sp, fontWeight = FontWeight.Bold,
            modifier = Modifier.fillMaxWidth(), textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth().height(220.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.Bottom
        ) {
            // Datos: Valor y Fecha
            val datosKms = listOf("10" to "12/04", "5" to "13/04", "15" to "14/04", "8" to "15/04", "12" to "16/04", "20" to "17/04", "10" to "HOY")
            val datosMins = listOf("45" to "12/04", "30" to "13/04", "60" to "14/04", "40" to "15/04", "50" to "16/04", "90" to "17/04", "45" to "HOY")

            val listaActual = if(verKilometros) datosKms else datosMins
            val maxValor = if(verKilometros) 25f else 100f

            listaActual.forEach { dato ->
                DataPylon(
                    alturaPerc = dato.first.toFloat() / maxValor,
                    color = if(verKilometros) NeonGreen else ElectricBlue,
                    valor = dato.first + if(verKilometros) "k" else "m",
                    fecha = dato.second
                )
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // --- RESUMEN ÚLTIMO ENTRENAMIENTO ---
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = SurfaceDark,
            shape = RoundedCornerShape(50.dp),
            border = androidx.compose.foundation.BorderStroke(1.dp, NeonGreen.copy(0.2f))
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Default.History, null, tint = NeonGreen, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("ÚLTIMO: 10 KM", color = TextWhite, fontSize = 13.sp, fontWeight = FontWeight.Bold)
                }
                Text("16/04", color = TextGray, fontSize = 11.sp)
                Text("4.5 min/km", color = NeonGreen, fontSize = 12.sp, fontWeight = FontWeight.Bold)
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- BOTÓN VOLVER ---
        Button(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth().height(60.dp),
            colors = ButtonDefaults.buttonColors(containerColor = SurfaceDark),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text("PANEL PRINCIPAL", color = TextWhite, fontWeight = FontWeight.Bold)
        }

        Spacer(modifier = Modifier.height(24.dp))
    }
}

@Composable
fun DataPylon(alturaPerc: Float, color: Color, valor: String, fecha: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxHeight()
    ) {
        Text(valor, color = TextWhite, fontSize = 10.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(4.dp))
        Box(
            modifier = Modifier
                .width(14.dp)
                .weight(1f, fill = false)
                .fillMaxHeight(alturaPerc)
                .clip(RoundedCornerShape(topStart = 6.dp, topEnd = 6.dp))
                .background(Brush.verticalGradient(listOf(color, color.copy(0.1f))))
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(fecha, color = TextGray, fontSize = 9.sp)
    }
}

@Composable
fun MetricBubble(valor: String, label: String, color: Color, size: androidx.compose.ui.unit.Dp, modifier: Modifier) {
    Box(
        modifier = modifier
            .size(size)
            .clip(CircleShape)
            .background(Brush.radialGradient(listOf(color.copy(0.2f), Color.Transparent)))
            .border(1.dp, color.copy(0.4f), CircleShape),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(valor, color = TextWhite, fontSize = (size.value / 4.5).sp, fontWeight = FontWeight.Black)
            Text(label, color = color, fontSize = 9.sp, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun TabCircular(activo: Boolean, icon: ImageVector, label: String, onClick: () -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        IconButton(
            onClick = onClick,
            modifier = Modifier
                .size(60.dp)
                .clip(CircleShape)
                .background(if (activo) NeonGreen else SurfaceDark)
        ) {
            Icon(icon, null, tint = if (activo) DarkBackground else TextGray)
        }
        Spacer(modifier = Modifier.height(4.dp))
        Text(label, color = if (activo) TextWhite else TextGray, fontSize = 10.sp, fontWeight = FontWeight.Bold)
    }
}