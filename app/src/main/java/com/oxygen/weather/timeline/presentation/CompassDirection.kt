package com.oxygen.weather.timeline.presentation

/** Eight-point compass sector for a reported wind-from bearing. */
enum class CompassDirection(val abbreviation: String, val spokenName: String) {
    NORTH("N", "north"),
    NORTH_EAST("NE", "northeast"),
    EAST("E", "east"),
    SOUTH_EAST("SE", "southeast"),
    SOUTH("S", "south"),
    SOUTH_WEST("SW", "southwest"),
    WEST("W", "west"),
    NORTH_WEST("NW", "northwest");

    companion object {
        /** Returns null when direction is not supplied. */
        fun fromBearing(degrees: Double?): CompassDirection? {
            if (degrees == null) return null
            require(degrees.isFinite() && degrees >= 0.0 && degrees < 360.0)
            val sector = ((degrees + 22.5) / 45.0).toInt() % entries.size
            return entries[sector]
        }
    }
}
