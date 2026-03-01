package com.lincollincol.hmassignment.core.ui.extensions

import androidx.annotation.ColorInt
import kotlin.random.Random

@ColorInt
fun generatePastelColor(): Int {
    val baseColor = android.graphics.Color.WHITE
    val baseRed = android.graphics.Color.red(baseColor)
    val baseGreen = android.graphics.Color.green(baseColor)
    val baseBlue = android.graphics.Color.blue(baseColor)
    val red: Int = (baseRed + Random.nextInt(256)) / 2
    val green: Int = (baseGreen + Random.nextInt(256)) / 2
    val blue: Int = (baseBlue + Random.nextInt(256)) / 2
    return android.graphics.Color.rgb(red, green, blue)
}