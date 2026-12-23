package com.jb.osintsearch.ui

import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.jb.osintsearch.database.AppDatabase
import com.jb.osintsearch.database.SearchHistory
import com.jb.osintsearch.detector.AutoDetector
import com.jb.osintsearch.model.DetectedEntity
import com.jb.osintsearch.model.FaceResultItem
import com.jb.osintsearch.model.SearchResultItem
import com.jb.osintsearch.search.SearchEngine
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

/** Состояние экрана поиска. */
data class UiState(
    val loading: Boolean = false,
    val entities: List<DetectedEntity> = emptyList(),
    val results: List<SearchResultItem> = emptyList(),
    val faceResults: List<FaceResultItem> = emptyList(),
    val error: String? = null
)

/** ViewModel главного экрана. Наследуем AndroidViewModel, чтобы стандартная фабрика могла передать Application. */
class SearchViewModel(private val app: android.app.Application) : AndroidViewModel(app) {

    private val detector = AutoDetector()
    private val engine = SearchEngine()
    private val db by lazy { AppDatabase.get(app) }

    private val _state = MutableStateFlow(UiState())
    val state: StateFlow<UiState> = _state

    fun search(text: String) {
        if (text.isBlank()) return
        _state.value = UiState(loading = true)
        viewModelScope.launch {
            runCatching {
                val entities = detector.detect(text)
                val results = if (entities.isEmpty()) {
                    // Если сущности не найдены — ищем по всему тексту как по запросу.
                    engine.searchByEntity(text, "Текст")
                } else {
                    entities.flatMap { engine.searchByEntity(it.value, it.type.title) }
                        .distinctBy { it.url + "|" + it.title }
                }
                db.searchHistoryDao().insert(
                    SearchHistory(query = text, entitiesCount = entities.size, resultsCount = results.size)
                )
                _state.value = UiState(loading = false, entities = entities, results = results)
            }.onFailure { e ->
                _state.value = UiState(error = e.localizedMessage ?: "Ошибка поиска")
            }
        }
    }
}