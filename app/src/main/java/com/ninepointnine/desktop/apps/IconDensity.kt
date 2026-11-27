package com.ninepointnine.desktop.apps

import kotlin.math.roundToInt

internal fun iconTargetDensityDpi(deviceDensityDpi: Int, intrinsicWidthPx: Int, targetSizePx: Int): Int {
    if (deviceDensityDpi <= 0 || intrinsicWidthPx <= 0 || targetSizePx <= 0) return deviceDensityDpi
    val scale = maxOf(1f, targetSizePx.toFloat() / intrinsicWidthPx)
    return maxOf(deviceDensityDpi, (deviceDensityDpi * scale).roundToInt())
}
