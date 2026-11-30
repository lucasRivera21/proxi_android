package com.lucasdev.proxi.main.presentation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.lucasdev.proxi.R
import com.lucasdev.proxi.core.presentation.components.CustomTextField
import com.lucasdev.proxi.main.domain.model.MainEvent
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState

@Composable
fun MainScreen(paddingValues: PaddingValues, vm: MainViewModel) {
    val state by vm.state.collectAsState()

    Box(modifier = Modifier.fillMaxSize()) {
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
                    modifier = Modifier
                        .padding(
                            top = paddingValues.calculateTopPadding(),
                            end = paddingValues.calculateEndPadding(
                                LayoutDirection.Rtl
                            )
                        )
                        .padding(top = 120.dp)
                )
            },
            logo = {
                Logo(
                    modifier = Modifier
                        .padding(
                            start = paddingValues.calculateStartPadding(
                                LayoutDirection.Ltr
                            ),
                            bottom = paddingValues.calculateBottomPadding()
                        )
                        .padding(bottom = 4.dp)
                )
            },
            attribution = {},
            scaleBar = {},
        )

        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 24.dp)
        ) {
            CustomTextField(
                value = state.searchBarText,
                containerColor = colorResource(R.color.primary_container),
                borderColor = colorResource(R.color.primary)
            ) { value ->
                vm.onEvent(event = MainEvent.OnChangeSearchBarText(value))
            }
        }
    }
}