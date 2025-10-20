package com.x86xfx.mh.ui.pickme_map

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.maps.android.compose.CameraPositionState
import com.google.maps.android.compose.rememberCameraPositionState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.launch

class PickMeMapState internal constructor(
    val cameraPositionState: CameraPositionState,
    private val coroutineScope: CoroutineScope
) {
    fun drawPath(locations: List<LatLng>) {
        if (locations.size < 2) return
        coroutineScope.launch {
            val bounds = LatLngBounds
                .builder()
                .apply {
                    locations.forEach { location ->
                        include(location)
                    }
                }.build()

            cameraPositionState.animate(
                update = CameraUpdateFactory
                    .newLatLngBounds(
                        bounds,
                        100
                    )
            )
        }
    }
}

@Composable
fun rememberPickMeMapState(
    cameraPositionState: CameraPositionState = rememberCameraPositionState(),
    coroutineScope: CoroutineScope = rememberCoroutineScope()
): PickMeMapState {
    return remember(cameraPositionState, coroutineScope) {
        PickMeMapState(
            cameraPositionState = cameraPositionState,
            coroutineScope = coroutineScope
        )
    }
}