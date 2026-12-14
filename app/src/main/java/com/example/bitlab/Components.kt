package com.example.bitlab

import com.example.bitlab.ui.theme.LabColors
import com.example.bitlab.ui.theme.LabDimens
import com.example.bitlab.ui.theme.LabText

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
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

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
            fontSize = LabDimens.TextButton,
            fontWeight = FontWeight.Bold,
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
                text = LabText.levelNumber(number),
                color = accent,
                fontSize = LabDimens.TextSmall,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace
            )
            Text(
                text = title,
                color = if (selected) LabColors.Text else LabColors.Muted,
                fontSize = LabDimens.TextBody,
                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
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
            fontSize = LabDimens.TextTiny,
            fontWeight = FontWeight.Bold,
            letterSpacing = LabDimens.LetterSpacingCaption
        )
        Text(LabText.LabelDec, color = LabColors.Muted, fontSize = LabDimens.TextTiny)
        Text(
            text = BitFormat.dec(value),
            color = LabColors.Text,
            fontSize = LabDimens.TextValue,
            fontWeight = FontWeight.Bold,
            fontFamily = FontFamily.Monospace,
            maxLines = 1
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Text(LabText.LabelHex, color = LabColors.Muted, fontSize = LabDimens.TextTiny)
            Text(
                text = BitFormat.hex(value),
                color = LabColors.Violet,
                fontSize = LabDimens.TextLevelTitle,
                fontFamily = FontFamily.Monospace
            )
        }
        Text(LabText.LabelBin, color = LabColors.Muted, fontSize = LabDimens.TextTiny)
        Text(
            text = BitFormat.bin(value),
            color = LabColors.Neon,
            fontSize = LabDimens.TextBody,
            fontFamily = FontFamily.Monospace,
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
        fontSize = LabDimens.TextTiny,
        fontWeight = FontWeight.Bold,
        letterSpacing = LabDimens.LetterSpacingSection
    )
}
