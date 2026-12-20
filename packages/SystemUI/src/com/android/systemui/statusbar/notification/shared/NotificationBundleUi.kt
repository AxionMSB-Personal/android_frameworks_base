/*
 * Copyright (C) 2025 The Android Open Source Project
 * Licensed under the Apache License, Version 2.0
 */
package com.android.systemui.statusbar.notification.shared

/** Compatibility helper: notification bundle UI is always enabled on Android 17. */
@Suppress("NOTHING_TO_INLINE")
object NotificationBundleUi {
    const val FLAG_NAME = "com.android.systemui.notification_bundle_ui"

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
