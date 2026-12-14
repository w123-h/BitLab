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

/** Все тексты и описания интерфейса — только здесь. */
object LabText {
    // Оболочка
    const val AppTitle = "БИТ·ЛАБ"
    const val AppSubtitle = "32 бита · три уровня"
    fun levelCounter(level: Int): String = "0$level / 03"

    // Названия уровней
    const val LevelBitsTitle = "Биты"
    const val LevelShiftTitle = "Сдвиги"
    const val LevelLogicTitle = "Логика"

    // Описания уровней
    const val LevelOneCaption = "УРОВЕНЬ 01 · ОДНО INT-СОСТОЯНИЕ"
    const val LevelTwoCaption = "УРОВЕНЬ 02 · СДВИГИ И ВВОД"

    // Подписи секций
    const val BitsSection = "32 БИТА · НАЖМИ НА КВАДРАТ"
    const val ShiftSection = "СДВИГ НА 1 БИТ"
    const val NumberBitsSection = "БИТЫ ЧИСЛА"
    const val OperationSection = "ОПЕРАЦИЯ"

    // Кнопки
    const val Reset = "Сброс"
    const val Random = "Случайное"
    const val Not = "NOT"

    // Подсказки
    const val LevelOneNote = "Никаких списков и массивов — только число"
    const val NumberInputLabel = "Число: 13, 0x0000000D или 0b1101"
    const val NumberInputError = "Не распознал число"
    const val NumberInputOk = "Ввод → биты мгновенно"

    // Метки значений
    const val LabelA = "A"
    const val LabelB = "B"
    const val LabelResult = "РЕЗУЛЬТАТ"
    const val LabelDec = "DEC"
    const val LabelHex = "HEX"
    const val LabelBin = "BIN"

    fun levelNumber(number: Int): String = "0$number"
}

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
