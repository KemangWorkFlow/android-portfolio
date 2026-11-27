package com.irvansutresna.portfolio.data.model

import kotlinx.serialization.Serializable

/**
 * Domain models untuk portfolio.
 *
 * Semua instance dibuat di [com.irvansutresna.portfolio.data.PortfolioData] —
 * ubah isi di sana, bukan di sini.
 */

@Serializable
data class DeveloperProfile(
    val fullName: String,
    val role: String,
    val tagline: String,
    val summary: String,
    val location: String,
    val yearsOfExperience: Int,
    val email: String,
    val phone: String,
    val availability: String,
) {
    /** Inisial untuk avatar, mis. "Irvan Sutresna" -> "IS". */
    val initials: String
        get() = fullName
            .split(' ')
            .filter { it.isNotBlank() }
            .take(2)
            .joinToString("") { it.first().uppercase() }
}

@Serializable
data class SkillCategory(
    val title: String,
    val skills: List<Skill>,
)

@Serializable
data class Skill(
    val name: String,
    val level: Int,
    val yearsUsed: Int,
)

@Serializable
data class WorkExperience(
    val company: String,
    val position: String,
    val period: String,
    val location: String,
    val employmentType: String,
    val highlights: List<String>,
    val techStack: List<String>,
)

@Serializable
data class Project(
    val name: String,
    val tagline: String,
    val description: String,
    val role: String,
    val techStack: List<String>,
    val highlights: List<String>,
    val year: String,
    val category: ProjectCategory,
    val links: List<ProjectLink>,
)

@Serializable
enum class ProjectCategory(val label: String) {
    MOBILE("Mobile App"),
    LIBRARY("Library / SDK"),
    TOOLING("Developer Tooling"),
    SYSTEM("System / Platform"),
}

@Serializable
data class ProjectLink(
    val label: String,
    val url: String,
)

@Serializable
data class Education(
    val institution: String,
    val degree: String,
    val field: String,
    val period: String,
    val description: String,
)

@Serializable
data class Certification(
    val name: String,
    val issuer: String,
    val year: String,
    val credentialId: String?,
)

@Serializable
data class SocialLink(
    val platform: String,
    val handle: String,
    val url: String,
)

@Serializable
data class StatHighlight(
    val value: String,
    val label: String,
)

@Serializable
data class Portfolio(
    val profile: DeveloperProfile,
    val stats: List<StatHighlight>,
    val skillCategories: List<SkillCategory>,
    val experiences: List<WorkExperience>,
    val projects: List<Project>,
    val educations: List<Education>,
    val certifications: List<Certification>,
    val socialLinks: List<SocialLink>,
)
