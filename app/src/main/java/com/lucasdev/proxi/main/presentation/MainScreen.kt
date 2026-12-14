package com.lucasdev.proxi.main.presentation

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.dropShadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.shadow.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.DpOffset
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.lucasdev.proxi.R
import com.lucasdev.proxi.core.domain.model.UiState
import com.lucasdev.proxi.core.presentation.components.CustomTextField
import com.lucasdev.proxi.main.domain.model.MainEvent
import com.lucasdev.proxi.main.domain.model.SuggestionsResult
import com.lucasdev.proxi.main.presentation.components.RangeCard
import com.mapbox.geojson.Point
import com.mapbox.maps.MapboxExperimental
import com.mapbox.maps.dsl.cameraOptions
import com.mapbox.maps.extension.compose.MapboxMap
import com.mapbox.maps.extension.compose.animation.viewport.rememberMapViewportState
import com.mapbox.maps.extension.compose.annotation.generated.PointAnnotation
import com.mapbox.maps.extension.compose.annotation.generated.PolygonAnnotation
import com.mapbox.maps.extension.compose.annotation.generated.PolylineAnnotation
import com.mapbox.maps.extension.compose.annotation.rememberIconImage
import com.mapbox.maps.extension.style.layers.properties.generated.IconAnchor
import com.mapbox.maps.plugin.animation.MapAnimationOptions.Companion.mapAnimationOptions
import com.mapbox.maps.plugin.gestures.OnMapLongClickListener
import com.mapbox.turf.TurfConstants
import com.mapbox.turf.TurfTransformation
import kotlinx.coroutines.delay
import kotlin.time.Duration.Companion.milliseconds

