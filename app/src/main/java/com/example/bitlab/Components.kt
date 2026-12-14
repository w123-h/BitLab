package com.example.bitlab

import com.example.bitlab.ui.theme.LabColors
import com.example.bitlab.ui.theme.LabDimens
import com.example.bitlab.ui.theme.LabTextStyles

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color

/** Кнопка в стиле панели управления — не стандартная Material-кнопка. */
@Composable
fun LabButton(
    label: String,
    accent: Color,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(LabDimens.CornerButton)
    Box(
        modifier = modifier
            .height(LabDimens.ButtonHeight)
            .clip(shape)
            .border(LabDimens.BorderThin, accent.copy(alpha = 0.55f), shape)
            .background(accent.copy(alpha = 0.12f))
            .clickable(onClick = onClick)
            .padding(horizontal = LabDimens.PaddingHorizontal),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = label,
            color = accent,
            style = LabTextStyles.Button,
            maxLines = 1
        )
    }
}

/** Таб уровня — маленькая «плашка» с номером. */
@Composable
fun LevelChip(
    number: Int,
    title: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val accent = if (selected) LabColors.Neon else LabColors.Muted
    val shape = RoundedCornerShape(LabDimens.CornerChip)
    Box(
        modifier = modifier
            .height(LabDimens.ChipHeight)
            .clip(shape)
            .border(
                LabDimens.BorderThin,
                if (selected) LabColors.Neon else LabColors.Line,
                shape
            )
            .background(
                if (selected) LabColors.Neon.copy(alpha = 0.14f)
                else LabColors.Surface.copy(alpha = 0.6f)
            )
            .clickable(onClick = onClick)
            .padding(horizontal = LabDimens.PaddingHorizontal),
        contentAlignment = Alignment.Center
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(LabDimens.SpaceSm)
        ) {
            Text(
                text = "0$number",
                color = accent,
                style = LabTextStyles.ChipNumber
            )
            Text(
                text = title,
                color = if (selected) LabColors.Text else LabColors.Muted,
                style = if (selected) LabTextStyles.ChipTitleSelected else LabTextStyles.ChipTitle,
                maxLines = 1
            )
        }
    }
}

/** Большой цифровой индикатор: DEC / HEX / BIN. */
@Composable
fun ReadoutCard(
    value: Int,
    accent: Color,
    caption: String,
    modifier: Modifier = Modifier
) {
    val shape = RoundedCornerShape(LabDimens.CornerCard)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .clip(shape)
            .border(LabDimens.BorderThin, accent.copy(alpha = 0.35f), shape)
            .background(LabColors.Surface.copy(alpha = 0.92f))
            .padding(LabDimens.SpaceXl),
        verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceSm)
    ) {
        Text(
            text = caption,
            color = accent,
            style = LabTextStyles.ReadoutCaption
        )
        Text("DEC", color = LabColors.Muted, style = LabTextStyles.ReadoutLabel)
        Text(
            text = BitFormat.dec(value),
            color = LabColors.Text,
            style = LabTextStyles.ReadoutDec,
            maxLines = 1
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text("HEX", color = LabColors.Muted, style = LabTextStyles.ReadoutLabel)
            Text(
                text = BitFormat.hex(value),
                color = LabColors.Violet,
                style = LabTextStyles.ReadoutHex
            )
        }
        Text("BIN", color = LabColors.Muted, style = LabTextStyles.ReadoutLabel)
        Text(
            text = BitFormat.bin(value),
            color = LabColors.Neon,
            style = LabTextStyles.ReadoutBin,
            maxLines = 1
        )
    }
}

/** Подпись над блоком. */
@Composable
fun SectionLabel(text: String, accent: Color) {
    Text(
        text = text,
        color = accent,
        style = LabTextStyles.SectionLabel
    )
}
