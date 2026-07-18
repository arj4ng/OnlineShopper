<div align="center">

# OnlineShopper

### Kleine Shopping App mit API Daten, Produktbildern, Filtern und Katzenbonus

</div>

---

## Worum geht es?

**OnlineShopper** ist eine Android App in Kotlin und Jetpack Compose.
Die App lädt Produkte aus der **FakeStoreAPI** und zeigt sie als moderne Liste an.

Jeder Artikel bekommt:

- Titel
- Preis
- Produktbild
- Ladeanimation
- Fehlerbild, falls ein Bild nicht geladen werden kann

Zusätzlich gibt es oben in der App:

- Kategorie Auswahl
- Limit Eingabe
- kleines Katzenbild aus der Cat API

---

## Features

<table>
  <tr>
    <td><b>Produktliste</b></td>
    <td>Die App lädt Artikel direkt aus der FakeStoreAPI.</td>
  </tr>
  <tr>
    <td><b>Bilder</b></td>
    <td>Produktbilder werden mit Coil und Async Image geladen.</td>
  </tr>
  <tr>
    <td><b>Kategorien</b></td>
    <td>User können zwischen Herrenmode, Frauenmode, Schmuck, Elektronik und Alles wechseln.</td>
  </tr>
  <tr>
    <td><b>Limit</b></td>
    <td>User können festlegen, wie viele Artikel geladen werden sollen.</td>
  </tr>
  <tr>
    <td><b>Fehlerdialog</b></td>
    <td>Wenn etwas schiefgeht, bekommt der User eine verständliche Meldung.</td>
  </tr>
  <tr>
    <td><b>Cat API</b></td>
    <td>Ein Katzenbild macht die App etwas lockerer.</td>
  </tr>
</table>

---

## Technik

Die App nutzt:

- Kotlin
- Jetpack Compose
- ViewModel
- Retrofit
- Moshi
- OkHttp LoggingInterceptor
- Coil
- FakeStoreAPI
- The Cat API

---

## APIs

### FakeStoreAPI

Produkte kommen von:

```text
https://fakestoreapi.com/
```

Genutzte Endpunkte:

```text
GET /products
GET /products?limit={limit}
GET /products/category/{category}
```

### The Cat API

Katzenbild kommt von:

```text
https://api.thecatapi.com/v1/images/search
```

Der API Key liegt lokal in:

```text
local.properties
```

Beispiel:

```text
CAT_API_KEY=dein_key
```

`local.properties` wird nicht ins Repository gepusht.

---

## App Ablauf

1. App startet.
2. ViewModel lädt Produkte über Retrofit.
3. UI zeigt Ladeanimation.
4. Produkte erscheinen als Liste.
5. User kann Kategorie oder Limit ändern.
6. App lädt passende Produkte neu.
7. Fehler werden als Dialog angezeigt.

---

## Status

<div align="center">

### Projekt fertig

API läuft. UI steht. Fehlerbehandlung drin. Bilder laden. Filter funktionieren.

</div>