@OptIn(MapboxExperimental::class)
@Composable
fun MainScreen(paddingValues: PaddingValues, vm: MainViewModel) {
    val state by vm.state.collectAsState()

    val focusManager = LocalFocusManager.current
    val context = LocalContext.current
    val keyboardController = LocalSoftwareKeyboardController.current
    val mapViewPortState = rememberMapViewportState {
        setCameraOptions {
            zoom(2.0)
            center(Point.fromLngLat(-98.0, 39.5))
            pitch(0.0)
            bearing(0.0)
        }
    }

    val marker =
        rememberIconImage(key = "map-pin", painter = painterResource(R.drawable.ic_location))

    BackHandler(enabled = state.coordinateSelected != null || state.searchBarText.isNotEmpty()) {
        focusManager.clearFocus()
        vm.onEvent(MainEvent.OnClearMap)
    }

    LaunchedEffect(state.coordinateSelected) {
        if (state.coordinateSelected == null) return@LaunchedEffect

        mapViewPortState.easeTo(
            cameraOptions = cameraOptions {
                val lat = state.coordinateSelected!!.lat
                val lng = state.coordinateSelected!!.lng
                center(
                    Point.fromLngLat(lng, lat)
                )
                zoom(14.0)
            },

            animationOptions = mapAnimationOptions {
                duration(
                    1500
                )
                delay(500.milliseconds)
            }
        )
    }

    Box(modifier = Modifier.fillMaxSize()) {
        MapboxMap(
            Modifier.fillMaxSize(),
            mapViewportState = mapViewPortState,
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
                )
            },
            attribution = {},
            scaleBar = {},
            onMapLongClickListener = OnMapLongClickListener { point ->
                vm.onEvent(MainEvent.OnSelectPlaceInMap(point))
                true
            }
        ) {
            if (state.coordinateSelected != null) {
                val lng = state.coordinateSelected!!.lng
                val lat = state.coordinateSelected!!.lat
                val point = Point.fromLngLat(lng, lat)
                val circle = remember(point) {
                    TurfTransformation.circle(point, 500.0, 64, TurfConstants.UNIT_METERS)
                        .coordinates()
                }

                // Circle
                PolygonAnnotation(points = circle) {
                    fillColor = Color(context.getColor(R.color.primary))
                    fillOpacity = 0.2
                    fillOutlineColor = Color(context.getColor(R.color.primary))
                }
                PolylineAnnotation(points = circle.first()) {
                    lineColor = Color(context.getColor(R.color.primary))
                    lineWidth = 2.0
                }

                // Map Icon
                PointAnnotation(point = point) {
                    iconImage = marker
                    iconSize = 1.5
                    iconAnchor = IconAnchor.BOTTOM
                }
            }
        }

        // Search Location
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(horizontal = 16.dp, vertical = 24.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            CustomTextField(
                value = state.searchBarText,
                containerColor = colorResource(R.color.surface),
                borderColor = colorResource(R.color.surface),
                textColor = colorResource(R.color.on_surface),
                modifier = Modifier.dropShadow(
                    shape = RoundedCornerShape(16.dp),
                    shadow = Shadow(
                        radius = 10.dp,
                        spread = 6.dp,
                        color = Color(0x40000000),
                        offset = DpOffset(x = 4.dp, 4.dp)
                    )
                ),
                leftIcon = {
                    Icon(
                        Icons.Default.Search,
                        contentDescription = "Icon Search",
                        tint = colorResource(R.color.on_surface)
                    )
                },
                rightIcon = {
                    if (state.isSearching) {
                        CircularProgressIndicator(
                            color = colorResource(R.color.primary),
                            modifier = Modifier.size(16.dp),
                            strokeWidth = 1.dp
                        )
                    }
                },
                placeholder = "Buscar un lugar"
            ) { value ->
                vm.onEvent(event = MainEvent.OnChangeSearchBarText(value))
            }

            when (state.searchBarUiState) {
                //Error
                is UiState.Error -> Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .dropShadow(
                            shape = RoundedCornerShape(16.dp),
                            shadow = Shadow(
                                radius = 10.dp,
                                spread = 6.dp,
                                color = Color(0x40000000),
                                offset = DpOffset(x = 4.dp, 4.dp)
                            )
                        )
                        .background(colorResource(R.color.surface), RoundedCornerShape(16.dp))
                        .padding(vertical = 24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Ocurrio un error inesperado, vuelve a intentarlo mas tarde")
                }

                UiState.Initial -> Unit

                //Loading
                UiState.Loading -> Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .dropShadow(
                            shape = RoundedCornerShape(16.dp),
                            shadow = Shadow(
                                radius = 10.dp,
                                spread = 6.dp,
                                color = Color(0x40000000),
                                offset = DpOffset(x = 4.dp, 4.dp)
                            )
                        )
                        .background(colorResource(R.color.surface), RoundedCornerShape(16.dp))
                        .padding(vertical = 24.dp),

                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                }

                //Success
                is UiState.Success<*> -> {
                    val data =
                        (state.searchBarUiState as UiState.Success<List<SuggestionsResult>?>).data

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(max = 300.dp)
                            .dropShadow(
                                shape = RoundedCornerShape(16.dp),
                                shadow = Shadow(
                                    radius = 10.dp,
                                    spread = 6.dp,
                                    color = Color(0x40000000),
                                    offset = DpOffset(x = 4.dp, 4.dp)
                                )
                            )
                            .background(
                                colorResource(R.color.surface),
                                shape = RoundedCornerShape(16.dp)
                            )
                            .padding(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        if (data.isNullOrEmpty()) {
                            item {
                                Text("No se ha encontrado resultados")
                            }

                            return@LazyColumn
                        }
                        items(items = data) { suggestion ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clickable {
                                        focusManager.clearFocus()
                                        keyboardController?.hide()
                                        vm.onEvent(MainEvent.OnSelectSuggestionPlace(suggestion.id))
                                    }) {
                                Text(
                                    text = suggestion.name,
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.W800,
                                    color = colorResource(R.color.on_surface)
                                )

                                suggestion.address?.let { address ->
                                    Text(
                                        text = address,
                                        fontSize = 12.sp,
                                        color = colorResource(R.color.on_surface)
                                    )
                                }
                            }

                            HorizontalDivider()
                        }
                    }
                }
            }
        }

        //RangeCard
        if (state.coordinateSelected != null) {
            RangeCard(
                modifier = Modifier
                    .align(Alignment.BottomCenter)
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp, vertical = 24.dp)
            )

        }
    }
}