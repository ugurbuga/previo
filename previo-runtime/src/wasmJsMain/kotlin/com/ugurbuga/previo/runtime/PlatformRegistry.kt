package com.ugurbuga.previo.runtime

import kotlin.js.ExperimentalJsExport

@OptIn(ExperimentalJsExport::class, kotlin.js.ExperimentalWasmJsInterop::class)
private fun callWasmInit(): Unit = js("{ if (typeof initPrevioWasmRegistry === 'function') { initPrevioWasmRegistry(); } else if (typeof globalThis !== 'undefined' && typeof globalThis.initPrevioWasmRegistry === 'function') { globalThis.initPrevioWasmRegistry(); } else if (typeof window !== 'undefined' && typeof window.initPrevioWasmRegistry === 'function') { window.initPrevioWasmRegistry(); } }")

actual fun loadGeneratedRegistry() {
    try {
        callWasmInit()
    } catch (_: Throwable) {
        // Ignore
    }
}
