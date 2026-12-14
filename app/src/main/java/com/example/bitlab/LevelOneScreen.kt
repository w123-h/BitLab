package com.example.bitlab

import com.example.bitlab.ui.theme.LabColors
import com.example.bitlab.ui.theme.LabDimens
import com.example.bitlab.ui.theme.LabText

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Уровень 1: ровно одно состояние — Int.
 * Бит читается как (value shr i) and 1,
 * переключается как value = value xor (1 shl i).
 */
@Composable
fun LevelOneScreen() {
    var value: Int by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceXl)
    ) {
        ReadoutCard(
            value = value,
            accent = LabColors.Neon,
            caption = LabText.LevelOneCaption
        )

        Column(verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceMd)) {
            SectionLabel(LabText.BitsSection, LabColors.Neon)
            BitGrid(
                value = value,
                onBitClick = { i -> value = value xor (1 shl i) },
                accent = LabColors.Neon
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(LabDimens.SpaceMd)
        ) {
            LabButton(
                label = LabText.Reset,
                accent = LabColors.Rose,
                onClick = { value = 0 },
                modifier = Modifier.weight(1f)
            )
            LabButton(
                label = LabText.Random,
                accent = LabColors.Violet,
                onClick = { value = BitFormat.random() },
                modifier = Modifier.weight(1f)
            )
            LabButton(
                label = LabText.Not,
                accent = LabColors.Amber,
                onClick = { value = value.inv() },
                modifier = Modifier.weight(1f)
            )
        }

        Text(
            text = LabText.LevelOneNote,
            color = LabColors.Muted,
            fontSize = LabDimens.TextSmall
        )
    }
}
