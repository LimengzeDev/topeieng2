package com.tpln.core.utils

import android.database.ContentObserver

private final var contentObserver: ContentObserver?

public fun installAndObserve(packageName: String, apkPath: String, autoLaunch: Boolean, onSuccess: () -> Unit, onError: () -> Unit) {
}

private fun registerContentObserver(packageName: String) {
}

public fun unInstallAndObserve(packageName: String, onSuccess: () -> Unit, onError: () -> Unit) {
}

private fun unregisterContentObserver() {
}

