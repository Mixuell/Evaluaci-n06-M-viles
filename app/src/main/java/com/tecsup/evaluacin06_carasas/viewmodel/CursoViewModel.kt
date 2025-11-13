package com.tecsup.evaluacin06_carasas.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.tecsup.evaluacin06_carasas.data.local.CursoEntity
import com.tecsup.evaluacin06_carasas.data.repository.CursoRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CursoViewModel(private val repository: CursoRepository) : ViewModel() {

    private val _cursos = MutableStateFlow<List<CursoEntity>>(emptyList())
    val cursos: StateFlow<List<CursoEntity>> = _cursos

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _message = MutableStateFlow<String?>(null)
    val message: StateFlow<String?> = _message

    init {
        loadCursos()
    }

    private fun loadCursos() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val cursos = repository.getCursosFromLocal()
                _cursos.value = cursos
                if (cursos.isEmpty()) {
                    syncCursos()
                }
            } catch (e: Exception) {
                _message.value = "Error al cargar cursos: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun syncCursos() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                repository.syncCursosFromApi()
                val cursos = repository.getCursosFromLocal()
                _cursos.value = cursos
                _message.value = "✅ Sincronización exitosa: ${cursos.size} cursos actualizados"
            } catch (e: Exception) {
                _message.value = "❌ Error en sincronización: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearMessage() {
        _message.value = null
    }
}