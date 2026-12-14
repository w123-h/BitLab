package com.example.bitlab.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Типографика приложения. */
val Typography = Typography(
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
)

/** Все размеры приложения — только здесь. */
object LabDimens {
    // Отступы
    val SpaceXs = 4.dp
    val SpaceSm = 6.dp
    val SpaceMd = 8.dp
    val SpaceLg = 12.dp
    val SpaceXl = 16.dp
    val SpaceXxl = 18.dp
    val SpaceHuge = 20.dp

    // Скругления
    val CornerSm = 8.dp
    val CornerMd = 10.dp
    val CornerChip = 14.dp
    val CornerButton = 16.dp
    val CornerCard = 22.dp

    // Высота и границы
    val BorderThin = 1.dp
    val ButtonHeight = 56.dp
    val ChipHeight = 48.dp
    val PaddingHorizontal = 12.dp

    // Размеры текста
    val TextMicro: TextUnit = 8.sp
    val TextTiny: TextUnit = 11.sp
    val TextSmall: TextUnit = 12.sp
    val TextBody: TextUnit = 13.sp
    val TextLevelTitle: TextUnit = 14.sp
    val TextButton: TextUnit = 16.sp
    val TextInput: TextUnit = 18.sp
    val TextBitCompact: TextUnit = 15.sp
    val TextBit: TextUnit = 19.sp
    val TextTitle: TextUnit = 30.sp
    val TextValue: TextUnit = 36.sp

    // Межбуквенный интервал
    val LetterSpacingHeader = 1.2.sp
    val LetterSpacingSection = 1.4.sp
    val LetterSpacingCaption = 1.6.sp
    val LetterSpacingTitle = 2.sp
}

/** Все текстовые стили приложения — только здесь. */
object LabTextStyles {
    // Шапка
    val Title = TextStyle(
        fontWeight = FontWeight.Black,
        fontSize = LabDimens.TextTitle,
        letterSpacing = LabDimens.LetterSpacingTitle
    )
    val Subtitle = TextStyle(
        fontSize = LabDimens.TextSmall
    )
    val LevelCounter = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextLevelTitle
    )

    // Табы уровней
    val ChipNumber = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextSmall
    )
    val ChipTitle = TextStyle(
        fontSize = LabDimens.TextBody
    )
    val ChipTitleSelected = ChipTitle.copy(fontWeight = FontWeight.Bold)

    // Карточка показаний
    val ReadoutCaption = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextTiny,
        letterSpacing = LabDimens.LetterSpacingCaption
    )
    val ReadoutLabel = TextStyle(
        fontSize = LabDimens.TextTiny
    )
    val ReadoutDec = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextValue
    )
    val ReadoutHex = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = LabDimens.TextLevelTitle
    )
    val ReadoutBin = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = LabDimens.TextBody
    )

    // Секции и кнопки
    val SectionLabel = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextTiny,
        letterSpacing = LabDimens.LetterSpacingSection
    )
    val Button = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextButton
    )
    val SegmentedButton = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextSmall
    )

    // Биты
    val Bit = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextBit
    )
    val BitCompact = Bit.copy(fontSize = LabDimens.TextBitCompact)
    val BitIndex = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = LabDimens.TextMicro
    )

    // Заголовки чисел A / B / РЕЗУЛЬТАТ
    val NumberLabel = TextStyle(
        fontWeight = FontWeight.Bold,
        fontSize = LabDimens.TextBody,
        letterSpacing = LabDimens.LetterSpacingHeader
    )
    val NumberValue = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = LabDimens.TextSmall
    )

    // Ввод и подписи
    val Input = TextStyle(
        fontFamily = FontFamily.Monospace,
        fontSize = LabDimens.TextInput
    )
    val Supporting = TextStyle(
        fontSize = LabDimens.TextTiny
    )
    val Note = TextStyle(
        fontSize = LabDimens.TextSmall
    )
}
