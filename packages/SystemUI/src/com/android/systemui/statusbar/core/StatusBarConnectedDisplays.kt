/*
 * Copyright (C) 2024 The Android Open Source Project
 * Licensed under the Apache License, Version 2.0
 */
package com.android.systemui.statusbar.core

/** Compatibility helper: status bar connected displays is always enabled on Android 17. */
@Suppress("NOTHING_TO_INLINE")
object StatusBarConnectedDisplays {
    const val FLAG_NAME = "com.android.systemui.status_bar_connected_displays"

    @JvmStatic
    inline val isEnabled: Boolean
        get() = true

    @JvmStatic
    fun isUnexpectedlyInLegacyMode() {}

    @JvmStatic
    fun unsafeAssertInNewMode() {}

    @JvmStatic
    fun assertInLegacyMode() {}
}
