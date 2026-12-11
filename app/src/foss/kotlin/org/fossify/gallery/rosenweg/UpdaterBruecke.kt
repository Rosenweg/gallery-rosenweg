package org.fossify.gallery.rosenweg

import android.content.Context
import ch.rosenweg4303.updater.RosenwegUpdater

/** APK-Fassung (foss): der Rosenweg Updater ist in der App. Gegenstueck ohne Updater: src/gplay. */
object UpdaterBruecke {
    /** Menue "Nach Updates suchen" auf geteilten Telefonen zeigen */
    const val VORHANDEN = true

    fun jetztPruefen(c: Context) = RosenwegUpdater.jetztPruefen(c)
}
