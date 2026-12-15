package com.lucasdev.proxi.main.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import com.lucasdev.proxi.R
import com.mapbox.geojson.Point
import com.mapbox.maps.extension.compose.annotation.generated.PolygonAnnotation
import com.mapbox.maps.extension.compose.annotation.generated.PolylineAnnotation
import com.mapbox.turf.TurfConstants
import com.mapbox.turf.TurfTransformation

@Composable
fun RadiusCircle(point: Point, radius: Float) {
    val circle = remember(point, radius) {
        TurfTransformation.circle(point, radius.toDouble(), 64, TurfConstants.UNIT_METERS)
            .coordinates()
    }

    val context = LocalContext.current

    PolygonAnnotation(points = circle) {
        fillColor = Color(context.getColor(R.color.primary))
        fillOpacity = 0.2
        fillOutlineColor = Color(context.getColor(R.color.primary))
    }
    PolylineAnnotation(points = circle.first()) {
        lineColor = Color(context.getColor(R.color.primary))
        lineWidth = 2.0
    }
}