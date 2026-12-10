package com.oxygen.weather.timeline.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.oxygen.weather.timeline.data.catalog.ActiveCatalogSelection
import java.time.Duration
import java.time.format.DateTimeFormatter
import java.util.Locale
import kotlin.math.roundToInt

/** Saved forecast facts shown while the full timeline presentation is prepared off the UI thread. */
@Composable
fun CatalogStartupSummary(
    active: ActiveCatalogSelection,
    locationLabel: String,
    updating: Boolean,
    onChooseLocation: () -> Unit,
) {
    val selected = active.selectedInstant
    val catalog = active.recording.catalog
    val fact = catalog.facts.minByOrNull {
        Duration.between(it.validTime, selected).abs()
    }
    val localTime = selected.atZone(catalog.location.timeZone).format(
        DateTimeFormatter.ofPattern("h:mm a z", Locale.US),
    )
    val temperature = fact?.temperatureC?.let { celsius -> "${(celsius * 9.0 / 5.0 + 32.0).roundToInt()}°" }
        ?: "Unavailable"
    val apparent = fact?.apparentTemperatureC?.let { celsius ->
        "${(celsius * 9.0 / 5.0 + 32.0).roundToInt()}°"
    }
    val conditions = fact?.conditions?.takeIf { it.isNotEmpty() }
        ?.joinToString { it.name.lowercase(Locale.US).replace('_', ' ') }
        ?: "Conditions unavailable"

    Column(
        modifier = Modifier.fillMaxSize().background(Color(0xFF11263D)).padding(28.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text("OXYGEN  /  TIME LAB", color = Color.White, style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(24.dp))
        Text(locationLabel, color = Color.White, style = MaterialTheme.typography.headlineSmall)
        Text(localTime, color = Color(0xFFC3D5E6), style = MaterialTheme.typography.bodyLarge)
        Spacer(Modifier.height(20.dp))
        Text(temperature, color = Color.White, fontSize = 52.sp, fontWeight = FontWeight.Medium)
        Text(conditions, color = Color.White, style = MaterialTheme.typography.titleMedium)
        apparent?.let { Text("Feels like $it", color = Color(0xFFC3D5E6)) }
        Spacer(Modifier.height(24.dp))
        Text(
            if (updating) "Saved forecast · updating in background" else "Saved forecast · opening timeline",
            color = Color(0xFFC3D5E6),
            style = MaterialTheme.typography.bodyMedium,
        )
        Spacer(Modifier.height(12.dp))
        Button(onClick = onChooseLocation) { Text("Choose location") }
    }
}
