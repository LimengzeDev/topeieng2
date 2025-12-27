package com.qihoo360.replugin.base;

import android.content.Context;
import android.content.Intent;
import com.qihoo360.loader2.PluginUtils;
import java.util.concurrent.Callable;

public class LocalBroadcastHelper {
    public static void a(final Context context, final Intent intent) {
        try {
            ThreadUtils.a(new Callable<Void>() {
                /* renamed from: a */
                public Void call() throws Exception {
                    PluginUtils.a(context).d(intent);
                    return null;
                }
            }, 10000);
        } catch (Throwable th) {
            RuntimeException runtimeException = new RuntimeException(th);
        }
    }
}