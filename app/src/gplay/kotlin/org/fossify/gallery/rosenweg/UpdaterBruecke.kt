package org.fossify.gallery.rosenweg

import android.content.Context

/**
 * Play-Fassung (gplay): ohne Rosenweg Updater, Google Play aktualisiert die App selbst.
 * Gegenstueck mit Updater: src/foss.
 */
object UpdaterBruecke {
    const val VORHANDEN = false

    @Suppress("UNUSED_PARAMETER", "UnusedParameter")
    fun jetztPruefen(c: Context) = Unit
}
