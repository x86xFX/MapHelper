package com.x86xfx.mh.ui.pickme_map

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.google.maps.android.compose.GoogleMap

@Composable
fun PickMeMap(
    state: PickMeMapState,
    modifier: Modifier = Modifier
) {
    GoogleMap(
        modifier = modifier,
        cameraPositionState = state.cameraPositionState,
        onMapClick = {},
        onMapLoaded = {},
        onMapLongClick = {},
        onPOIClick = {},
        onMyLocationClick = {},
        content = {}
    )
}