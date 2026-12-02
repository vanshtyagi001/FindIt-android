package com.vanshtyagi.findit.data.util

import android.annotation.SuppressLint
import android.content.Context
import android.location.Address
import android.location.Geocoder
import android.os.Build
import com.google.android.gms.location.LocationServices
import com.google.android.gms.location.Priority
import com.google.android.gms.tasks.CancellationTokenSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import java.util.Locale
import kotlin.coroutines.resume

data class ResolvedLocation(
    val formattedText: String,
    val areaName: String,
    val latitude: Double,
    val longitude: Double
)

object LocationUtils {

    /**
     * Fetches the device's current coordinates via FusedLocationProviderClient and
     * reverse-geocodes them into a readable area label + coordinates.
     */
    @SuppressLint("MissingPermission")
    suspend fun fetchCurrentLocation(context: Context): Result<ResolvedLocation> {
        return try {
            val client = LocationServices.getFusedLocationProviderClient(context)
            val cts = CancellationTokenSource()

            val location = suspendCancellableCoroutine { cont ->
                cont.invokeOnCancellation { cts.cancel() }
                client.getCurrentLocation(Priority.PRIORITY_HIGH_ACCURACY, cts.token)
                    .addOnSuccessListener { current ->
                        if (current != null) {
                            cont.resume(current)
                        } else {
                            client.lastLocation
                                .addOnSuccessListener { last -> cont.resume(last) }
                                .addOnFailureListener { cont.resume(null) }
                        }
                    }
                    .addOnFailureListener {
                        client.lastLocation
                            .addOnSuccessListener { last -> cont.resume(last) }
                            .addOnFailureListener { cont.resume(null) }
                    }
            }

            if (location == null) {
                return Result.failure(
                    IllegalStateException("Unable to fetch GPS location. Make sure Location is turned on.")
                )
            }

            val lat = location.latitude
            val lng = location.longitude
            val coordString = String.format(Locale.US, "%.4f, %.4f", lat, lng)
            val areaName = reverseGeocodeArea(context, lat, lng)
            val formatted = if (!areaName.isNullOrBlank()) {
                "$areaName ($coordString)"
            } else {
                coordString
            }

            Result.success(
                ResolvedLocation(
                    formattedText = formatted,
                    areaName = areaName ?: coordString,
                    latitude = lat,
                    longitude = lng
                )
            )
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    private suspend fun reverseGeocodeArea(
        context: Context,
        latitude: Double,
        longitude: Double
    ): String? = withContext(Dispatchers.IO) {
        if (!Geocoder.isPresent()) return@withContext null
        try {
            val geocoder = Geocoder(context, Locale.getDefault())
            val address: Address? = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                suspendCancellableCoroutine { cont ->
                    geocoder.getFromLocation(latitude, longitude, 1) { list ->
                        cont.resume(list.firstOrNull())
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                geocoder.getFromLocation(latitude, longitude, 1)?.firstOrNull()
            }
            address?.let { formatAddress(it) }
        } catch (_: Exception) {
            null
        }
    }

    private fun formatAddress(address: Address): String? {
        val parts = linkedSetOf<String>()
        address.subLocality?.takeIf { it.isNotBlank() }?.let { parts.add(it) }
        if (parts.isEmpty()) {
            address.thoroughfare?.takeIf { it.isNotBlank() }?.let { parts.add(it) }
        }
        address.locality?.takeIf { it.isNotBlank() }?.let { parts.add(it) }
        if (parts.isEmpty()) {
            address.subAdminArea?.takeIf { it.isNotBlank() }?.let { parts.add(it) }
            address.adminArea?.takeIf { it.isNotBlank() }?.let { parts.add(it) }
        }
        return parts.take(2).joinToString(", ").ifBlank { null }
    }
}
