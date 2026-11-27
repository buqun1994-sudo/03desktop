package com.ninepointnine.desktop.apps

import org.junit.Assert.assertEquals
import org.junit.Test

class IconCacheDensityTest {
    @Test
    fun requestsDensityMatchingTheDrawerBitmapSize() {
        assertEquals(309, iconTargetDensityDpi(deviceDensityDpi = 141, intrinsicWidthPx = 42, targetSizePx = 92))
    }

    @Test
    fun keepsNativeDensityWhenTheIconIsAlreadyLargeEnough() {
        assertEquals(480, iconTargetDensityDpi(deviceDensityDpi = 480, intrinsicWidthPx = 256, targetSizePx = 92))
    }

    @Test
    fun fallsBackToDeviceDensityWhenDimensionsAreInvalid() {
        assertEquals(141, iconTargetDensityDpi(deviceDensityDpi = 141, intrinsicWidthPx = 0, targetSizePx = 92))
    }
}
