# PlayBox

Android-App mit Mini-Spielen für zwei Spieler an einem Gerät. Entstanden im Modul Programmierung 3 (Medieninformatik, Hochschule Osnabrück, WiSe 2024/25).

**Autoren:** Felix Horch, Leon Vetterick

## Funktionen

- **Drei Spiele:** Tic Tac Toe, Vier gewinnt und Hangman (ein Spieler gibt das Wort vor, der andere rät)
- **Spielerprofile:** Profile anlegen, bearbeiten und vor jedem Spiel zwei Spieler auswählen
- **Statistiken:** Siege pro Spieler, pro Spiel und pro Duell (Spieler gegen Spieler) werden lokal gespeichert

## Technik

- Java, Android SDK (minSdk 30, targetSdk 34)
- Room (SQLite) für die Datenhaltung, mit Repositories und DAOs
- ViewModel und RecyclerView für die Profilverwaltung
- Gradle (Kotlin DSL)

## Aufteilung

| Bereich | Umsetzung |
|---|---|
| Spiele (Tic Tac Toe, Vier gewinnt, Hangman), Spielauswahl, Spielerauswahl und Layouts | Felix Horch |
| Datenhaltung mit Room (Entities, Relationen, DAOs, Repositories), Profilverwaltung und Statistiken | Leon Vetterick |

## Starten

Projekt in Android Studio öffnen und auf einem Emulator oder Gerät ab Android 11 ausführen.

```shell
./gradlew assembleDebug
```
