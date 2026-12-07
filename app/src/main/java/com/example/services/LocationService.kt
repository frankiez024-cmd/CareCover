package com.example.services

import android.annotation.SuppressLint
import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.location.LocationManager
import android.os.Build
import com.example.data.LocationAnchor
import com.example.data.LocationSource
import com.example.data.SeedData
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.coroutines.resume

class LocationService(private val context: Context) {

    private val fusedLocationClient = LocationServices.getFusedLocationProviderClient(context)

    @SuppressLint("MissingPermission")
    suspend fun fetchCurrentLocation(): LocationAnchor? = withContext(Dispatchers.IO) {
        val fused = runCatching {
            queryFusedCurrentLocation() ?: queryFusedLastLocation()
        }.getOrNull()

        val resolved = fused ?: runCatching {
            val manager = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
            manager?.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
                ?: manager?.getLastKnownLocation(LocationManager.GPS_PROVIDER)
        }.getOrNull()

        if (resolved == null) {
            return@withContext null
        }

        val cityLabel = lookupCityName(resolved.latitude, resolved.longitude)
            ?: matchNearestOfflineCity(resolved.latitude, resolved.longitude)
            ?: String.format(Locale.US, "GPS (%.3f, %.3f)", resolved.latitude, resolved.longitude)

        LocationAnchor(
            label = cityLabel,
            latitude = resolved.latitude,
            longitude = resolved.longitude,
            source = LocationSource.GPS
        )
    }

    suspend fun resolveManualLocation(query: String, offlineMode: Boolean): LocationAnchor? =
        withContext(Dispatchers.IO) {
            val clean = query.trim()
            if (clean.isEmpty()) return@withContext null

            val lower = clean.lowercase(Locale.US)
            val gazetteerHit = SeedData.offlineGazetteer.firstOrNull { anchor ->
                val anchorLower = anchor.label.lowercase(Locale.US)
                anchorLower.contains(lower) || lower.split(" ", ",").any { part ->
                    part.length >= 3 && anchorLower.contains(part)
                }
            }
            if (gazetteerHit != null) return@withContext gazetteerHit

            val providerCityHit = SeedData.providers.firstOrNull { item ->
                item.zipCode.equals(clean, ignoreCase = true) ||
                    item.city.lowercase(Locale.US).contains(lower) ||
                    "${item.city}, ${item.state}".lowercase(Locale.US).contains(lower)
            }
            if (providerCityHit != null) {
                return@withContext LocationAnchor(
                    label = "${providerCityHit.city}, ${providerCityHit.state} (${providerCityHit.zipCode})",
                    latitude = providerCityHit.latitude,
                    longitude = providerCityHit.longitude,
                    source = LocationSource.MANUAL_CITY_OR_ZIP
                )
            }

            if (offlineMode || !Geocoder.isPresent()) return@withContext null
            geocodeByName(clean)
        }

    @SuppressLint("MissingPermission")
    private suspend fun queryFusedCurrentLocation(): Location? =
        suspendCancellableCoroutine { continuation ->
            val tokenSource = CancellationTokenSource()
            continuation.invokeOnCancellation { tokenSource.cancel() }
            fusedLocationClient
                .getCurrentLocation(Priority.PRIORITY_BALANCED_POWER_ACCURACY, tokenSource.token)
                .addOnSuccessListener { loc ->
                    if (continuation.isActive) continuation.resume(loc)
                }
                .addOnFailureListener {
                    if (continuation.isActive) continuation.resume(null)
                }
        }

    @SuppressLint("MissingPermission")
    private suspend fun queryFusedLastLocation(): Location? =
        suspendCancellableCoroutine { continuation ->
            fusedLocationClient.lastLocation
                .addOnSuccessListener { loc ->
                    if (continuation.isActive) continuation.resume(loc)
                }
                .addOnFailureListener {
                    if (continuation.isActive) continuation.resume(null)
                }
        }

    private suspend fun lookupCityName(lat: Double, lng: Double): String? {
        if (!Geocoder.isPresent()) return null
        val geocoder = Geocoder(context, Locale.US)
        return runCatching {
            val results: List<Address> = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                suspendCancellableCoroutine { cont ->
                    geocoder.getFromLocation(lat, lng, 1) { list ->
                        if (cont.isActive) cont.resume(list)
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                geocoder.getFromLocation(lat, lng, 1).orEmpty()
            }
            val first = results.firstOrNull() ?: return@runCatching null
            val parts = listOfNotNull(first.locality ?: first.subAdminArea, first.adminArea)
            val base = parts.joinToString(", ")
            val zip = first.postalCode
            when {
                base.isNotBlank() && !zip.isNullOrBlank() -> "$base ($zip)"
                base.isNotBlank() -> base
                else -> zip
            }
        }.getOrNull()
    }

    private suspend fun geocodeByName(name: String): LocationAnchor? {
        val geocoder = Geocoder(context, Locale.US)
        return runCatching {
            val results: List<Address> = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                suspendCancellableCoroutine { cont ->
                    geocoder.getFromLocationName(name, 1) { list ->
                        if (cont.isActive) cont.resume(list)
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                geocoder.getFromLocationName(name, 1).orEmpty()
            }
            val first = results.firstOrNull() ?: return@runCatching null
            val title = listOfNotNull(first.locality ?: first.featureName, first.adminArea)
                .joinToString(", ")
                .ifBlank { name }
            LocationAnchor(
                label = title,
                latitude = first.latitude,
                longitude = first.longitude,
                source = LocationSource.MANUAL_CITY_OR_ZIP
            )
        }.getOrNull()
    }

    private fun matchNearestOfflineCity(lat: Double, lng: Double): String? {
        val dist = FloatArray(1)
        val nearest = SeedData.offlineGazetteer.minByOrNull { entry ->
            Location.distanceBetween(lat, lng, entry.latitude, entry.longitude, dist)
            dist[0]
        } ?: return null
        Location.distanceBetween(lat, lng, nearest.latitude, nearest.longitude, dist)
        return if (dist[0] < 35_000f) "${nearest.label} • GPS" else null
    }
}
