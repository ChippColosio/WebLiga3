package com.example.webliga.screens

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.ExperimentalFoundationApi
import androidx.compose.foundation.background
import androidx.compose.foundation.basicMarquee
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.webliga.data.standingsData
import com.example.webliga.model.ShieldSelection
import com.example.webliga.model.TeamStanding

@Composable
fun ClassificationScreen(onBack: () -> Unit) {
    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize()) {
            // Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    "Classificação",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }

            // Table Header
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f))
                    .padding(horizontal = 8.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text("#", modifier = Modifier.width(24.dp), color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp, textAlign = TextAlign.Center)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Equipe", modifier = Modifier.weight(1f), color = MaterialTheme.colorScheme.onSurfaceVariant, fontSize = 10.sp)
                
                Row(modifier = Modifier.width(185.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
                    StatHeader("P")
                    StatHeader("J")
                    StatHeader("V")
                    StatHeader("E")
                    StatHeader("D")
                    StatHeader("Gols")
                }
                Spacer(modifier = Modifier.width(55.dp)) // Space for form
            }

            LazyColumn(modifier = Modifier.weight(1f)) {
                items(standingsData) { team ->
                    StandingRow(team)
                    HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant, thickness = 0.5.dp)
                }
            }

            Button(
                onClick = onBack,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Voltar")
            }
        }
    }
}

@Composable
fun StatHeader(text: String) {
    val width = if (text == "Gols") 45.dp else 28.dp
    Text(
        text = text,
        modifier = Modifier.width(width),
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 10.sp,
        textAlign = TextAlign.Center,
        fontWeight = FontWeight.Bold
    )
}

@OptIn(ExperimentalFoundationApi::class)
@Composable
fun StandingRow(team: TeamStanding) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 8.dp, vertical = 14.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Position
        Box(
            modifier = Modifier
                .size(22.dp)
                .clip(CircleShape)
                .background(
                    when {
                        team.position <= 4 -> Color(0xFF2E7D32)
                        team.position >= 17 -> Color(0xFFC62828)
                        else -> Color.Transparent
                    }
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                team.position.toString(),
                color = if (team.position <= 4 || team.position >= 17) Color.White else MaterialTheme.colorScheme.onSurface,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.width(6.dp))

        // Shield Mini
        MiniShield(team.shield)

        Spacer(modifier = Modifier.width(6.dp))

        // Team Name
        Text(
            team.teamName,
            modifier = Modifier
                .weight(1f)
                .basicMarquee(
                    iterations = Int.MAX_VALUE,
                    delayMillis = 0,
                    initialDelayMillis = 0
                ),
            color = MaterialTheme.colorScheme.onSurface,
            fontSize = 11.sp,
            fontWeight = FontWeight.Normal,
            maxLines = 1
        )

        // Stats
        Row(modifier = Modifier.width(185.dp), horizontalArrangement = Arrangement.SpaceEvenly) {
            StatText(team.points.toString(), isBold = true, color = MaterialTheme.colorScheme.primary)
            StatText(team.matches.toString())
            StatText(team.wins.toString())
            StatText(team.draws.toString())
            StatText(team.losses.toString())
            StatText("${team.goalsFor}:${team.goalsAgainst}", width = 45.dp)
        }

        // Form (Limited to last 3 results)
        Row(
            modifier = Modifier.width(55.dp),
            horizontalArrangement = Arrangement.spacedBy(3.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            team.form.takeLast(3).forEach { result ->
                FormDot(result)
            }
        }
    }
}

@Composable
fun StatText(text: String, isBold: Boolean = false, color: Color = Color.Unspecified, width: androidx.compose.ui.unit.Dp = 26.dp) {
    Text(
        text = text,
        modifier = Modifier.width(width),
        color = if (color == Color.Unspecified) MaterialTheme.colorScheme.onSurfaceVariant else color,
        fontSize = 11.sp,
        textAlign = TextAlign.Center,
        fontWeight = if (isBold) FontWeight.Bold else FontWeight.Normal,
        maxLines = 1
    )
}

@Composable
fun FormDot(result: String) {
    val color = when (result) {
        "W" -> Color(0xFF2E7D32)
        "D" -> Color(0xFF757575)
        "L" -> Color(0xFFC62828)
        else -> Color.Gray
    }
    Box(
        modifier = Modifier
            .size(14.dp)
            .clip(RoundedCornerShape(2.dp))
            .background(color),
        contentAlignment = Alignment.Center
    ) {
        Text(result, color = Color.White, fontSize = 8.sp, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun MiniShield(selection: ShieldSelection) {
    Canvas(modifier = Modifier.size(20.dp)) {
        val shieldSize = androidx.compose.ui.geometry.Size(size.width * 0.9f, size.height * 0.9f)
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

        drawPath(path, color = selection.color)

        clipPath(path) {
            val lineColor = selection.symbolColor
            val strokeWidth = size.minDimension * 0.15f
            when (selection.symbol) {
                is com.example.webliga.model.ShieldSymbol.Cross -> {
                    drawLine(color = lineColor, start = androidx.compose.ui.geometry.Offset(0f, center.y), end = androidx.compose.ui.geometry.Offset(size.width, center.y), strokeWidth = strokeWidth)
                    drawLine(color = lineColor, start = androidx.compose.ui.geometry.Offset(center.x, 0f), end = androidx.compose.ui.geometry.Offset(center.x, size.height), strokeWidth = strokeWidth)
                }
                is com.example.webliga.model.ShieldSymbol.XMark -> {
                    drawLine(color = lineColor, start = androidx.compose.ui.geometry.Offset(0f, 0f), end = androidx.compose.ui.geometry.Offset(size.width, size.height), strokeWidth = strokeWidth)
                    drawLine(color = lineColor, start = androidx.compose.ui.geometry.Offset(0f, size.height), end = androidx.compose.ui.geometry.Offset(size.width, 0f), strokeWidth = strokeWidth)
                }
                is com.example.webliga.model.ShieldSymbol.DiagonalStripe -> {
                    rotate(degrees = -35f, pivot = center) {
                        drawRect(
                            color = lineColor,
                            topLeft = androidx.compose.ui.geometry.Offset(center.x - size.width, center.y - strokeWidth / 2f),
                            size = androidx.compose.ui.geometry.Size(size.width * 2f, strokeWidth)
                        )
                    }
                }
            }
        }
    }
}
