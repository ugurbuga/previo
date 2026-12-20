package com.ugurbuga.previo.runtime

import androidx.compose.runtime.mutableStateListOf

object PrevioRegistry {
    private val _previews = mutableStateListOf<PreviewEntry>()
    private val _initializerCallbacks = mutableSetOf<() -> Unit>()

    val previews: List<PreviewEntry>
        get() {
            loadGeneratedRegistry()
            _initializerCallbacks.forEach { callback ->
                runCatching { callback() }
            }
            return _previews
        }

    fun addInitializer(callback: () -> Unit): Boolean {
        _initializerCallbacks.add(callback)
        return true
    }

    fun register(entries: List<PreviewEntry>) {
        for (entry in entries) {
            if (_previews.none { it.id == entry.id }) {
                _previews.add(entry)
            }
        }
    }
}
