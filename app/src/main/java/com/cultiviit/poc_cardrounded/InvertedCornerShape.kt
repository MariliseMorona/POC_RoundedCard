package com.cultiviit.poc_cardrounded

import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.LayoutDirection

class InvertedCornerShape(
    private val radius: Float,
    private val invertedHeight: Float,
    private val invertedWidth: Float,
    private val smoothingRadius: Float
) : Shape {

    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {

        val path = Path()
        val H = invertedHeight
        val W = invertedWidth
        val r = smoothingRadius
        val k = 0.55228475f

        path.moveTo(0f, H + r)

        path.arcTo(
            rect = Rect(0f, H, r * 2, H + r * 2),
            startAngleDegrees = 180f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )

        path.cubicTo(
            x1 = r / 2 + (W - r / 2) * k,
            y1 = H,
            x2 = W,
            y2 = r / 2 + (H - r / 2) * k,
            x3 = W,
            y3 = r / 2
        )

        path.arcTo(
            rect = Rect(W, 0f, W + r * 2, r * 2),
            startAngleDegrees = 180f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )

        path.lineTo(size.width - radius, 0f)
        
        path.arcTo(
            rect = Rect(
                size.width - radius * 2,
                0f,
                size.width,
                radius * 2
            ),
            startAngleDegrees = -90f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )

        path.lineTo(size.width, size.height - radius)
        
        path.arcTo(
            rect = Rect(
                size.width - radius * 2,
                size.height - radius * 2,
                size.width,
                size.height
            ),
            startAngleDegrees = 0f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )

        path.lineTo(radius, size.height)
        
        path.arcTo(
            rect = Rect(
                0f,
                size.height - radius * 2,
                radius * 2,
                size.height
            ),
            startAngleDegrees = 90f,
            sweepAngleDegrees = 90f,
            forceMoveTo = false
        )

        path.close()

        return Outline.Generic(path)
    }
}
