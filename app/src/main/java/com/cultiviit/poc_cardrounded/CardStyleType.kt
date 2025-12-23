package com.cultiviit.poc_cardrounded

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.cultiviit.poc_cardrounded.ui.theme.AppColors

enum class CardStyleType {
    Elevated,
    Outlined,
    Flat,
    Filled
}

data class CardConfiguration(
    val styleType: CardStyleType = CardStyleType.Elevated
) {

    val backgroundColor: Color
        get() = when (styleType) {
            CardStyleType.Elevated, CardStyleType.Flat -> AppColors.White
            CardStyleType.Outlined -> Color.Transparent
            CardStyleType.Filled -> AppColors.RedDark
        }

    val borderColor: Color
        get() = when (styleType) {
            CardStyleType.Outlined -> AppColors.NeutralMedium
            else -> Color.Transparent
        }

    val shadowElevation: Dp
        get() = if (styleType == CardStyleType.Elevated) 10.dp else 0.dp

    val textColor: Color
        get() = if (styleType == CardStyleType.Filled)
            AppColors.White else AppColors.BrandBlack

//    val cornerRadius = 32f
//    val invertedHeight = 80f
//    val invertedWidth = 148f
//    val smoothingRadius = 32f

    val cornerRadius = 42f
    val invertedHeight = 84f
    val invertedWidth = 150f
    val smoothingRadius = 38f

    val backgroundCircle = AppColors.BrandBlack
    val foregroundCircle = AppColors.White
}
