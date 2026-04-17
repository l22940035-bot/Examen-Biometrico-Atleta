package com.example.biometrico.activitys

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.biometrico.components.BotonDeportivo
import com.example.biometrico.ui.theme.*

@Composable
fun HomeScreen(
    onNavigateToVoice: () -> Unit,
    onNavigateToGraphs: () -> Unit,
    onLogout: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
            .verticalScroll(rememberScrollState())
            .padding(24.dp)
    ) {
        // --- 1. ENCABEZADO (PERFIL Y SALUDO) ---
        Row(
            modifier = Modifier.fillMaxWidth().padding(top = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Avatar circular
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(Brush.linearGradient(listOf(NeonGreen, ElectricBlue))),
                contentAlignment = Alignment.Center
            ) {
                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(45.dp), tint = DarkBackground)
            }

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(text = "HOLA, ATLETA!", color = TextWhite, fontSize = 26.sp, fontWeight = FontWeight.Black)
                Text(text = "Sesión activa • Autenticación exitosa", color = NeonGreen, fontSize = 12.sp)
            }

            IconButton(onClick = onLogout) {
                Icon(Icons.Default.Logout, contentDescription = "Cerrar", tint = TextWhite.copy(alpha = 0.6f))
            }
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 2. DASHBOARD DE CUADRANTES (MÉTRICAS) ---
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SurfaceDark),
            shape = RoundedCornerShape(24.dp)
        ) {
            Column(modifier = Modifier.padding(16.dp)) {
                Row(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                    MetricaCuadrante(modifier = Modifier.weight(1f), icon = Icons.Default.DirectionsRun, valor = "315.0", label = "KMS TOTALES", color = NeonGreen)
                    Divider(modifier = Modifier.fillMaxHeight().width(1.dp).padding(vertical = 15.dp), color = Color.White.copy(0.1f))
                    MetricaCuadrante(modifier = Modifier.weight(1f), icon = Icons.Default.Speed, valor = "1.8", label = "PACE PROMEDIO", subLabel = "min/km", color = ElectricBlue)
                }
                Divider(modifier = Modifier.fillMaxWidth().height(1.dp).padding(horizontal = 15.dp), color = Color.White.copy(0.1f))
                Row(modifier = Modifier.fillMaxWidth().height(120.dp)) {
                    MetricaCuadrante(modifier = Modifier.weight(1f), icon = Icons.Default.FitnessCenter, valor = "11", label = "SESIONES", color = NeonGreen)
                    Divider(modifier = Modifier.fillMaxHeight().width(1.dp).padding(vertical = 15.dp), color = Color.White.copy(0.1f))
                    MetricaCuadrante(modifier = Modifier.weight(1f), icon = Icons.Default.LocalFireDepartment, valor = "2D", label = "RACHA ACTUAL", color = SunsetOrange)
                }
            }
        }

        Spacer(modifier = Modifier.height(24.dp))

        // --- 3. BANDA DE VERIFICACIÓN ---
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(12.dp))
                .background(NeonGreen.copy(alpha = 0.1f))
                .border(1.dp, NeonGreen.copy(alpha = 0.3f), RoundedCornerShape(12.dp))
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(24.dp))
            Spacer(modifier = Modifier.width(12.dp))
            Text(text = "SESIÓN VERIFICADA CON HUELLA", color = TextWhite, fontSize = 13.sp, fontWeight = FontWeight.Bold, letterSpacing = 1.sp)
        }

        Spacer(modifier = Modifier.height(32.dp))

        // --- 4. BOTÓN PRINCIPAL DE ACCIÓN ---
        Button(
            onClick = onNavigateToVoice,
            modifier = Modifier.fillMaxWidth().height(80.dp),
            shape = RoundedCornerShape(20.dp),
            colors = ButtonDefaults.buttonColors(containerColor = NeonGreen)
        ) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f)) {
                    Text("REGISTRAR", color = DarkBackground, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                    Text("ENTRENAMIENTO", color = DarkBackground, fontWeight = FontWeight.Black, fontSize = 22.sp)
                }
                Icon(Icons.Default.Mic, contentDescription = null, tint = DarkBackground, modifier = Modifier.size(36.dp))
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- 5. BOTONES SECUNDARIOS (EN PARALELO) ---
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            // Botón de icono para gráficas
            OutlinedButton(
                onClick = onNavigateToGraphs,
                modifier = Modifier.size(80.dp),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f)),
                contentPadding = PaddingValues(0.dp)
            ) {
                Icon(Icons.Default.BarChart, contentDescription = null, tint = NeonGreen, modifier = Modifier.size(32.dp))
            }

            // Botón de texto "Ver Estadísticas"
            OutlinedButton(
                onClick = onNavigateToGraphs,
                modifier = Modifier.weight(1f).height(80.dp),
                shape = RoundedCornerShape(20.dp),
                border = BorderStroke(1.dp, Color.White.copy(alpha = 0.2f))
            ) {
                Text(
                    text = "VER\nESTADÍSTICAS",
                    color = TextWhite,
                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                    fontWeight = FontWeight.Bold,
                    fontSize = 14.sp
                )
            }
        }
    }
}

@Composable
fun MetricaCuadrante(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    valor: String,
    label: String,
    subLabel: String = "",
    color: Color
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(28.dp))
        Spacer(modifier = Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.Bottom) {
            Text(text = valor, color = TextWhite, fontSize = 24.sp, fontWeight = FontWeight.Bold)
            if (subLabel.isNotEmpty()) {
                Spacer(modifier = Modifier.width(4.dp))
                Text(text = subLabel, color = TextGray, fontSize = 12.sp, modifier = Modifier.padding(bottom = 4.dp))
            }
        }
        Text(text = label, color = TextGray, fontSize = 10.sp, fontWeight = FontWeight.Medium)
    }
}