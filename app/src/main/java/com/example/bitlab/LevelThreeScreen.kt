package com.example.bitlab

import com.example.bitlab.ui.theme.LabColors
import com.example.bitlab.ui.theme.LabDimens
import com.example.bitlab.ui.theme.LabText

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class BitOp { AND, OR, XOR }

/**
 * Уровень 3: A, B и результат. Третий ряд — только для чтения.
 */
@Composable
fun LevelThreeScreen() {
    var a by remember { mutableStateOf(0x0000000D) }
    var b by remember { mutableStateOf(0x0000000B) }
    var op by remember { mutableStateOf(BitOp.AND) }

    val result = when (op) {
        BitOp.AND -> a and b
        BitOp.OR -> a or b
        BitOp.XOR -> a xor b
    }

    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceLg)
    ) {
        NumberHeader(LabText.LabelA, a, LabColors.Neon)
        BitGrid(
            value = a,
            onBitClick = { i -> a = a xor (1 shl i) },
            accent = LabColors.Neon,
            compact = true
        )

        NumberHeader(LabText.LabelB, b, LabColors.Violet)
        BitGrid(
            value = b,
            onBitClick = { i -> b = b xor (1 shl i) },
            accent = LabColors.Violet,
            compact = true
        )

        Column(verticalArrangement = Arrangement.spacedBy(LabDimens.SpaceSm)) {
            SectionLabel(LabText.OperationSection, LabColors.Amber)
            SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
                BitOp.entries.forEachIndexed { index, item ->
                    SegmentedButton(
                        selected = op == item,
                        onClick = { op = item },
                        shape = SegmentedButtonDefaults.itemShape(index, BitOp.entries.size),
                        label = {
                            Text(
                                text = item.name,
                                fontSize = LabDimens.TextSmall,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    )
                }
            }
        }

        NumberHeader(LabText.LabelResult, result, LabColors.Amber)
        BitGrid(
            value = result,
            accent = LabColors.Amber,
            compact = true
        )
    }
}

@Composable
private fun NumberHeader(label: String, value: Int, accent: androidx.compose.ui.graphics.Color) {
    androidx.compose.foundation.layout.Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically
    ) {
        Text(
            text = label,
            color = accent,
            fontSize = LabDimens.TextBody,
            fontWeight = FontWeight.Bold,
            letterSpacing = LabDimens.LetterSpacingHeader
        )
        Text(
            text = "${BitFormat.dec(value)}  ${BitFormat.hex(value)}",
            color = accent.copy(alpha = 0.85f),
            fontSize = LabDimens.TextSmall,
            fontFamily = FontFamily.Monospace
        )
    }
}
