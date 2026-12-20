package com.ugurbuga.previo.runtime

import kotlin.js.ExperimentalJsExport

@OptIn(ExperimentalJsExport::class)
private fun callWasmInit(): Unit = js("{ if (typeof initAppPreviews === 'function') { initAppPreviews(); } else if (typeof globalThis !== 'undefined' && typeof globalThis.initAppPreviews === 'function') { globalThis.initAppPreviews(); } else if (typeof window !== 'undefined' && typeof window.initAppPreviews === 'function') { window.initAppPreviews(); } }")

actual fun loadGeneratedRegistry() {
    try {
        callWasmInit()
    } catch (_: Throwable) {
        // Ignore
    }
}
