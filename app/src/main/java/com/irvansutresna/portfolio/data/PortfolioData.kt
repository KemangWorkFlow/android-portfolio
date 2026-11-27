package com.irvansutresna.portfolio.data

import com.irvansutresna.portfolio.data.model.Certification
import com.irvansutresna.portfolio.data.model.DeveloperProfile
import com.irvansutresna.portfolio.data.model.Education
import com.irvansutresna.portfolio.data.model.Portfolio
import com.irvansutresna.portfolio.data.model.Project
import com.irvansutresna.portfolio.data.model.ProjectCategory
import com.irvansutresna.portfolio.data.model.ProjectLink
import com.irvansutresna.portfolio.data.model.Skill
import com.irvansutresna.portfolio.data.model.SkillCategory
import com.irvansutresna.portfolio.data.model.SocialLink
import com.irvansutresna.portfolio.data.model.StatHighlight
import com.irvansutresna.portfolio.data.model.WorkExperience

/**
 * SATU-SATUNYA file yang perlu kamu edit untuk mengubah isi portfolio.
 *
 * Ganti nilai-nilai di bawah dengan data milikmu. Struktur dan UI tidak perlu
 * disentuh — semua layar membaca dari objek [portfolio] ini.
 */
object PortfolioData {

    val profile = DeveloperProfile(
        fullName = "Irvan Sutresna",
        role = "Senior Mobile Developer",
        tagline = "Mobile engineer yang membangun produk Android yang rapi, cepat, dan efektif.",
        summary = """
            Saya adalah mobile developer dengan pengalaman lebih dari 6 tahun membangun aplikasi
            Android untuk berbagai skala produk dari MVP sampai aplikasi dengan ratusan ribu pengguna aktif.

            Fokus saya pada arsitektur yang bersih, performance yang terukur, dan developer experience
            yang membuat tim bisa bergerak cepat. Saya nyaman bekerja di lapisan yang paling kompleks —
            integrasi API, offline-first, custom view, dan optimasi startup time.
        """.trimIndent(),
        location = "Bandung, Jawa Barat, Indonesia",
        yearsOfExperience = 6,
        email = "irvan.sutresna@example.com",
        phone = "+62 812-3456-7890",
        availability = "Terbuka untuk peluang baru",
    )

    val stats = listOf(
        StatHighlight(value = "6+", label = "Tahun Pengalaman"),
        StatHighlight(value = "30+", label = "Project Selesai"),
        StatHighlight(value = "15+", label = "App di Production"),
        StatHighlight(value = "8", label = "Million+ Install"),
    )

    val skillCategories = listOf(
        SkillCategory(
            title = "Bahasa & Arsitektur",
            skills = listOf(
                Skill("Kotlin", level = 95, yearsUsed = 6),
                Skill("Java", level = 88, yearsUsed = 6),
                Skill("Clean Architecture", level = 92, yearsUsed = 5),
                Skill("MVVM / MVI", level = 90, yearsUsed = 6),
                Skill("Domain-Driven Design", level = 80, yearsUsed = 3),
                Skill("Coroutines & Flow", level = 95, yearsUsed = 6),
            ),
        ),
        SkillCategory(
            title = "UI & Compose",
            skills = listOf(
                Skill("Jetpack Compose", level = 93, yearsUsed = 4),
                Skill("Material 3 / Design System", level = 88, yearsUsed = 3),
                Skill("XML Layout (Legacy)", level = 90, yearsUsed = 6),
                Skill("Motion & Animation", level = 82, yearsUsed = 3),
                Skill("Accessibility (TalkBack)", level = 78, yearsUsed = 2),
            ),
        ),
        SkillCategory(
            title = "Networking & Data",
            skills = listOf(
                Skill("Retrofit + OkHttp", level = 92, yearsUsed = 6),
                Skill("kotlinx.serialization", level = 86, yearsUsed = 3),
                Skill("Room", level = 88, yearsUsed = 5),
                Skill("DataStore", level = 85, yearsUsed = 3),
                Skill("GraphQL", level = 75, yearsUsed = 2),
                Skill("Realtime (WebSocket)", level = 80, yearsUsed = 3),
            ),
        ),
        SkillCategory(
            title = "Tooling & Quality",
            skills = listOf(
                Skill("Gradle (KTS)", level = 90, yearsUsed = 5),
                Skill("CI/CD (GitHub Actions)", level = 87, yearsUsed = 4),
                Skill("Unit & UI Testing", level = 85, yearsUsed = 4),
                Skill("KSP / Annotation Processing", level = 82, yearsUsed = 3),
                Skill("Performance Profiling", level = 84, yearsUsed = 4),
                Skill("Firebase / Crashlytics", level = 89, yearsUsed = 5),
            ),
        ),
    )

