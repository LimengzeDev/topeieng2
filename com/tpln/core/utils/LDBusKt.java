package com.tpln.core.utils

import android.os.Looper
import kotlin.jvm.internal.Intrinsics

public fun isMainThread(): Boolean {
   return Intrinsics.b(Looper.getMainLooper().getThread(), Thread.currentThread());
}

