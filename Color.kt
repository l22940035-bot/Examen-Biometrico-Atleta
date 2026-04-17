package com.example.biometrico.components

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.biometrico.ui.theme.*

@Composable
fun BotonDeportivo(
    texto: String,
    onClick: () -> Unit,
    colorFondo: Color = NeonGreen, // Por defecto será verde neón
    colorTexto: Color = DarkBackground
) {
    Button(
        onClick = onClick,
        shape = RoundedCornerShape(16.dp), // Bordes redondeados modernos
        colors = ButtonDefaults.buttonColors(containerColor = colorFondo),
        modifier = Modifier
            .fillMaxWidth() // Ocupa todo lo ancho de la pantalla
            .height(85.dp) // ¡Botón EXTRA GRANDE para manos fatigadas!
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = texto.uppercase(), // Texto siempre en mayúsculas
            fontSize = 22.sp, // Texto grande y fácil de leer
            color = colorTexto,
            fontWeight = FontWeight.ExtraBold
        )
    }
}