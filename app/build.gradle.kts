
plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.android)
    alias(libs.plugins.compose.compiler)
}

android {
    namespace = "com.example.firstapp"
    compileSdk = 34 // Considera usar la última estable (34) si la 36 da problemas.
    // Si quieres seguir con 36, está bien, pero si los problemas persisten, prueba con 34.

    defaultConfig {
        applicationId = "com.example.firstapp"
        minSdk = 24
        targetSdk = 34 // Debería coincidir con compileSdk o ser la última estable.
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }

    compileOptions {
        // Para Compose con versiones más recientes del compilador, se recomienda Java 17 o superior.
        // Si tu kotlinCompilerExtensionVersion es ~1.5.x, Java 11 puede estar bien, pero Java 17 es más seguro.
        // Si usas una versión del compilador de Compose como 1.5.10+ y Kotlin 1.9.22+, considera Java 17 o 19.
        sourceCompatibility = JavaVersion.VERSION_1_8 // O JavaVersion.VERSION_11 o JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_1_8 // O JavaVersion.VERSION_11 o JavaVersion.VERSION_17
    }

    kotlinOptions {
        // El jvmTarget debe ser compatible con tu source/targetCompatibility y
        // con los requisitos de la versión del compilador de Compose.
        // Para kotlinCompilerExtensionVersion = "1.5.8" (compatible con Kotlin 1.9.22),
        // jvmTarget = "1.8" es lo común, pero si usas Java 17 arriba, puedes poner "17".
        // La documentación de compose.compiler 1.5.15 sugiere "19" [1].
        // Si usas una versión como 1.5.8, "1.8" o "11" es más seguro.
        // Vamos a probar con "1.8" o "11" para empezar, ya que tienes Java 11 arriba.
        jvmTarget = "11" // O "1.8". Si cambias compileOptions a Java 17, pon "17" aquí.
        // **Importante:** La tabla de compatibilidad es la guía principal.
    }

    // --- IMPORTANTE: AÑADIR ESTO PARA COMPOSE ---
    buildFeatures {
        compose = true
    }

    composeOptions {
        // Esta versión DEBE ser compatible con tu versión de Kotlin.
        // Ejemplo: Si usas Kotlin 1.9.22, usa "1.5.8".
        // Consulta: https://developer.android.com/jetpack/androidx/releases/compose-kotlin
        // Si no estás seguro de tu versión de Kotlin, búscala en tu build.gradle a nivel de proyecto
        // o en el archivo libs.versions.toml si "libs.plugins.kotlin.android" viene de ahí.
        kotlinCompilerExtensionVersion = "1.5.8" // ¡AJUSTA ESTO A TU VERSIÓN DE KOTLIN!
        // Por ejemplo, para Kotlin 1.9.0 -> Compose Compiler 1.5.2
        // Para Kotlin 1.9.10 -> Compose Compiler 1.5.3
        // Para Kotlin 1.9.20/1.9.21 -> Compose Compiler 1.5.4
        // Para Kotlin 1.9.22 -> Compose Compiler 1.5.8
        // Para Kotlin 2.0.0 -> Compose Compiler 1.5.15
        // Si usas compose.compiler 1.5.0 como tus dependencias,
        // necesitarías una versión de Kotlin más antigua (ej. 1.8.20)
        // y la extension version "1.4.6"
    }
    // --- FIN DE LA SECCIÓN DE COMPOSE ---

    packagingOptions { // Necesario para Compose
        resources {
            excludes += "/META-INF/{AL2.0,LGPL2.1}"
        }
    }
}

dependencies {
    // --- USA LA COMPOSE BOM (Bill of Materials) ---
    // Esto asegura que todas tus dependencias de Compose sean compatibles entre sí.
    // Elige una versión de BoM compatible con tu kotlinCompilerExtensionVersion y tus librerías.
    // Por ejemplo, BoM 2023.10.01 es una buena opción general reciente que funciona con extensiones 1.5.x
    // O puedes usar una más reciente como 2024.05.00 si tu kotlinCompilerExtensionVersion lo soporta.
    // Para las versiones de Compose 1.5.0 que tienes, BoM "2023.08.00" podría ser adecuada.
    val composeBomVersion = "2023.08.00" // O una más reciente si actualizas kotlinCompilerExtensionVersion
    implementation(platform("androidx.compose:compose-bom:$composeBomVersion"))
    // Ahora no necesitas especificar versiones para cada artefacto de Compose individualmente
    implementation("androidx.compose.ui:ui")
    implementation("androidx.compose.material3:material3") // BoM se encargará de la versión de material3
    implementation("androidx.compose.ui:ui-tooling-preview")
    debugImplementation("androidx.compose.ui:ui-tooling")
    debugImplementation("androidx.compose.ui:ui-test-manifest")
    // --- FIN DE LAS DEPENDENCIAS DE COMPOSE CON BOM ---

    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.appcompat) // Si no usas vistas XML y solo Compose, esto podría no ser necesario
    implementation(libs.material)         // Esta es la librería Material Design para Vistas XML, no para Compose.
    // Ya tienes material3 para Compose. Si solo usas Compose, puedes quitar esta.
    implementation("androidx.navigation:navigation-compose:2.7.7") // Actualiza a la última versión estable

    testImplementation(libs.junit)
    androidTestImplementation(libs.androidx.junit)
    androidTestImplementation(libs.androidx.espresso.core)
    androidTestImplementation(platform("androidx.compose:compose-bom:$composeBomVersion")) // Para tests de UI con Compose
    androidTestImplementation("androidx.compose.ui:ui-test-junit4") // Para tests de UI con Compose
}