    val experiences = listOf(
        WorkExperience(
            company = "Nusantara Digital Labs",
            position = "Senior Android Engineer",
            period = "2023 — Sekarang",
            location = "Bandung, Indonesia",
            employmentType = "Full-time",
            highlights = listOf(
                "Memimpin arsitektur untuk 3 aplikasi Android dengan total 2 juta+ MAU.",
                "Menurunkan cold start time sebesar 42% lewat lazy initialization dan Baseline Profiles.",
                "Membangun design system berbasis Compose yang dipakai lintas 5 tim produk.",
                "Memandu 4 mobile engineer lewat code review dan-pairing.",
            ),
            techStack = listOf("Kotlin", "Compose", "Hilt", "KSP", "Room", "Retrofit"),
        ),
        WorkExperience(
            company = "Shopee Indonesia (Vendor Partner)",
            position = "Android Developer",
            period = "2021 — 2023",
            location = "Jakarta, Indonesia",
            employmentType = "Full-time",
            highlights = listOf(
                "Membangun fitur checkout yang repeatable dipakai oleh 8 tim lain.",
                "Migrate codebase dari XML + ViewBinding ke Compose secara bertahap tanpa downtime.",
                "Mengimplementasi offline-first sync untuk katalog dan keranjang belanja.",
                "Menurunkan crash rate dari 1.8% menjadi 0.4% lewat Firebase Crashlytics triage rutin.",
            ),
            techStack = listOf("Kotlin", "Compose", "Coroutines", "Firebase", "WorkManager"),
        ),
        WorkExperience(
            company = "Kotlin Labs Startup",
            position = "Android Developer",
            period = "2020 — 2021",
            location = "Remote",
            employmentType = "Full-time",
            highlights = listOf(
                "Developer pertama tim, membangun 6 aplikasi dari nol sampai production.",
                "Menetapkan CI/CD pipeline Gradle yang memangkas waktu release dari 2 jam menjadi 20 menit.",
                "Menulis internal reusable networking library yang dipakai seluruh tim.",
            ),
            techStack = listOf("Kotlin", "MVVM", "Retrofit", "Dagger", "RxJava"),
        ),
        WorkExperience(
            company = "Freelance / Kontrak",
            position = "Android Developer",
            period = "2018 — 2020",
            location = "Indonesia",
            employmentType = "Freelance",
            highlights = listOf(
                "Menyelesaikan 15+ aplikasi untuk klien dari startup sampai UKM.",
                "Menangani full lifecycle: kebutuhan, desain UI, implementasi, sampai pemeliharaan.",
            ),
            techStack = listOf("Java", "Kotlin", "XML", "SQLite", "Firebase"),
        ),
    )

