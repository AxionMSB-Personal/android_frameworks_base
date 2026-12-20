/*
 * Copyright (C) 2024 The Android Open Source Project
 * Licensed under the Apache License, Version 2.0
 */
package com.android.systemui.shade.shared.flag

/** Compatibility helper: shade window goes around is always enabled on Android 17. */
@Suppress("NOTHING_TO_INLINE")
object ShadeWindowGoesAround {
    const val FLAG_NAME = "com.android.systemui.shade_window_goes_around"

    @JvmStatic
    inline val isEnabled: Boolean
        get() = true

    @JvmStatic
    fun isUnexpectedlyInLegacyMode() {}

    @JvmStatic
    fun assertInLegacyMode() {}
}
