package com.irvansutresna.portfolio.data

import com.irvansutresna.portfolio.data.model.Portfolio
import com.irvansutresna.portfolio.data.model.Project
import com.irvansutresna.portfolio.data.model.ProjectCategory
import com.irvansutresna.portfolio.data.model.SkillCategory
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Sumber data tunggal untuk seluruh layar.
 *
 * Saat ini datanya statis dari [PortfolioData], tetapi antarmukanya sudah
 * berbentuk suspend/flow sehingga mudah diganti dengan API atau Room nanti
 * tanpa mengubah UI sama sekali.
 */
interface PortfolioRepository {
    fun observePortfolio(): Flow<Portfolio>
    suspend fun getPortfolio(): Portfolio
    suspend fun getProjects(category: ProjectCategory? = null): List<Project>
    suspend fun getSkillCategories(): List<SkillCategory>
}

@Singleton
class DefaultPortfolioRepository @Inject constructor() : PortfolioRepository {

    private val portfolioFlow: MutableStateFlow<Portfolio> =
        MutableStateFlow(PortfolioData.portfolio)

    override fun observePortfolio(): Flow<Portfolio> = portfolioFlow.asStateFlow()

    override suspend fun getPortfolio(): Portfolio = portfolioFlow.value

    override suspend fun getProjects(category: ProjectCategory?): List<Project> =
        portfolioFlow.value.projects.filter { category == null || it.category == category }

    override suspend fun getSkillCategories(): List<SkillCategory> =
        portfolioFlow.value.skillCategories

    /** Helper untuk UI: cari proyek berdasarkan nama. */
    suspend fun findProject(name: String): Project? =
        portfolioFlow.value.projects.firstOrNull { it.name.equals(name, ignoreCase = true) }
}

/** Extension ringan untuk memfilter flow proyek per kategori. */
fun Flow<Portfolio>.projectsIn(category: ProjectCategory?): Flow<List<Project>> =
    map { portfolio ->
        portfolio.projects.filter { category == null || it.category == category }
    }
