# Irvan Sutresna — Portfolio Android App

Aplikasi portfolio pribadi untuk **Irvan Sutresna**, Senior Mobile Developer.
Dibangun dengan Kotlin modern + Jetpack Compose, Material 3, Hilt, dan Navigation Compose.

## Fitur

- **Beranda** — hero profil, statistik karier, ringkasan skills, proyek unggulan
- **Skills** — skill per kategori dengan proficiency bar animasi
- **Karir** — timeline vertikal riwayat kerja beserta highlight dan tech stack
- **Proyek** — filter kategori + kartu proyek
- **Profil** — biodata, kontak (email/telepon), media sosial, pendidikan, sertifikasi

Plus: Material 3 dynamic color (Android 12+), dark/light mode otomatis,
animated navigation transitions, dan responsive bottom navigation.

## Cara mengubah isi portfolio

Semua konten ada di **satu file**:

```
app/src/main/java/com/irvansutresna/portfolio/data/PortfolioData.kt
```

Ubah nilai di object `PortfolioData` — UI dan layer lain otomatis mengikuti.
Tidak perlu menyentuh screen, model, atau repository.

Data statis ini sengaja dipisah lewat `PortfolioRepository` (interface +
`DefaultPortfolioRepository`) supaya kalau nanti mau disambungkan ke API atau
Room, cukup ganti implementasi repository tanpa mengubah UI.

## Stack

| Layer | Teknologi |
|---|---|
| Bahasa | Kotlin 2.3.21 |
| UI | Jetpack Compose (BOM 2026.06.01) + Material 3 |
| DI | Hilt 2.58 (KSP) |
| Navigasi | Navigation Compose |
| Serialization | kotlinx.serialization |
| Async | Coroutines & Flow |
| Build | AGP 8.13.2, Gradle 8.13, Kotlin DSL |
| Min SDK | 26 (Android 8.0) · Target SDK 36 · Compile SDK 36 |

## Struktur

```
app/src/main/java/com/irvansutresna/portfolio/
├── MainActivity.kt                 # Entry point + @AndroidEntryPoint
├── PortfolioApplication.kt         # @HiltAndroidApp
├── data/
│   ├── PortfolioData.kt            # ← EDIT FILE INI untuk ganti konten
│   ├── PortfolioRepository.kt      # Interface + implementasi (ganti ke API/Room nanti)
│   └── model/Models.kt             # Domain model (@Serializable)
├── di/RepositoryModule.kt          # Hilt binding
└── ui/
    ├── PortfolioApp.kt             # Scaffold + NavHost
    ├── PortfolioViewModel.kt       # State diekspos via StateFlow
    ├── PortfolioBottomBar.kt       # Bottom navigation
    ├── ExternalLinkHandler.kt      # Intent handler (mailto/tel/https)
    ├── components/                 # Komponen reusable
    ├── navigation/Destinations.kt  # Definisi rute
    ├── screens/{home,skills,experience,projects,profile}/
    └── theme/                      # Color, Type, Theme (Material 3 + dynamic color)
```

## Build

Toolchain sudah tersedia di `.toolchain/` (JDK 21, Gradle 8.13, Android SDK 36).

Cara tercepat — pakai helper script:

```bash
./build.sh debug     # APK debug
./build.sh test      # unit test
./build.sh release   # APK release (minified + resource shrinking)
./build.sh lint      # lint report
./build.sh all       # debug + test
```

Atau langsung pakai Gradle wrapper:

```bash
export JAVA_HOME=$PWD/.toolchain/jdk21
export ANDROID_HOME=$PWD/.toolchain/sdk
export PATH=$JAVA_HOME/bin:$PATH

./gradlew :app:assembleDebug
./gradlew :app:testDebugUnitTest
./gradlew :app:assembleRelease
```

Output APK:
- `app/build/outputs/apk/debug/app-debug.apk` (~19 MB)
- `app/build/outputs/apk/release/app-release.apk` (~1.2 MB, R8 minified)

### Performa build

`gradle.properties` sudah di-tuning supaya iterasi cepat:

| Setting | Efek |
|---|---|
| `org.gradle.daemon=true` | JVM build di-reuse, tidak start dari nol |
| `org.gradle.configuration-cache=true` | Build script tidak di-evaluasi ulang |
| `org.gradle.parallel=true` | Task independen jalan bersamaan |
| `org.gradle.caching=true` | Hasil task di-cache di disk |
| `org.gradle.vfs.watch=true` | Deteksi perubahan file via FS watch, bukan polling |
| `android.nonFinalResIds=false` | Resource merge incremental jauh lebih cepat |
| `org.gradle.jvmargs=-Xmx4096m` | Heap cukup untuk KSP + R8 paralel |

Hasil terukur di mesin ini:

```
build penuh (perubahan kode)      ~37 detik
rebuild tanpa perubahan            ~2 detik
rebuild setelah 1 file berubah     ~4 detik
```

Tips: **jangan** jalankan `clean` sebelum build — itu membuang seluruh cache dan
membuat build berikutnya mulai dari nol. Gunakan `./gradlew :app:assembleDebug`
langsung, Gradle sudah menangani incremental dengan benar.

### Buka di Android Studio

1. Open folder `android-portfolio` di Android Studio.
2. Point SDK ke `.toolchain/sdk` (Settings → Languages & Frameworks → Android SDK).
3. Pastikan Gradle JDK = 21 (`gradle.properties` sudah diset via `org.gradle.java.home`
   atau set manual di Settings).

## Test

`PortfolioDataTest` memvalidasi kelengkapan dan konsistensi data portfolio:
rentang level skill, kelengkapan field proyek, keunikan nama proyek, dan
validitas scheme URL.

## Catatan release signing

`build.gradle.kts` saat ini memakai debug signing config untuk release supaya
`assembleRelease` langsung menghasilkan APK yang bisa di-install. **Ganti dengan
upload key asli sebelum publish ke Play Store:**

```kotlin
signingConfigs {
    create("release") {
        storeFile = file(System.getenv("KEYSTORE_PATH"))
        storePassword = System.getenv("KEYSTORE_PASSWORD")
        keyAlias = System.getenv("KEY_ALIAS")
        keyPassword = System.getenv("KEY_PASSWORD")
    }
}
```
