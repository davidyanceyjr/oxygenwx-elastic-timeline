package com.oxygen.weather.timeline.data.catalog

import java.net.URI
import java.time.ZoneId
import java.time.ZoneOffset
import java.util.Locale

/** Provider-neutral result for manually searching for a catalog location. */
data class PlaceSearchCandidate(
    val name: String,
    val countryName: String?,
    val countryCode: String?,
    val administrativeAreas: List<String>,
    val coordinates: GeoCoordinates,
    val timeZone: ZoneId,
    val sourceReference: String?,
    val attribution: PlaceSearchAttribution,
    /** Canonical registry identity, separate from provider/source metadata. */
    val canonicalPlaceId: CanonicalPlaceId? = null,
    /** Provider-supplied population, when available. */
    val population: Int? = null,
) {
    init {
        require(name.isNotBlank())
        require(countryName?.isNotBlank() != false)
        require(countryCode?.isNotBlank() != false)
        require(countryName != null || countryCode != null)
        require(administrativeAreas.all(String::isNotBlank))
        require(timeZone !is ZoneOffset && timeZone.id in ZoneId.getAvailableZoneIds())
        require(sourceReference?.isNotBlank() != false)
        require(population == null || population >= 0)
    }

    /** Descriptive UI text only; it must never be used as the local location identity. */
    val displayLabel: String
        get() = buildList {
            add(name)
            addAll(administrativeAreas)
            add(countryName?.let { name -> if (countryCode == null) name else "$name ($countryCode)" } ?: countryCode!!)
        }.joinToString(", ")

    /** A compact city and administrative-region label for small scene surfaces. */
    val sceneDisplayLabel: String
        get() = buildList {
            add(name)
            administrativeAreas.firstOrNull { !it.equals(name, ignoreCase = true) }
                ?.let { add(compactSceneAdministrativeArea(it, countryCode)) }
        }.distinctBy { it.lowercase(Locale.ROOT) }.joinToString(", ")

    /** Converts a chosen result using an identity assigned by the accepting application layer. */
    fun toCatalogLocation(id: LocationId): CatalogLocation = CatalogLocation(id, coordinates, timeZone)
}

private fun compactSceneAdministrativeArea(area: String, countryCode: String?): String {
    val normalized = area.trim()
    val country = countryCode?.uppercase(Locale.ROOT)
    if (country == "US") {
        US_STATE_ABBREVIATIONS[normalized.lowercase(Locale.ROOT)]?.let { return it }
    }
    if (country == "CA") {
        CANADIAN_PROVINCE_ABBREVIATIONS[normalized.lowercase(Locale.ROOT)]?.let { return it }
    }
    val typedArea = Regex("^(province|parish|county)\\s+of\\s+(.+)$", RegexOption.IGNORE_CASE)
        .matchEntire(normalized)
    if (typedArea != null) {
        val abbreviation = when (typedArea.groupValues[1].lowercase(Locale.ROOT)) {
            "province" -> "Prov."
            "parish" -> "Par."
            else -> "Co."
        }
        return "${typedArea.groupValues[2]}, $abbreviation"
    }
    return normalized
}

private val US_STATE_ABBREVIATIONS = mapOf(
    "alabama" to "AL", "alaska" to "AK", "arizona" to "AZ", "arkansas" to "AR",
    "california" to "CA", "colorado" to "CO", "connecticut" to "CT", "delaware" to "DE",
    "district of columbia" to "DC", "florida" to "FL", "georgia" to "GA", "hawaii" to "HI",
    "idaho" to "ID", "illinois" to "IL", "indiana" to "IN", "iowa" to "IA", "kansas" to "KS",
    "kentucky" to "KY", "louisiana" to "LA", "maine" to "ME", "maryland" to "MD",
    "massachusetts" to "MA", "michigan" to "MI", "minnesota" to "MN", "mississippi" to "MS",
    "missouri" to "MO", "montana" to "MT", "nebraska" to "NE", "nevada" to "NV",
    "new hampshire" to "NH", "new jersey" to "NJ", "new mexico" to "NM", "new york" to "NY",
    "north carolina" to "NC", "north dakota" to "ND", "ohio" to "OH", "oklahoma" to "OK",
    "oregon" to "OR", "pennsylvania" to "PA", "rhode island" to "RI", "south carolina" to "SC",
    "south dakota" to "SD", "tennessee" to "TN", "texas" to "TX", "utah" to "UT",
    "vermont" to "VT", "virginia" to "VA", "washington" to "WA", "west virginia" to "WV",
    "wisconsin" to "WI", "wyoming" to "WY", "american samoa" to "AS", "guam" to "GU",
    "northern mariana islands" to "MP", "puerto rico" to "PR", "u.s. virgin islands" to "VI",
)

private val CANADIAN_PROVINCE_ABBREVIATIONS = mapOf(
    "alberta" to "AB", "british columbia" to "BC", "manitoba" to "MB", "new brunswick" to "NB",
    "newfoundland and labrador" to "NL", "northwest territories" to "NT", "nova scotia" to "NS",
    "nunavut" to "NU", "ontario" to "ON", "prince edward island" to "PE", "quebec" to "QC",
    "saskatchewan" to "SK", "yukon" to "YT",
)

data class PlaceSearchAttribution(
    val sourceName: String,
    val sourceUrl: URI,
    val licenseName: String,
    val licenseUrl: URI,
    val changesMadeNotice: String?,
) {
    init {
        require(sourceName.isNotBlank() && licenseName.isNotBlank())
        require(sourceUrl.scheme == "https" && licenseUrl.scheme == "https")
        require(changesMadeNotice?.isNotBlank() != false)
    }
}

sealed interface PlaceSearchResult {
    data class Matches(val candidates: List<PlaceSearchCandidate>, val rejectedCandidateCount: Int) : PlaceSearchResult {
        init { require(candidates.isNotEmpty() && rejectedCandidateCount >= 0) }
    }

    data object NoMatches : PlaceSearchResult

    data class Failure(val reason: Reason, val detail: String? = null) : PlaceSearchResult {
        enum class Reason { INVALID_QUERY, TIMEOUT, CONNECTIVITY, HTTP, INVALID_RESPONSE, OVERSIZED_RESPONSE }
        init { require(detail?.isNotBlank() != false) }
    }
}

/** Manual search contract. Implementations must not load or replace weather catalogs. */
fun interface PlaceSearcher {
    suspend fun search(query: String): PlaceSearchResult
}
