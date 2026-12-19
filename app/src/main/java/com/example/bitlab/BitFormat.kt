package com.example.bitlab

import kotlin.random.Random

/**
 * Вся работа с битами — через одно Int-значение.
 * Никаких List<Boolean> и массивов.
 */
object BitFormat {

    /** Прочитать i-й бит: (value shr i) and 1. */
    fun bit(value: Int, i: Int): Int = (value shr i) and 1

    /** Переключить i-й бит: value xor (1 shl i). */
    fun toggle(value: Int, i: Int): Int = value xor (1 shl i)

    fun dec(value: Int): String = value.toString()

    fun hex(value: Int): String =
        "0x" + value.toUInt().toString(16).uppercase().padStart(8, '0')

    /** 32 бита, сгруппированные по байтам: 00000000 00000000 ... */
    fun bin(value: Int): String {
        fun byte(shift: Int) = ((value shr shift) and 0xFF).toString(2).padStart(8, '0')
        return "${byte(24)} ${byte(16)} ${byte(8)} ${byte(0)}"
    }

    /** Поддерживаем decimal, 0x… и 0b… — удобно для уровня 2. */
    fun parse(text: String): Int? = try {
        when {
            text.startsWith("0x", ignoreCase = true) ->
                text.substring(2).toUInt(16).toInt()
            text.startsWith("0b", ignoreCase = true) ->
                text.substring(2).toUInt(2).toInt()
            else -> text.toIntOrNull()
        }
    } catch (e: NumberFormatException) {
        null
    }

    override fun equals(other: Any?): Boolean {
        return super.equals(other)
    }

    fun random(): Int = Random.nextInt()
}
