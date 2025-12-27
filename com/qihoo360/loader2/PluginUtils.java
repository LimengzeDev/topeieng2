package com.qihoo360.loader2;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.utils.basic.SimpleArrayMap;
import com.tpln.core.utils.ThreadManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/qihoo360/loader2/PluginUtils;", "", "()V", "closeGame", "", "context", "Landroid/content/Context;", "onPluginLoadField", "packageName", "", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginUtils.kt */
public final class PluginUtils {
    @NotNull
    public static final PluginUtils a = new PluginUtils();

    /* JADX WARNING: Removed duplicated region for block: B:32:? A:{SYNTHETIC, RETURN, ORIG_RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static final void b(Context context) {
        Object obj;
        SimpleArrayMap simpleArrayMap = null;
        ActivityManager activityManager = (ActivityManager) (context != null ? context.getSystemService(IPluginManager.KEY_ACTIVITY) : null);
        if (activityManager != null) {
            simpleArrayMap = activityManager.getRunningAppProcesses();
        }
        int i = 0;
        if (simpleArrayMap != null) {
            if (!simpleArrayMap.isEmpty()) {
                obj = null;
                if (obj != null) {
                    int size = simpleArrayMap.size();
                    while (i < size) {
                        if (TextUtils.equals(((RunningAppProcessInfo) simpleArrayMap.get(i)).processName, "com.tope.engine.process") || TextUtils.equals(((RunningAppProcessInfo) simpleArrayMap.get(i)).processName, "com.ReadApp.client:p0") || TextUtils.equals(((RunningAppProcessInfo) simpleArrayMap.get(i)).processName, "com.ReadApp.client:p1") || TextUtils.equals(((RunningAppProcessInfo) simpleArrayMap.get(i)).processName, "com.ReadApp.client:p2") || TextUtils.equals(((RunningAppProcessInfo) simpleArrayMap.get(i)).processName, "com.ReadApp.client:PluginService")) {
                            Process.killProcess(((RunningAppProcessInfo) simpleArrayMap.get(i)).pid);
                        }
                        i++;
                    }
                    return;
                }
                return;
            }
        }
        obj = 1;
        if (obj != null) {
        }
    }

    private PluginUtils() {
    }

    public final void a(@Nullable Context context) {
        ThreadManager.Companion.getINSTANCE().setExecutors(new a(context));
    }
}