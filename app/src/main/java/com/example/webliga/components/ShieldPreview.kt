package com.example.webliga.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.unit.dp
import com.example.webliga.model.ShieldSelection

import androidx.compose.ui.graphics.drawscope.clipPath

@Composable
fun ShieldPreview(selection: ShieldSelection, modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.size(170.dp).padding(8.dp)) {
        drawShield(selection)
    }
}

private fun DrawScope.drawShield(selection: ShieldSelection) {
    val shieldSize = Size(size.width * 0.8f, size.height * 0.9f)
    val left = (this.size.width - shieldSize.width) / 2f
    val top = (this.size.height - shieldSize.height) / 2f

    val path = androidx.compose.ui.graphics.Path().apply {
        when (selection.shape) {
            is com.example.webliga.model.ShieldShape.Circle -> {
                addOval(androidx.compose.ui.geometry.Rect(center = center, radius = shieldSize.minDimension / 2f))
            }
            is com.example.webliga.model.ShieldShape.Diamond -> {
                moveTo(center.x, top)
                lineTo(left + shieldSize.width, center.y)
                lineTo(center.x, top + shieldSize.height)
                lineTo(left, center.y)
                close()
            }
            is com.example.webliga.model.ShieldShape.InvertedTriangle -> {
                moveTo(left, top)
                lineTo(left + shieldSize.width, top)
                lineTo(center.x, top + shieldSize.height)
                close()
            }
        }
    }

    // Draw the shield background
    drawPath(path, color = selection.color)

    // Clip the symbol to the shield path
    clipPath(path) {
        drawSymbol(selection)
    }
}

private fun DrawScope.drawSymbol(selection: ShieldSelection) {
    val lineColor = selection.symbolColor
    val strokeWidth = size.minDimension * 0.12f
    
    // We can use a larger scale for symbols since they will be clipped
    when (selection.symbol) {
        is com.example.webliga.model.ShieldSymbol.Cross -> {
            drawLine(
                color = lineColor,
                start = Offset(0f, center.y),
                end = Offset(size.width, center.y),
                strokeWidth = strokeWidth
            )
            drawLine(
                color = lineColor,
                start = Offset(center.x, 0f),
                end = Offset(center.x, size.height),
                strokeWidth = strokeWidth
            )
        }
        is com.example.webliga.model.ShieldSymbol.XMark -> {
            drawLine(
                color = lineColor,
                start = Offset(0f, 0f),
                end = Offset(size.width, size.height),
                strokeWidth = strokeWidth
            )
            drawLine(
                color = lineColor,
                start = Offset(0f, size.height),
                end = Offset(size.width, 0f),
                strokeWidth = strokeWidth
            )
        }
        is com.example.webliga.model.ShieldSymbol.DiagonalStripe -> {
            rotate(degrees = -35f, pivot = center) {
                drawRect(
                    color = lineColor,
                    topLeft = Offset(center.x - size.width, center.y - strokeWidth / 2f),
                    size = Size(size.width * 2f, strokeWidth)
                )
            }
        }
    }
}
