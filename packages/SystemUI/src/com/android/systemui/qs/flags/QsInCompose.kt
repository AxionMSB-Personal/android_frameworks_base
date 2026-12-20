/*
 * Copyright (C) 2024 The Android Open Source Project
 * Licensed under the Apache License, Version 2.0
 */
package com.android.systemui.qs.flags

/** Compatibility helper: Android 17 always uses the Compose QS UI. */
object QsInCompose {
    @JvmStatic
    inline val isEnabled: Boolean
        get() = true

    @JvmStatic
    fun isUnexpectedlyInLegacyMode() {}

    @JvmStatic
    fun assertInLegacyMode() {}
}
