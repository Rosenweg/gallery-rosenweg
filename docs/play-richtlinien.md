# Rosenweg Gallery und Google Play

Stand: 10.12.2026. Heute gibt es die App nur als APK über Rosenweg /apps. Ab 1.15.3 baut die CI beim
Release zusätzlich ein AAB für Google Play (Flavor `gplay`; Rosenweg/Website `android-release.yml`,
`play: true` in `.github/workflows/release.yml`) und lädt es als Entwurf in die Spur *Interner Test*,
sobald die App (ch.rosenweg4303.gallery) in der Play Console besteht. Vorher endet der Job mit einer Warnung, das
AAB liegt als Artefakt `gallery-rosenweg-play` am Release-Lauf (erster Upload von Hand).

## Was die Play-Fassung weglässt

- **Rosenweg Updater** (`ch.rosenweg4303:updater`): in `app/build.gradle.kts` für alle
  `gplay`-Konfigurationen ausgeschlossen. Damit fehlen `REQUEST_INSTALL_PACKAGES` (Play erlaubt keine
  Selbst-Aktualisierung an Play vorbei), die Update-Seite und die `<queries>` auf die anderen
  Rosenweg-Apps; „Nach Updates suchen“ auf der Anmeldeseite (cloud) erscheint nicht.
  `app/src/gplay/AndroidManifest.xml` entfernt das Recht zusätzlich mit `tools:node="remove"`.
- `MANAGE_EXTERNAL_STORAGE` („Zugriff auf alle Dateien“): Play erlaubt ihn nur Dateimanagern, Sicherungs-, Virenschutz- und ähnlichen Apps, nicht Galerien. Die Play-Fassung fragt nicht danach (`require_all_files_access=false` in `app/src/gplay/res/values/bools.xml`, wie Fossify es vorsieht). Folge: versteckte Medien (`.nomedia`) und „Einbezogene Ordner“ gibt es dort nicht (Einstellungen zeigen „keine Berechtigung“); Löschen und Verschieben laufen über MediaStore bzw. `MANAGE_MEDIA`.
- Spenden-Hinweis in „Über“ (Fossify-Schalter des Flavors `gplay`).

`BuildConfig.ROSENWEG_PLAY` ist in der Play-Fassung `true`.

## Angaben in der Play Console (Richtlinien → App-Inhalte)

1. **Foto- und Video-Berechtigungen** (`READ_MEDIA_IMAGES`, `READ_MEDIA_VIDEO`): Kernfunktion Galerie, also dauernder Zugriff auf alle Fotos und Videos. Begründung: *Gallery app: browsing, organizing and editing all photos and videos on the device is the core functionality.*
2. `MANAGE_MEDIA`, `ACCESS_MEDIA_LOCATION`, `SET_WALLPAPER`: keine Erklärung nötig.
3. **Datensicherheit**: Fotos aus der Rosenweg-Nextcloud der Person (WebDAV), Standort in Fotos nur auf dem Gerät.

## Signatur

Das AAB ist mit dem Rosenweg-Schlüssel signiert (Upload-Schlüssel). Bei *Play App Signing* den
Rosenweg-Schlüssel hochladen (PEPK), nicht den Google-Schlüssel: sonst gehen das Signatur-Recht
`ch.rosenweg4303.permission.ANLAGE`, die Anmeldung über Rosenweg Gerät und der Wechsel zwischen APK
und Play nicht.
