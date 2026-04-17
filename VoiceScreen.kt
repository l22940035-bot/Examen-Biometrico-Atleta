package com.example.biometrico.activitys

import android.widget.Toast
import androidx.biometric.BiometricManager
import androidx.biometric.BiometricPrompt
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Fingerprint
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalContext
import androidx.core.content.ContextCompat
import androidx.fragment.app.FragmentActivity
import com.example.biometrico.components.BotonDeportivo // <-- Tu nuevo botón deportivo
import com.example.biometrico.ui.theme.* // <-- Tus nuevos colores

@Composable
fun LoginActivity(onAutenticacionExitosa: () -> Unit = {}) {

    val context = LocalContext.current
    val activity = context as? FragmentActivity

    // Contador de intentos fallidos (RNF03)
    var intentosFallidos by remember { mutableStateOf(0) }
    var mensajeEstado by remember { mutableStateOf("") }
    var bloqueado by remember { mutableStateOf(false) }

    // Verificar si el dispositivo tiene sensor biométrico
    val tieneBiometrico = remember {
        val bm = BiometricManager.from(context)
        bm.canAuthenticate(BiometricManager.Authenticators.BIOMETRIC_WEAK) ==
                BiometricManager.BIOMETRIC_SUCCESS
    }

    val infiniteTransition = rememberInfiniteTransition(label = "bg")
    val bgScale by infiniteTransition.animateFloat(
        initialValue = 1f,
        targetValue  = 1.2f,
        animationSpec = infiniteRepeatable(
            animation = tween(3000, easing = EaseInOut),
            repeatMode = RepeatMode.Reverse
        ),
        label = "bgScale"
    )

    // Animación de error (shake)
    val shakeOffset by animateFloatAsState(
        targetValue = if (intentosFallidos > 0) 0f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioHighBouncy),
        label = "shake"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground) // Fondo oscuro
    ) {
        // Decoraciones de fondo
        Box(
            modifier = Modifier
                .size(300.dp)
                .scale(bgScale)
                .offset(x = (-60).dp, y = (-60).dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            ElectricBlue.copy(alpha = 0.15f), // Azul neón
                            DarkBackground.copy(alpha = 0f)
                        )
                    )
                )
        )
        Box(
            modifier = Modifier
                .size(250.dp)
                .align(Alignment.BottomEnd)
                .offset(x = 60.dp, y = 60.dp)
                .clip(CircleShape)
                .background(
                    Brush.radialGradient(
                        colors = listOf(
                            NeonGreen.copy(alpha = 0.15f), // Verde neón
                            DarkBackground.copy(alpha = 0f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Badge
            Box(
                modifier = Modifier
                    .clip(CircleShape)
                    .background(
                        Brush.horizontalGradient(
                            listOf(ElectricBlue.copy(0.2f), NeonGreen.copy(0.2f))
                        )
                    )
                    .padding(horizontal = 16.dp, vertical = 6.dp)
            ) {
                Text(
                    text = "BITÁCORA DEPORTIVA",
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Bold,
                    color = NeonGreen,
                    letterSpacing = 2.sp
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Ícono adaptado: huella o advertencia si no hay sensor
            if (!tieneBiometrico) {
                Box(
                    modifier = Modifier
                        .size(96.dp)
                        .clip(CircleShape)
                        .background(SunsetOrange.copy(alpha = 0.2f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        Icons.Default.Warning,
                        null,
                        tint = SunsetOrange,
                        modifier = Modifier.size(56.dp)
                    )
                }
            } else {
                // Reemplazamos ImprimirIcono por un Icon nativo de Compose
                Icon(
                    imageVector = Icons.Default.Fingerprint,
                    contentDescription = null,
                    tint = if (intentosFallidos >= 3) SunsetOrange else NeonGreen,
                    modifier = Modifier.size(96.dp)
                )
            }

            Spacer(modifier = Modifier.height(32.dp))

            // Reemplazamos AppTitle
            Text(
                text = "BIENVENIDO",
                fontSize = 28.sp,
                color = TextWhite,
                fontWeight = FontWeight.ExtraBold
            )

            Spacer(modifier = Modifier.height(12.dp))

            // Mensaje según estado del sensor
            if (!tieneBiometrico) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = SunsetOrange.copy(alpha = 0.15f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Warning, null, tint = SunsetOrange,
                            modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "Este dispositivo no tiene sensor biométrico disponible.",
                            color = SunsetOrange,
                            fontSize = 12.sp
                        )
                    }
                }
            } else {
                // Reemplazamos AppSubtitle
                Text(
                    text = "Verifica tu identidad con\ntu huella dactilar para continuar",
                    color = TextGray,
                    fontSize = 14.sp,
                    textAlign = TextAlign.Center
                )
            }

            // Mensaje de intentos fallidos (RNF03)
            if (intentosFallidos in 1..2) {
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = SunsetOrange.copy(alpha = 0.15f)
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        "⚠️ Intento fallido ${intentosFallidos}/3. Asegúrate de usar el dedo registrado.",
                        modifier = Modifier.padding(10.dp),
                        color = SunsetOrange,
                        fontSize = 12.sp,
                        textAlign = TextAlign.Center
                    )
                }
            }

            // Bloqueado después de 3 intentos
            if (bloqueado) {
                Spacer(modifier = Modifier.height(12.dp))
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(
                        containerColor = SunsetOrange.copy(alpha = 0.2f)
                    ),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(Icons.Default.Lock, null, tint = SunsetOrange,
                            modifier = Modifier.size(20.dp))
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            "3 intentos fallidos. Presiona el botón para intentar de nuevo.",
                            color = SunsetOrange,
                            fontSize = 12.sp
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(48.dp))

            // Usamos nuestro componente BotonDeportivo gigante
            BotonDeportivo(
                texto = if (bloqueado) "Reintentar biométrico" else "Iniciar sesión",
                colorFondo = if (bloqueado) SunsetOrange else NeonGreen,
                onClick = {
                    if (!tieneBiometrico) {
                        Toast.makeText(
                            context,
                            "Este dispositivo no tiene sensor biométrico",
                            Toast.LENGTH_LONG
                        ).show()
                        return@BotonDeportivo
                    }
                    if (activity != null) {
                        // Resetear bloqueo al intentar de nuevo
                        bloqueado = false
                        lanzarBiometricoConContador(
                            activity = activity,
                            onExito = { onAutenticacionExitosa() },
                            onFallo = {
                                intentosFallidos++
                                if (intentosFallidos >= 3) {
                                    bloqueado = true
                                    Toast.makeText(
                                        context,
                                        "3 intentos fallidos. La app sigue activa.",
                                        Toast.LENGTH_LONG
                                    ).show()
                                }
                            },
                            onError = { msg ->
                                // Error del sistema biométrico (cancelación, no disponible)
                                if (msg.isNotEmpty()) {
                                    Toast.makeText(context, msg, Toast.LENGTH_SHORT).show()
                                }
                            }
                        )
                    } else {
                        Toast.makeText(context, "No se pudo obtener la actividad", Toast.LENGTH_SHORT).show()
                    }
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Tus datos están protegidos y cifrados",
                fontSize = 12.sp,
                color = TextGray,
                textAlign = TextAlign.Center
            )
        }
    }
}

// ── Biométrico con manejo de intentos ────────────────────────
fun lanzarBiometricoConContador(
    activity: FragmentActivity,
    onExito: () -> Unit,
    onFallo: () -> Unit,
    onError: (String) -> Unit
) {
    val executor = ContextCompat.getMainExecutor(activity)
    val biometricPrompt = BiometricPrompt(
        activity, executor,
        object : BiometricPrompt.AuthenticationCallback() {
            override fun onAuthenticationSucceeded(result: BiometricPrompt.AuthenticationResult) {
                super.onAuthenticationSucceeded(result)
                onExito()
            }
            override fun onAuthenticationFailed() {
                super.onAuthenticationFailed()
                // Huella leída pero no reconocida
                onFallo()
            }
            override fun onAuthenticationError(errorCode: Int, errString: CharSequence) {
                super.onAuthenticationError(errorCode, errString)
                // Solo mostrar mensaje para errores reales, no cancelación del usuario
                val msg = when (errorCode) {
                    BiometricPrompt.ERROR_CANCELED,
                    BiometricPrompt.ERROR_USER_CANCELED,
                    BiometricPrompt.ERROR_NEGATIVE_BUTTON -> ""
                    BiometricPrompt.ERROR_HW_NOT_PRESENT,
                    BiometricPrompt.ERROR_HW_UNAVAILABLE -> "Sensor biométrico no disponible"
                    BiometricPrompt.ERROR_NO_BIOMETRICS  -> "No hay huellas registradas en este dispositivo"
                    BiometricPrompt.ERROR_LOCKOUT        -> "Demasiados intentos. Espera un momento."
                    BiometricPrompt.ERROR_LOCKOUT_PERMANENT -> "Sensor bloqueado. Desbloquea con PIN."
                    else -> "Error biométrico: $errString"
                }
                onError(msg)
            }
        }
    )

    val promptInfo = BiometricPrompt.PromptInfo.Builder()
        .setTitle("Autenticación Biométrica")
        .setSubtitle("Usa tu huella para iniciar sesión")
        .setNegativeButtonText("Cancelar")
        .build()

    biometricPrompt.authenticate(promptInfo)
}

// Mantener función original para compatibilidad
fun lanzarBiometrico(
    activity: FragmentActivity,
    autenticacionExitosa: () -> Unit
) {
    lanzarBiometricoConContador(
        activity = activity,
        onExito = autenticacionExitosa,
        onFallo = {},
        onError = {}
    )
}