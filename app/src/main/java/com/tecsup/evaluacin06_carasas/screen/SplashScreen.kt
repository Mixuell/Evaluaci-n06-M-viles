package com.tecsup.evaluacin06_carasas.screen

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tecsup.evaluacin06_carasas.R
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onNavigateToCursos: () -> Unit) {
    var visible by remember { mutableStateOf(false) }
    var logoScale by remember { mutableStateOf(0f) }

    // Animación de entrada
    LaunchedEffect(Unit) {
        delay(200)
        logoScale = 1f
        delay(300)
        visible = true
    }

    val scale by animateFloatAsState(
        targetValue = logoScale,
        animationSpec = spring(
            dampingRatio = Spring.DampingRatioMediumBouncy,
            stiffness = Spring.StiffnessLow
        ),
        label = "logo_scale"
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE3F2FD),  // Celeste muy claro
                        Color(0xFFBBDEFB),  // Celeste claro
                        Color(0xFF90CAF9)   // Celeste medio
                    )
                )
            ),
        contentAlignment = Alignment.Center
    ) {
        // Card contenedor más grande
        Card(
            modifier = Modifier
                .fillMaxWidth(0.9f)
                .fillMaxHeight(0.75f)
                .shadow(24.dp, RoundedCornerShape(32.dp)),
            shape = RoundedCornerShape(32.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxSize()
                    .padding(40.dp)
            ) {
                // Logo TECSUP más grande con animación
                Box(
                    modifier = Modifier
                        .size(220.dp)
                        .scale(scale)
                        .background(
                            Color(0xFFF5F9FC),
                            RoundedCornerShape(24.dp)
                        )
                        .padding(20.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.logotecsup),
                        contentDescription = "Logo TECSUP",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Fit
                    )
                }

                Spacer(modifier = Modifier.height(50.dp))

                // Título con animación
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(animationSpec = tween(600)) +
                            slideInVertically(
                                initialOffsetY = { it / 2 },
                                animationSpec = tween(600)
                            )
                ) {
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Sistema de Cursos",
                            fontSize = 32.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF1E88E5)
                        )
                        Text(
                            text = "Gestión Académica TECSUP",
                            fontSize = 18.sp,
                            color = Color(0xFF5F6368)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(70.dp))

                // Botón Ingresar con animación
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(
                        animationSpec = tween(
                            durationMillis = 800,
                            delayMillis = 300
                        )
                    ) + slideInVertically(
                        initialOffsetY = { it },
                        animationSpec = tween(
                            durationMillis = 800,
                            delayMillis = 300
                        )
                    )
                ) {
                    Button(
                        onClick = onNavigateToCursos,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(64.dp)
                            .shadow(8.dp, RoundedCornerShape(20.dp)),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = Color(0xFF1E88E5)
                        ),
                        shape = RoundedCornerShape(20.dp)
                    ) {
                        Text(
                            text = "INGRESAR",
                            fontSize = 20.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            letterSpacing = 1.5.sp
                        )
                    }
                }

                Spacer(modifier = Modifier.height(30.dp))

                // Versión
                AnimatedVisibility(
                    visible = visible,
                    enter = fadeIn(
                        animationSpec = tween(
                            durationMillis = 1000,
                            delayMillis = 600
                        )
                    )
                ) {
                    Text(
                        text = "Versión 1.0 • 2025",
                        fontSize = 14.sp,
                        color = Color(0xFF9E9E9E)
                    )
                }
            }
        }
    }
}