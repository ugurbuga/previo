package com.ugurbuga.previo.runtime

import dalvik.system.DexFile

private var isRegistryLoaded = false

actual fun loadGeneratedRegistry() {
    if (isRegistryLoaded) return
    isRegistryLoaded = true

    // 1. Try legacy class name
    tryLoadRegistryClass("com.ugurbuga.previo.runtime.GeneratedPreviewRegistry")

    // 2. Android DEX Scanning for all GeneratedPreviewRegistry_* and PrevioRegistry_* classes across all multi-module AARs
    try {
        val context = getApplicationContext()
        if (context != null) {
            val packageCodePath = context.packageCodePath
            val dexFile = DexFile(packageCodePath)
            val entries = dexFile.entries()
            while (entries.hasMoreElements()) {
                val className = entries.nextElement()
                if (className.startsWith("com.ugurbuga.previo.runtime.GeneratedPreviewRegistry") ||
                    className.startsWith("com.ugurbuga.previo.runtime.PrevioRegistry_")) {
                    tryLoadRegistryClass(className)
                }
            }
        }
    } catch (_: Throwable) {
        // Fallback
    }

    // 3. Discover all multi-module registries via META-INF/previo/registries.txt
    try {
        val classLoader = PrevioRegistry::class.java.classLoader
            ?: Thread.currentThread().contextClassLoader
        if (classLoader != null) {
            val resources = classLoader.getResources("META-INF/previo/registries.txt")
            while (resources.hasMoreElements()) {
                val url = resources.nextElement()
                val lines = url.readText().lines()
                for (line in lines) {
                    val trimmed = line.trim()
                    if (trimmed.isNotBlank()) {
                        tryLoadRegistryClass(trimmed)
                    }
                }
            }
        }
    } catch (_: Throwable) {
        // Ignore
    }
}

private fun getApplicationContext(): android.content.Context? {
    return try {
        val activityThreadClass = Class.forName("android.app.ActivityThread")
        val currentApplicationMethod = activityThreadClass.getMethod("currentApplication")
        currentApplicationMethod.invoke(null) as? android.content.Context
    } catch (_: Throwable) {
        null
    }
}

private fun tryLoadRegistryClass(className: String) {
    try {
        val clazz = Class.forName(className)
        clazz.getDeclaredMethod("touch").invoke(null)
    } catch (_: Throwable) {
        // Ignore if class not found
    }
}
