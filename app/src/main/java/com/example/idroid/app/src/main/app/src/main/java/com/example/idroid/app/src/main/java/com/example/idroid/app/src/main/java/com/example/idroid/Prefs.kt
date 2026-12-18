package com.example.idroid

import android.content.Context

object Prefs {
    private const val FILE = "idroid_prefs"
    private const val KEY_DOCK = "dock_packages"

    private val DEFAULT_DOCK = listOf(
        "com.android.dialer",
        "com.android.messaging",
        "com.android.chrome",
        "com.android.settings"
    )

    fun getDock(context: Context): List<String> {
        val sp = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
        val saved = sp.getStringSet(KEY_DOCK, null)
        return saved?.toList() ?: DEFAULT_DOCK
    }

    fun setDock(context: Context, packages: List<String>) {
        context.getSharedPreferences(FILE, Context.MODE_PRIVATE)
            .edit()
            .putStringSet(KEY_DOCK, packages.toSet())
            .apply()
    }
}
