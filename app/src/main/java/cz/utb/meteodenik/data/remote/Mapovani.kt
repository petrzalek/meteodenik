package cz.utb.meteodenik.data.remote

import cz.utb.meteodenik.data.remote.dto.GeoMistoDto
import cz.utb.meteodenik.data.remote.dto.PredpovedDto
import cz.utb.meteodenik.model.MeteoZaznam
import cz.utb.meteodenik.model.NalezeneMesto
import cz.utb.meteodenik.model.StavPocasi
import java.time.LocalDateTime

internal fun PredpovedDto.toDomain(): MeteoZaznam = MeteoZaznam(
    cas = runCatching { LocalDateTime.parse(current.time) }.getOrDefault(LocalDateTime.now()),
    teplotaC = if (current.teplotaC.isNaN() || current.teplotaC < -100.0 || current.teplotaC > 100.0) 0.0 else current.teplotaC,
    vlhkostProcent = current.vlhkostProcent.coerceIn(0, 100),
    rychlostVetruKmH = if (current.rychlostVetruKmH < 0) 0.0 else current.rychlostVetruKmH,
    stav = wmoNaStav(current.kodPocasi)
)

internal fun GeoMistoDto.toDomain(): NalezeneMesto = NalezeneMesto(
    nazev = name.take(100).trim(),
    kraj = admin1?.take(100)?.trim(),
    stat = country?.take(100)?.trim(),
    sirka = latitude.coerceIn(-90.0, 90.0),
    delka = longitude.coerceIn(-180.0, 180.0)
)

/** Číselník WMO podle open-meteo.com/en/docs (ověřeno 31. 8. 2026). */
private fun wmoNaStav(kod: Int): StavPocasi = when (kod) {
    0 -> StavPocasi.JASNO
    1, 2 -> StavPocasi.POLOJASNO
    3 -> StavPocasi.ZATAZENO
    45, 48 -> StavPocasi.MLHA
    51, 53, 55, 56, 57 -> StavPocasi.MRHOLENI
    61, 63, 65, 66, 67 -> StavPocasi.DEST
    71, 73, 75, 77 -> StavPocasi.SNEZENI
    80, 81, 82, 85, 86 -> StavPocasi.PREHANKY
    95, 96, 99 -> StavPocasi.BOURKA
    else -> StavPocasi.NEZNAMY
}