package com.personal.portfolio.ui

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import androidx.compose.foundation.Image
import androidx.compose.material3.MaterialTheme

@Composable
fun DsCircleImage(
    painter: Painter,
    contentDescription: String?,
    modifier: Modifier = Modifier,
    size: Int = 40,
    borderColor: Color = MaterialTheme.colorScheme.outline.copy(alpha = 0.2f)
) {
    Image(
        painter = painter,
        contentDescription = contentDescription,
        modifier = modifier
            .size(size.dp)
            .clip(CircleShape)
            .border(1.dp, borderColor, CircleShape),
        contentScale = ContentScale.Crop
    )
}
