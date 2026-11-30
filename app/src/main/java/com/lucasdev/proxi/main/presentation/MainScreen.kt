package com.lucasdev.proxi.main.presentation

import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.LayoutDirection
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState

@Composable
fun MainScreen(paddingValues: PaddingValues) {
    MapboxMap(
        Modifier.fillMaxSize(),
        mapViewportState = rememberMapViewportState {
            setCameraOptions {
                zoom(2.0)
                center(Point.fromLngLat(-98.0, 39.5))
                pitch(0.0)
                bearing(0.0)
            }
        },
        compass = {
            Compass(
                modifier = Modifier.padding(
                    top = paddingValues.calculateTopPadding(),
                    end = paddingValues.calculateEndPadding(
                        LayoutDirection.Rtl
                    )
                )
            )
        },
        logo = {
            Logo(
                modifier = Modifier.padding(
                    start = paddingValues.calculateStartPadding(
                        LayoutDirection.Ltr
                    ),
                    bottom = paddingValues.calculateBottomPadding()
                )
            )
        },
        attribution = {},
        scaleBar = {},
    )
}