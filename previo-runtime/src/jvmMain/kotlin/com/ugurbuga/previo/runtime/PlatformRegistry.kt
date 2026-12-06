package com.ugurbuga.previo.runtime

private var isRegistryLoaded = false

actual fun loadGeneratedRegistry() {
    if (isRegistryLoaded) return
    isRegistryLoaded = true

    // 1. Try legacy class name
    tryLoadRegistryClass("com.ugurbuga.previo.runtime.GeneratedPreviewRegistry")

    // 2. Discover all multi-module registries via META-INF/previo/registries.txt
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

private fun tryLoadRegistryClass(className: String) {
    try {
        val clazz = Class.forName(className)
        clazz.getDeclaredMethod("touch").invoke(null)
    } catch (_: Throwable) {
        // Ignore if class not found
    }
}
