package com.example.bitlab

import com.example.bitlab.ui.theme.LabColors
import com.example.bitlab.ui.theme.LabDimens
import com.example.bitlab.ui.theme.LabText

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Оболочка: фон, шапка, выбор уровня и прокрутка контента.
 */
@Composable
fun BitLabApp() {
    var level by rememberSaveable { mutableStateOf(1) }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(LabColors.Ink)
    ) {
        // Мягкое свечение по углам — чтобы не выглядело как дефолтный шаблон
        Canvas(modifier = Modifier.matchParentSize()) {
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(LabColors.Violet.copy(alpha = 0.16f), Color.Transparent)
                ),
                radius = size.maxDimension * 0.8f,
                center = androidx.compose.ui.geometry.Offset(size.width * 0.05f, 0f)
            )
            drawCircle(
                brush = Brush.radialGradient(
                    colors = listOf(LabColors.Neon.copy(alpha = 0.10f), Color.Transparent)
                ),
                radius = size.maxDimension * 0.7f,
                center = androidx.compose.ui.geometry.Offset(size.width, size.height)
            )
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = LabDimens.SpaceXl, vertical = LabDimens.SpaceHuge),
            verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceXxl)
        ) {
            Header(level)

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(LabDimens.SpaceMd)
            ) {
                LevelChip(1, LabText.LevelBitsTitle, level == 1, { level = 1 }, Modifier.weight(1f))
                LevelChip(2, LabText.LevelShiftTitle, level == 2, { level = 2 }, Modifier.weight(1f))
                LevelChip(3, LabText.LevelLogicTitle, level == 3, { level = 3 }, Modifier.weight(1f))
            }

            when (level) {
                1 -> LevelOneScreen()
                2 -> LevelTwoScreen()
                3 -> LevelThreeScreen()
            }
        }
    }
}

@Composable
private fun Header(level: Int) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom
    ) {
        Column {
            Text(
                text = LabText.AppTitle,
                color = LabColors.Text,
                fontSize = LabDimens.TextTitle,
                fontWeight = FontWeight.Black,
                letterSpacing = LabDimens.LetterSpacingTitle
            )
            Text(
                text = LabText.AppSubtitle,
                color = LabColors.Muted,
                fontSize = LabDimens.TextSmall
            )
        }
        Text(
            text = LabText.levelCounter(level),
            color = LabColors.Neon,
            fontSize = LabDimens.TextLevelTitle,
            fontFamily = FontFamily.Monospace,
            fontWeight = FontWeight.Bold
        )
    }
}
