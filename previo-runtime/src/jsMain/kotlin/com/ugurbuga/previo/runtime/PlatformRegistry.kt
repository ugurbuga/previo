package com.ugurbuga.previo.runtime

import kotlin.js.ExperimentalJsExport

@OptIn(ExperimentalJsExport::class)
actual fun loadGeneratedRegistry() {
    try {
        js("if (typeof initAppPreviews === 'function') { initAppPreviews(); } else if (typeof globalThis !== 'undefined' && typeof globalThis.initAppPreviews === 'function') { globalThis.initAppPreviews(); } else if (typeof window !== 'undefined' && typeof window.initAppPreviews === 'function') { window.initAppPreviews(); }")
    } catch (_: Throwable) {
        // Ignore
    }
}
