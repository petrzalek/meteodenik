# MeteoDeník ☀️🌧️

**MeteoDeník** je moderní nativní Android aplikace pro sledování aktuálního počasí ve vybraných městech, ukládání historie měření a správy preferencí. Aplikace využívá bezplatné rozhraní [Open-Meteo API](https://open-meteo.com/) pro předpověď počasí a geokódování a staví na moderních architektuře a knihovnách ze sady Jetpack.

---

## 🚀 Klíčové funkce

- 🏙️ **Přehled měst a měření:** Zobrazení seznamu sledovaných měst s aktuální teplotou, stavovým symbolem a časem posledního měření.
- 📊 **Detail města:** Podrobný přehled stavu počasí (teplota, vlhkost vzduchu, rychlost větru, WMO stav) a možnost zobrazení historie naměřených dat.
- 🔍 **Vyhledávání a přidávání měst:** Integrované vyhledávání měst přes geokódovací REST API rozhraní.
- 🔄 **Automatické aktualizace na pozadí:** Periodická i okamžitá aktualizace dat o počasí řízená přes `WorkManager` a `AktualizaceWorker`.
- ⚙️ **Nastavení a preference:** Ukládání nastavení (např. volba jednotek teploty, uložení vlastních obrázků měst) pomocí `DataStore Preferences`.
- 📤 **Export a sdílení dat:**
  - `ContentProvider` (`MestaProvider`) pro bezpečné poskytování dat o městech ostatním aplikacím s definovanými oprávněními (`cz.utb.meteodenik.permission.CTENI_MEST`).
  - Export naměřených dat do CSV souboru sdílený přes `FileProvider`.
- 🛡️ **Bezpečnostní audit:** Kompletní bezpečnostní inspekce aplikace podle 13 bodů auditu (viz [`AUDIT.md`](file:///AUDIT.md)).

---

## 🛠️ Použité technologie a architektura

Aplikace je navržena podle doporučených architekturských vzorů Google (MVVM / Clean Architecture):

- **UI Framework:** [Jetpack Compose](https://developer.android.com/jetpack/compose) s knihovnou **Material 3** a podpory Edge-to-Edge.
- **Navigace:** [Navigation Compose](https://developer.android.com/jetpack/compose/navigation) s typově bezpečnými destinacemi a `SavedStateHandle`.
- **Dependency Injection:** [Hilt](https://dagger.dev/hilt/) pro správy závislostí ViewModelů, databází, síťových služeb i WorkManageru (`@HiltWorker`).
- **Lokální databáze:** [Room](https://developer.android.com/training/data-storage/room) pro uchovávání entit měst (`MestoEntity`) a měření (`ZaznamEntity`).
- **DataStore:** [Preferences DataStore](https://developer.android.com/topic/libraries/architecture/datastore) pro uložení uživatelských preferencí.
- **Síťová komunikace:** [Retrofit 2](https://square.github.io/retrofit/) + [OkHttpClient](https://square.github.io/okhttp/) s logovacím interceptorem a [kotlinx.serialization](https://github.com/Kotlin/kotlinx.serialization) pro parsování JSON.
- **Asynchronní operace:** Kotlin Coroutines & `StateFlow` / `Flow`.
- **Background Tasks:** [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager) s Hilt integrací (`@HiltWorker`).

---

## 📁 Struktura projektu

```text
cz.utb.meteodenik/
├── data/                      # Datová vrstva (databáze, síť, repozitáře)
│   ├── local/                 # Room databáze (MeteoDatabaze, DAO, Entity)
│   ├── remote/                # Retrofit API rozhraní (MeteoApi, GeoApi) a DTO
│   ├── nastaveni/             # DataStore Preferences uložení
│   ├── MestaProvider.kt       # ContentProvider pro sdílení dat
│   └── CsvExport.kt           # Generování a export CSV
├── di/                        # Hilt moduly (SitModul, DatabazeModul, RepositoryModul)
├── model/                     # Doménové modely (Mesto, MeteoZaznam, StavPocasi)
├── navigace/                  # NavHost a Compose navigace
├── prace/                     # WorkManager (AktualizaceWorker, Planovac)
└── ui/                        # UI vrstva (Compose obrazovky, komponenty a ViewModely)
    ├── mesta/                 # Obrazovka seznamu měst a správa měst
    ├── detail/                # Obrazovka detailu města
    └── theme/                 # Material 3 téma, barvy a typografie
```

---

## ⚙️ Sestavení a spuštění

### Požadavky
- **Android Studio** Ladybug (2024.2.1+) nebo novější
- **JDK:** 17
- **Min Sdk:** 26 (Android 8.0)
- **Target / Compile Sdk:** 36 / 37

### Nastavení `local.properties`
Pro sestavení projektu vytvořte nebo upravte soubor `local.properties` v kořenovém adresáři a přidejte klíč:
```properties
meteoApiKlic=demo-neni-to-pravy-klic-1234567890
```

### Příkazy pro sestavení
- **Sestavení Debug APK:**
  ```bash
  ./gradlew :app:assembleDebug
  ```
- **Sestavení Release APK:**
  ```bash
  ./gradlew :app:assembleRelease
  ```
- **Spuštění unit testů:**
  ```bash
  ./gradlew test
  ```

---

## 🔒 Bezpečnost a Audit

V projektu byl proveden bezpečnostní audit zdokumentovaný v souboru [`AUDIT.md`](file:///AUDIT.md). V rámci auditu byly vyřešeny klíčové bezpečnostní aspekty:
- Ochrana zápisových operací u `ContentProvideru` přes `writePermission`.
- Zamezení neoprávněného zálohování dat aplikace (`allowBackup="false"`).
- Obalení ladicích `Log.d` výpisů do `BuildConfig.DEBUG`.
- Bezpečná validace a sanitizace vstupních dat ze sítě a intentů.
- Správa tajemství přes `local.properties` a `buildConfigField`.
