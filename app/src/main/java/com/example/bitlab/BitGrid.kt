package com.example.bitlab

import com.example.bitlab.ui.theme.LabColors
import com.example.bitlab.ui.theme.LabDimens

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.ui.draw.clip
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * 32 квадратика: 4 ряда по 8 бит.
 * Старший бит (31) — сверху слева, младший (0) — снизу справа.
 */
@Composable
fun BitGrid(
    value: Int,
    onBitClick: ((Int) -> Unit)? = null,
    accent: Color = LabColors.Neon,
    compact: Boolean = false,
    modifier: Modifier = Modifier
) {
    val gap = if (compact) LabDimens.SpaceXs else LabDimens.SpaceSm

    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(gap)
    ) {
        for (row in 0 until 4) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(gap)
            ) {
                for (col in 0 until 8) {
                    val index = 31 - (row * 8 + col)
                    BitCell(
                        bit = BitFormat.bit(value, index),
                        index = index,
                        accent = accent,
                        compact = compact,
                        onClick = if (onBitClick != null) {
                            { onBitClick(index) }
                        } else null,
                        modifier = Modifier.weight(1f)
                    )
                }
            }
        }
    }
}

@Composable
private fun BitCell(
    bit: Int,
    index: Int,
    accent: Color,
    compact: Boolean,
    onClick: (() -> Unit)?,
    modifier: Modifier
) {
    val shape = RoundedCornerShape(if (compact) LabDimens.CornerSm else LabDimens.CornerMd)
    val isOn = bit == 1

    var cellModifier = modifier
        .aspectRatio(1f)
        .clip(shape)
        .border(
            width = LabDimens.BorderThin,
            color = if (isOn) accent.copy(alpha = 0.9f) else LabColors.Line,
            shape = shape
        )
        .background(
            if (isOn) accent.copy(alpha = 0.20f)
            else LabColors.Surface2.copy(alpha = 0.75f)
        )

    if (onClick != null) {
        cellModifier = cellModifier.clickable(onClick = onClick)
    }

    Box(cellModifier, contentAlignment = Alignment.Center) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = if (isOn) "1" else "0",
                color = if (isOn) accent else LabColors.Muted,
                fontSize = if (compact) LabDimens.TextBitCompact else LabDimens.TextBit,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
            if (!compact) {
                Text(
                    text = index.toString(),
                    color = LabColors.Muted.copy(alpha = 0.55f),
                    fontSize = LabDimens.TextMicro,
                    fontFamily = FontFamily.Monospace
                )
            }
        }
    }
}