    val projects = listOf(
        Project(
            name = "Andromeda UI Kit",
            tagline = "Design system Compose untuk tim mobile",
            description = """
                Library UI lengkap dengan 60+ komponen Material 3, theming dinamis, dark mode,
                dan dokumentasi interaktif. Dipakai di 5 aplikasi internal dan 2 produk partner.
            """.trimIndent(),
            role = "Creator & Maintainer",
            techStack = listOf("Kotlin", "Compose", "Gradle KTS", "KSP"),
            highlights = listOf(
                "60+ komponen dengan semantic accessibility built-in",
                "Theme builder DSL untuklymorphism dan dynamic color",
                "Dokumentasi API via Dokka dan sample app",
            ),
            year = "2024",
            category = ProjectCategory.LIBRARY,
            links = listOf(
                ProjectLink("GitHub", "https://github.com/KemangWorkFlow?tab=repositories"),
                ProjectLink("Dokumentasi", "https://github.com/KemangWorkFlow?tab=repositories"),
            ),
        ),
        Project(
            name = "Nexus Finance",
            tagline = "Aplikasi expense tracking dengan offline-first sync",
            description = """
                Aplikasi manajemen keuangan pribadi dengan sinkronisasi dua arah yang aman
                saat koneksi hilang. Arsitektur Clean Architecture dengan layer sync berbasis
                WorkManager dan conflict resolution.
            """.trimIndent(),
            role = "Lead Android Developer",
            techStack = listOf("Kotlin", "Compose", "Room", "WorkManager", "Hilt"),
            highlights = listOf(
                "Sync engine dua arah dengan conflict resolution otomatis",
                "Chart interaktif custom-drawn tanpa library pihak ketiga",
                "Support 3 mata uang dengan konversi real-time",
            ),
            year = "2023",
            category = ProjectCategory.MOBILE,
            links = listOf(
                ProjectLink("Play Store", "https://play.google.com/store/apps/details?id=com.example.nexus"),
            ),
        ),
        Project(
            name = "DevKit CLI",
            tagline = "Tooling generator boilerplate Android",
            description = """
                Command-line tool untuk scaffolding project Android dengan arsitektur Clean
                Architecture, template Compose, CI/CD, dan test setup — dalam satu perintah.
            """.trimIndent(),
            role = "Creator",
            techStack = listOf("Kotlin", "Clikt", "Gradle", "Templates"),
            highlights = listOf(
                "Satu perintah untuk project production-ready",
                "Template multi-variant: Compose, XML, dan modular",
                "Terpasang ribuan kali oleh developer lain",
            ),
            year = "2023",
            category = ProjectCategory.TOOLING,
            links = listOf(
                ProjectLink("GitHub", "https://github.com/KemangWorkFlow?tab=repositories"),
            ),
        ),
        Project(
            name = "Secure Vault",
            tagline = "Password manager dengan enkripsi hardware-backed",
            description = """
                Aplikasi penyimpanan kredensial dengan AES-256-GCM, biometric unlock via
                Keystore hardware-backed, dan zero-knowledge sync antar perangkat.
            """.trimIndent(),
            role = "Android Developer",
            techStack = listOf("Kotlin", "Android Keystore", "BiometricPrompt", "Room"),
            highlights = listOf(
                "Key material disimpan di TEE/StrongBox hardware",
                "Autofill service untuk integrasi password manager",
                "Audit log yang bisa diaudit pengguna sendiri",
            ),
            year = "2022",
            category = ProjectCategory.SYSTEM,
            links = listOf(
                ProjectLink("GitHub", "https://github.com/KemangWorkFlow?tab=repositories"),
            ),
        ),
    )

    val educations = listOf(
        Education(
            institution = "Institut Teknologi Bandung",
            degree = "S1 Teknik Informatika",
            field = "Software Engineering",
            period = "2014 — 2018",
            description = "Fokus pada distributed systems dan mobile computing. Skripsi tentang scheduling algoritma pada Android scheduler.",
        ),
    )

    val certifications = listOf(
        Certification(
            name = "Associate Android Developer",
            issuer = "Google",
            year = "2024",
            credentialId = null,
        ),
        Certification(
            name = "Certified Kubernetes Application Developer (CKAD)",
            issuer = "The Linux Foundation",
            year = "2023",
            credentialId = null,
        ),
        Certification(
            name = "AWS Certified Developer – Associate",
            issuer = "Amazon Web Services",
            year = "2022",
            credentialId = null,
        ),
    )

    val socialLinks = listOf(
        SocialLink("GitHub", "KemangWorkFlow", "https://github.com/KemangWorkFlow"),
        SocialLink("LinkedIn", "irvansutresna", "https://linkedin.com/in/irvansutresna"),
        SocialLink("Instagram", "irvan.sutresna", "https://instagram.com/irvan.sutresna"),
        SocialLink("Email", "irvan.sutresna@example.com", "mailto:irvan.sutresna@example.com"),
    )

    /** Objek tunggal yang dipakai seluruh layer UI. */
    val portfolio: Portfolio = Portfolio(
        profile = profile,
        stats = stats,
        skillCategories = skillCategories,
        experiences = experiences,
        projects = projects,
        educations = educations,
        certifications = certifications,
        socialLinks = socialLinks,
    )
}
