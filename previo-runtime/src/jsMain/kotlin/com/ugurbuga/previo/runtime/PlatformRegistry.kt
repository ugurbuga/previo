package com.ugurbuga.previo.runtime

import kotlin.js.ExperimentalJsExport

@OptIn(ExperimentalJsExport::class)
actual fun loadGeneratedRegistry() {
    try {
        js("if (typeof initPrevioWasmRegistry === 'function') { initPrevioWasmRegistry(); } else if (typeof globalThis !== 'undefined' && typeof globalThis.initPrevioWasmRegistry === 'function') { globalThis.initPrevioWasmRegistry(); } else if (typeof window !== 'undefined' && typeof window.initPrevioWasmRegistry === 'function') { window.initPrevioWasmRegistry(); }")
    } catch (_: Throwable) {
        // Ignore
    }
}
