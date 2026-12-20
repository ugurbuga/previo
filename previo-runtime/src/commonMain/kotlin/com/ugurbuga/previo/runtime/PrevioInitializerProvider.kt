package com.ugurbuga.previo.runtime

interface PrevioInitializerProvider {
    fun initialize()
}

object DefaultPrevioInitializer : PrevioInitializerProvider {
    override fun initialize() {}
}

val DefaultPrevioInitializerInstance: PrevioInitializerProvider get() = DefaultPrevioInitializer
