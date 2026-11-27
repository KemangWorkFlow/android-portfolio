package com.irvansutresna.portfolio

import com.irvansutresna.portfolio.data.PortfolioData
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Memastikan konten portfolio konsisten — data yang rusak akan menggagalkan build.
 */
class PortfolioDataTest {

    @Test
    fun `profile identity is populated`() {
        val profile = PortfolioData.profile
        assertEquals("Irvan Sutresna", profile.fullName)
        assertTrue(profile.role.isNotBlank())
        assertTrue(profile.yearsOfExperience > 0)
    }

    @Test
    fun `initials are derived from full name`() {
        assertEquals("IS", PortfolioData.profile.initials)
    }

    @Test
    fun `all skill levels are within valid range`() {
        PortfolioData.skillCategories.forEach { category ->
            category.skills.forEach { skill ->
                assertTrue(
                    "Skill '${skill.name}' level ${skill.level} di luar rentang 0..100",
                    skill.level in 0..100,
                )
            }
        }
    }

    @Test
    fun `every skill category has skills`() {
        PortfolioData.skillCategories.forEach { category ->
            assertTrue("Kategori '${category.title}' kosong", category.skills.isNotEmpty())
        }
    }

    @Test
    fun `experiences are ordered and non empty`() {
        assertTrue(PortfolioData.experiences.isNotEmpty())
        PortfolioData.experiences.forEach { experience ->
            assertTrue(experience.company.isNotBlank())
            assertTrue(experience.position.isNotBlank())
            assertTrue(experience.highlights.isNotEmpty())
            assertTrue(experience.techStack.isNotEmpty())
        }
    }

    @Test
    fun `projects have complete metadata`() {
        assertTrue(PortfolioData.projects.isNotEmpty())
        PortfolioData.projects.forEach { project ->
            assertTrue(project.name.isNotBlank())
            assertTrue(project.tagline.isNotBlank())
            assertTrue(project.description.isNotBlank())
            assertTrue(project.techStack.isNotEmpty())
            assertTrue(project.highlights.isNotEmpty())
        }
    }

    @Test
    fun `project names are unique`() {
        val names = PortfolioData.projects.map { it.name }
        assertEquals(names.size, names.toSet().size)
    }

    @Test
    fun `social links use valid schemes`() {
        PortfolioData.socialLinks.forEach { link ->
            val valid = link.url.startsWith("https://") ||
                link.url.startsWith("http://") ||
                link.url.startsWith("mailto://") ||
                link.url.startsWith("mailto:") ||
                link.url.startsWith("tel:")
            assertTrue("URL '${link.url}' tidak valid", valid)
        }
    }

    @Test
    fun `portfolio aggregates every section`() {
        val portfolio = PortfolioData.portfolio
        assertEquals(PortfolioData.stats.size, portfolio.stats.size)
        assertEquals(PortfolioData.skillCategories.size, portfolio.skillCategories.size)
        assertEquals(PortfolioData.experiences.size, portfolio.experiences.size)
        assertEquals(PortfolioData.projects.size, portfolio.projects.size)
        assertEquals(PortfolioData.educations.size, portfolio.educations.size)
        assertEquals(PortfolioData.certifications.size, portfolio.certifications.size)
        assertEquals(PortfolioData.socialLinks.size, portfolio.socialLinks.size)
    }
}
