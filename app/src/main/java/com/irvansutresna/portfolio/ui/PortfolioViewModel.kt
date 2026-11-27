package com.irvansutresna.portfolio.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.irvansutresna.portfolio.data.PortfolioRepository
import com.irvansutresna.portfolio.data.model.Portfolio
import com.irvansutresna.portfolio.data.model.ProjectCategory
import com.irvansutresna.portfolio.ui.theme.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

/**
 * State tunggal untuk seluruh aplikasi.
 */
sealed interface PortfolioUiState {
    data object Loading : PortfolioUiState
    data class Success(val portfolio: Portfolio) : PortfolioUiState
    data class Error(val message: String) : PortfolioUiState
}

@HiltViewModel
class PortfolioViewModel @Inject constructor(
    repository: PortfolioRepository,
) : ViewModel() {

    val portfolio: StateFlow<PortfolioUiState> = repository.observePortfolio()
        .map<Portfolio, PortfolioUiState> { PortfolioUiState.Success(it) }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = PortfolioUiState.Loading,
        )

    /** Filter kategori proyek aktif; null = semua. */
    private val _selectedCategory = MutableStateFlow<ProjectCategory?>(null)
    val selectedCategory: StateFlow<ProjectCategory?> = _selectedCategory.asStateFlow()

    /** Pilihan mode tema aktif (SYSTEM, LIGHT, DARK). */
    private val _themeMode = MutableStateFlow(ThemeMode.SYSTEM)
    val themeMode: StateFlow<ThemeMode> = _themeMode.asStateFlow()

    fun selectCategory(category: ProjectCategory?) {
        _selectedCategory.value = category
    }

    fun setThemeMode(mode: ThemeMode) {
        _themeMode.value = mode
    }

    fun toggleThemeMode() {
        _themeMode.value = when (_themeMode.value) {
            ThemeMode.SYSTEM -> ThemeMode.DARK
            ThemeMode.DARK -> ThemeMode.LIGHT
            ThemeMode.LIGHT -> ThemeMode.SYSTEM
        }
    }
}
