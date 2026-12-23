import java.io.File

plugins {
    `java-library`
}

repositories {
    mavenCentral()
    google()
    maven { url = uri("https://api.xposed.info/") }
}

// ONNX Runtime is an AAR on Maven. Extract its classes.jar for compilation;
// Android packaging should consume com.microsoft.onnxruntime:onnxruntime-android
// (version 1.16.3) so the native onnxruntime4j_jni library is bundled too.
val onnxAar by configurations.creating
val extractOnnx by tasks.registering(Copy::class) {
    from(onnxAar.map { zipTree(it) }) {
        include("classes.jar")
        rename { "onnxruntime-classes.jar" }
    }
    into(layout.buildDirectory.dir("lib"))
}

dependencies {
    // Xposed API is compile-only; the module is loaded into the host's Xposed runtime.
    compileOnly("de.robv.android.xposed:api:82")
    // Recovered 5.0 sources no longer vendor ai.onnxruntime.* classes.
    onnxAar("com.microsoft.onnxruntime:onnxruntime-android:1.16.3@aar")
    compileOnly(files(layout.buildDirectory.file("lib/onnxruntime-classes.jar"))) {
        builtBy(extractOnnx)
    }
}

// Optional Android SDK platform jar for android.* / android.* compile-time types.
fun findAndroidJar(): File? {
    System.getenv("ANDROID_JAR")?.let { val f = File(it); if (f.isFile) return f }
    val sdk = System.getenv("ANDROID_HOME")
        ?: System.getenv("ANDROID_SDK_ROOT")
        ?: File(System.getProperty("user.home"), "Android/Sdk").absolutePath
    val platforms = File(sdk, "platforms")
    if (platforms.isDirectory) {
        return platforms.listFiles()
            ?.filter { it.isDirectory && it.name.startsWith("android-") }
            ?.sortedByDescending { it.name.removePrefix("android-").toIntOrNull() ?: 0 }
            ?.firstOrNull()
            ?.let { File(it, "android.jar") }
            ?.takeIf { it.isFile }
    }
    return null
}
findAndroidJar()?.let { jar ->
    dependencies { compileOnly(files(jar)) }
}

java {
    sourceCompatibility = JavaVersion.VERSION_17
    targetCompatibility = JavaVersion.VERSION_17
}

sourceSets {
    main {
        java {
            setSrcDirs(listOf("src"))
            exclude("assets/**")
            exclude("proprietary/**")
            exclude("res/**")
        }
    }
}
