package com.qihoo360.loader2;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.mobilesafe.api.Tasks;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.helper.LogDebug;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PluginManager {
    private static final Pattern a = Pattern.compile("^(.*):loader([0-1])$");
    @Deprecated
    static int b;
    @Deprecated
    static int c = -1;

    static final int a(String str) {
        String str2 = "ws001";
        int i = IPluginManager.PROCESS_AUTO;
        try {
            if (TextUtils.equals(PluginContext.getPackageName(), str)) {
                if (LogDebug.a) {
                    PluginServiceManager.a(str2, "plugin process checker: default, index=0");
                }
                return -1;
            } else if (TextUtils.isEmpty(str) || !str.contains(":p")) {
                StringBuilder stringBuilder;
                Matcher matcher = a.matcher(str);
                if (matcher != null) {
                    if (matcher.matches()) {
                        MatchResult toMatchResult = matcher.toMatchResult();
                        if (toMatchResult != null) {
                            if (toMatchResult.groupCount() == 2) {
                                if (TextUtils.equals(PluginContext.getPackageName(), toMatchResult.group(1))) {
                                    i = Integer.parseInt(toMatchResult.group(2));
                                    if (LogDebug.a) {
                                        StringBuilder stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append("plugin process checker: index=");
                                        stringBuilder2.append(i);
                                        PluginServiceManager.a(str2, stringBuilder2.toString());
                                    }
                                    return i;
                                }
                                if (LogDebug.a) {
                                    stringBuilder = new StringBuilder();
                                    stringBuilder.append("plugin process checker: package name not match in=");
                                    stringBuilder.append(str);
                                    PluginServiceManager.a(str2, stringBuilder.toString());
                                }
                                return IPluginManager.PROCESS_AUTO;
                            }
                        }
                        if (LogDebug.a) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("plugin process checker: no group in=");
                            stringBuilder.append(str);
                            PluginServiceManager.a(str2, stringBuilder.toString());
                        }
                        return IPluginManager.PROCESS_AUTO;
                    }
                }
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("plugin process checker: non plugin process in=");
                    stringBuilder.append(str);
                    PluginServiceManager.a(str2, stringBuilder.toString());
                }
                return IPluginManager.PROCESS_AUTO;
            } else {
                return ((Integer) PluginProcessHost.a.get(PluginStatusController.b(str))).intValue();
            }
        } catch (Throwable th) {
            if (LogDebug.a) {
                LogDebug.b(str2, th.getMessage(), th);
            }
        }
    }

    @Deprecated
    static final void b(Context context) {
        Tasks.a();
        b = Process.myUid();
        c = a(IPC.getCurrentProcessName());
    }

    public static final boolean c() {
        int i = c;
        return i >= 0 && i < 2;
    }

    public static final boolean e(int i) {
        if (!(i == -1 || i == IPluginManager.PROCESS_AUTO)) {
            if (!d(i)) {
                return false;
            }
        }
        return true;
    }

    static final boolean d(int i) {
        return i >= 0 && i < 2;
    }
}