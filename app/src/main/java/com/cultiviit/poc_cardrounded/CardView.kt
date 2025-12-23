package com.cultiviit.poc_cardrounded

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.Icon
import androidx.compose.material3.LocalContentColor
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.cultiviit.poc_cardrounded.ui.theme.AppColors

@Composable
fun CardView(
    modifier: Modifier = Modifier,
    icon: ImageVector,
    onClick: (() -> Unit)? = null,
    content: @Composable () -> Unit
) {
    val config = LocalCardStyle.current

    val shape = InvertedCornerShape(
        radius = config.cornerRadius,
        invertedHeight = config.invertedHeight,
        invertedWidth = config.invertedWidth,
        smoothingRadius = config.smoothingRadius
    )
    
    val offsetX3px = 3.dp
    val circleSize = 44.dp
    val offsetYCenter = -circleSize / 2

    Box(modifier = modifier) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .clip(shape)
                .background(config.backgroundColor)
                .shadow(config.shadowElevation, shape)
                .then(
                    if (onClick != null)
                        Modifier.clickable { onClick() }
                    else Modifier
                )
        ) {
            Box(modifier = Modifier.padding(16.dp)) {
                CompositionLocalProvider(
                    LocalContentColor provides config.textColor
                ) {
                    content()
                }
            }
        }

        Box(
            modifier = Modifier
                .offset(x = offsetX3px, y = offsetYCenter)
                .size(circleSize)
                .clip(CircleShape)
                .background(config.backgroundCircle)
                .border(1.dp, config.borderColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = config.foregroundCircle,
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun CardViewPreview() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AppColors.Background),
        contentAlignment = Alignment.Center
    ) {
        ProvideCardStyle(style = CardStyleType.Filled) {
            CardView(
                modifier = Modifier.size(width = 171.dp, height = 155.dp),
                icon = Icons.Default.Add,
                onClick = { }
            ) {
                ServicesCardView()
            }
        }
    }
}
