package com.example.bitlab

import com.example.bitlab.ui.theme.LabColors
import com.example.bitlab.ui.theme.LabDimens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/**
 * Уровень 2: сдвиги + ввод числа вручную (DEC, 0xHEX или 0bBIN).
 */
@Composable
fun LevelTwoScreen() {
    var value by remember { mutableStateOf(0) }
    var input by remember { mutableStateOf("0") }

    val parsed = BitFormat.parse(input)

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceXl)
    ) {
        ReadoutCard(
            value = value,
            accent = LabColors.Violet,
            caption = "УРОВЕНЬ 02 · СДВИГИ И ВВОД"
        )

        OutlinedTextField(
            value = input,
            onValueChange = { text ->
                input = text
                BitFormat.parse(text)?.let { value = it }
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Число: 13, 0x0000000D или 0b1101") },
            singleLine = true,
            isError = parsed == null,
            supportingText = {
                Text(
                    text = if (parsed == null) "Не распознал число" else "Ввод → биты мгновенно",
                    fontSize = LabDimens.TextTiny
                )
            },
            textStyle = androidx.compose.ui.text.TextStyle(
                fontFamily = FontFamily.Monospace,
                fontSize = LabDimens.TextInput
            ),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = LabColors.Violet,
                unfocusedBorderColor = LabColors.Line,
                focusedTextColor = LabColors.Text,
                unfocusedTextColor = LabColors.Text,
                cursorColor = LabColors.Violet,
                focusedLabelColor = LabColors.Violet,
                unfocusedLabelColor = LabColors.Muted
            )
        )

        Column(verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceMd)) {
            SectionLabel("СДВИГ НА 1 БИТ", LabColors.Violet)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(LabDimens.SpaceMd)
            ) {
                LabButton("<<", LabColors.Neon, { value = value shl 1 }, Modifier.weight(1f))
                LabButton(">>", LabColors.Violet, { value = value shr 1 }, Modifier.weight(1f))
                LabButton(">>>", LabColors.Amber, { value = value ushr 1 }, Modifier.weight(1f))
            }
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(LabDimens.SpaceMd)
            ) {
                LabButton("Сброс", LabColors.Rose, {
                    value = 0
                    input = "0"
                }, Modifier.weight(1f))
                LabButton("NOT", LabColors.Amber, {
                    value = value.inv()
                    input = value.toString()
                }, Modifier.weight(1f))
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceMd)) {
            SectionLabel("БИТЫ ЧИСЛА", LabColors.Violet)
            BitGrid(
                value = value,
                onBitClick = { i ->
                    value = value xor (1 shl i)
                    input = value.toString()
                },
                accent = LabColors.Violet
            )
        }
    }
}
