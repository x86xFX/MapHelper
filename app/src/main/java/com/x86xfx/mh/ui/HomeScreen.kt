package com.x86xfx.mh.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.google.android.gms.maps.model.LatLng
import com.x86xfx.mh.ui.pickme_map.PickMeMap
import com.x86xfx.mh.ui.pickme_map.rememberPickMeMapState

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier
) {
    val pickMeMapState = rememberPickMeMapState()
    val path = listOf(
        LatLng(6.795652917042364, 79.94083485938752),
        LatLng(6.796235698545042, 79.93879345030366),
        LatLng(6.796235698545042, 79.93823206280561),
        LatLng(6.795944307881996, 79.93724963468401),
        LatLng(6.7955515636654455, 79.93601203042692),
        LatLng(6.795260172587781, 79.93536133128144),
        LatLng(6.795095473204914, 79.9347871849766),
        LatLng(6.795108142390206, 79.93421303867177),
        LatLng(6.795298180129676, 79.93347302787888),
        LatLng(6.795792277900747, 79.93265646424534),
        LatLng(6.79610900697411, 79.93212059436082),
        LatLng(6.797185884291435, 79.93093402496307),
        LatLng(6.797350582958182, 79.93062781360048),
        LatLng(6.798022046169365, 79.92940296815017),
        LatLng(6.798161406340939, 79.92887985707243)
    )

    Column(modifier = modifier.fillMaxSize()) {
        PickMeMap(
            modifier = Modifier
                .weight(1f),
            state = pickMeMapState
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            Button(
                onClick = { pickMeMapState.drawPath(locations = path) }
            ) {
                Text("Draw path")
            }

            Button(
                onClick = {

                }
            ) {
                Text("Draw circle")
            }
        }
    }
}