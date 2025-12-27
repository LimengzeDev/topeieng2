package com.tpln.passbook.util

import android.app.Activity
import android.content.Context
import androidx.fragment.app.Fragment

@JvmOverloads
public fun globalToastError(message: Int) {
}

@JvmOverloads
public fun globalToastError(message: String?) {
}

public fun Activity?.toastError(message: Int) {
}

@JvmOverloads
public fun Activity?.toastError(message: String?) {
}

@JvmOverloads
public fun Context?.toastError(message: Int) {
}

@JvmOverloads
public fun Context?.toastError(message: String?) {
}

public fun Fragment?.toastError(message: Int) {
}

@JvmOverloads
public fun Fragment?.toastError(message: String?) {
}

