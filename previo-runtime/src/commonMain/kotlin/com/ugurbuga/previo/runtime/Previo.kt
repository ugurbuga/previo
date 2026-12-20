package com.ugurbuga.previo.runtime

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

object Previo {
    private val _isPrevioOpen = MutableStateFlow(false)
    val isPrevioOpen: StateFlow<Boolean> = _isPrevioOpen.asStateFlow()

    fun launch() {
        loadGeneratedRegistry()
        _isPrevioOpen.value = true
    }

    fun dismiss() {
        _isPrevioOpen.value = false
    }

    internal fun setOpen(open: Boolean) {
        _isPrevioOpen.value = open
    }
}
