package com.tecsup.evaluacin06_carasas

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.*
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.tecsup.evaluacin06_carasas.data.local.CursoDatabase
import com.tecsup.evaluacin06_carasas.data.remote.CursoApiService
import com.tecsup.evaluacin06_carasas.data.repository.CursoRepository
import com.tecsup.evaluacin06_carasas.screen.CursosScreen
import com.tecsup.evaluacin06_carasas.screen.SplashScreen
import com.tecsup.evaluacin06_carasas.ui.theme.CursosTecSupTheme
import com.tecsup.evaluacin06_carasas.viewmodel.CursoViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val database = CursoDatabase.getDatabase(applicationContext)
        val apiService = CursoApiService.create()
        val repository = CursoRepository(database.cursoDao(), apiService)

        setContent {
            CursosTecSupTheme {
                var showSplash by remember { mutableStateOf(true) }

                if (showSplash) {
                    SplashScreen(
                        onNavigateToCursos = { showSplash = false }
                    )
                } else {
                    val viewModel: CursoViewModel = viewModel(
                        factory = object : ViewModelProvider.Factory {
                            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                                @Suppress("UNCHECKED_CAST")
                                return CursoViewModel(repository) as T
                            }
                        }
                    )
                    CursosScreen(viewModel)
                }
            }
        }
    }
}