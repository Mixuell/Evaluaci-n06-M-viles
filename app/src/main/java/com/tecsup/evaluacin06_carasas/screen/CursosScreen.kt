package com.tecsup.evaluacin06_carasas.screen

import androidx.compose.animation.*
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tecsup.evaluacin06_carasas.data.local.CursoEntity
import com.tecsup.evaluacin06_carasas.viewmodel.CursoViewModel
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CursosScreen(viewModel: CursoViewModel) {
    val cursos by viewModel.cursos.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val message by viewModel.message.collectAsState()

    var showMessage by remember { mutableStateOf(false) }

    LaunchedEffect(message) {
        if (message != null) {
            showMessage = true
            delay(3000)
            showMessage = false
            viewModel.clearMessage()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(0xFFE3F2FD),
                        Color(0xFFF5F9FC)
                    )
                )
            )
    ) {
        Column(modifier = Modifier.fillMaxSize()) {

            // 🔵 ENCABEZADO CON ESTADÍSTICAS ARRIBA
            TopAppBar(
                title = {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Información principal
                        Column {
                            Text(
                                text = "Cursos TECSUP",
                                fontSize = 22.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color.White
                            )
                            Text(
                                text = "${cursos.size} cursos disponibles",
                                fontSize = 14.sp,
                                color = Color.White.copy(alpha = 0.9f)
                            )
                        }

                        // Estadísticas compactas al costado
                        if (cursos.isNotEmpty()) {
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                MiniStat(icon = "⭐", label = "Créditos", value = "${cursos.sumOf { it.creditos }}")
                                MiniStat(icon = "🎓", label = "Ciclos", value = "${cursos.map { it.ciclo }.distinct().size}")
                            }
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1E88E5)
                ),
                modifier = Modifier.shadow(8.dp)
            )

            // Contenido
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .weight(1f)
            ) {
                when {
                    isLoading -> LoadingIndicator()
                    cursos.isEmpty() -> EmptyState(onSync = { viewModel.syncCursos() })
                    else -> CursosList(cursos = cursos)
                }
            }

            // Botón inferior
            SyncButton(
                onClick = { viewModel.syncCursos() },
                isLoading = isLoading
            )
        }

        // Mensaje flotante
        AnimatedVisibility(
            visible = showMessage && message != null,
            enter = slideInVertically(
                initialOffsetY = { -it },
                animationSpec = spring(
                    dampingRatio = Spring.DampingRatioMediumBouncy,
                    stiffness = Spring.StiffnessLow
                )
            ),
            exit = slideOutVertically(
                targetOffsetY = { -it },
                animationSpec = tween(300)
            ),
            modifier = Modifier.align(Alignment.TopCenter)
        ) {
            MessageCard(message = message ?: "")
        }
    }
}

@Composable
private fun MiniStat(icon: String, label: String, value: String) {
    Surface(
        color = Color.White.copy(alpha = 0.15f),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            Text(text = icon, fontSize = 14.sp)
            Spacer(modifier = Modifier.width(4.dp))
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = value,
                    color = Color.White,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = label,
                    color = Color.White.copy(alpha = 0.9f),
                    fontSize = 11.sp
                )
            }
        }
    }
}

@Composable
private fun CursosList(cursos: List<CursoEntity>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(cursos, key = { it.id }) { curso ->
            CursoCard(curso = curso)
        }
    }
}

@Composable
private fun CursoCard(curso: CursoEntity) {
    var visible by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) { visible = true }

    //  Asignar ícono según el nombre del curso
    val cursoIcon = when {
        curso.nombre.contains("Móvil", ignoreCase = true) -> "📱"
        curso.nombre.contains("Base de Datos", ignoreCase = true) -> "🗄️"
        curso.nombre.contains("Web", ignoreCase = true) -> "🌐"
        curso.nombre.contains("Inteligencia", ignoreCase = true) -> "🤖"
        curso.nombre.contains("Red", ignoreCase = true) -> "📡"
        curso.nombre.contains("Empresariales", ignoreCase = true) -> "🏢"
        curso.nombre.contains("Algoritmo", ignoreCase = true) -> "⚙️"
        curso.nombre.contains("Construcción", ignoreCase = true) ||
                curso.nombre.contains("Software", ignoreCase = true) -> "🧩"
        else -> "📘"
    }

    AnimatedVisibility(
        visible = visible,
        enter = fadeIn(tween(300)) + expandVertically(tween(300))
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .shadow(4.dp, RoundedCornerShape(16.dp)),
            shape = RoundedCornerShape(16.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Ícono del curso
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(
                            Brush.linearGradient(
                                colors = listOf(Color(0xFF1E88E5), Color(0xFF42A5F5))
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(text = cursoIcon, fontSize = 28.sp)
                }

                // Información del curso
                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Text(
                        text = curso.nombre,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF1A1C1E)
                    )
                    Text(
                        text = "👨‍🏫 ${curso.docente}",
                        fontSize = 14.sp,
                        color = Color(0xFF5F6368)
                    )
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Chip(text = "${curso.creditos} Créditos", icon = "⭐")
                        Chip(text = "Ciclo ${curso.ciclo}", icon = "🎓")
                    }
                }
            }
        }
    }
}


@Composable
private fun Chip(text: String, icon: String? = null) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = Color(0xFFE3F2FD),
        modifier = Modifier.padding(vertical = 4.dp)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(4.dp),
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 5.dp)
        ) {
            if (icon != null) Text(text = icon, fontSize = 10.sp)
            Text(
                text = text,
                fontSize = 12.sp,
                color = Color(0xFF1E88E5),
                fontWeight = FontWeight.Medium
            )
        }
    }
}

@Composable
private fun SyncButton(onClick: () -> Unit, isLoading: Boolean) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(8.dp),
        color = Color.White
    ) {
        Button(
            onClick = onClick,
            enabled = !isLoading,
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp)
                .height(56.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF1E88E5),
                disabledContainerColor = Color(0xFFBBDEFB)
            )
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(24.dp),
                    color = Color.White,
                    strokeWidth = 3.dp
                )
                Spacer(modifier = Modifier.width(12.dp))
                Text("Sincronizando...", fontSize = 16.sp)
            } else {
                Text("🔄 Sincronizar Cursos", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}

@Composable
private fun LoadingIndicator() {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(16.dp)) {
            CircularProgressIndicator(
                modifier = Modifier.size(48.dp),
                color = Color(0xFF1E88E5),
                strokeWidth = 4.dp
            )
            Text(text = "Cargando cursos...", fontSize = 16.sp, color = Color(0xFF5F6368))
        }
    }
}

@Composable
private fun EmptyState(onSync: () -> Unit) {
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.padding(32.dp)
        ) {
            Text(text = "📚", fontSize = 64.sp)
            Text(
                text = "No hay cursos disponibles",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold,
                color = Color(0xFF1A1C1E)
            )
            Text(
                text = "Sincroniza para cargar los cursos desde el servidor",
                fontSize = 14.sp,
                color = Color(0xFF5F6368)
            )
            Spacer(modifier = Modifier.height(8.dp))
            Button(
                onClick = onSync,
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E88E5)),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Sincronizar Ahora")
            }
        }
    }
}

@Composable
private fun MessageCard(message: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
            .shadow(8.dp, RoundedCornerShape(16.dp)),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (message.contains("✅")) Color(0xFF4CAF50) else Color(0xFFFF5252)
        )
    ) {
        Text(
            text = message,
            color = Color.White,
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            modifier = Modifier.padding(16.dp)
        )
    }
}
