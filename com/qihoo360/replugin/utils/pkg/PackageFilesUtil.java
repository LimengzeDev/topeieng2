package com.qihoo360.replugin.utils.pkg;

import android.content.Context;
import android.content.res.AssetManager;
import android.os.Build.VERSION;
import android.os.IBinder;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.PluginProviderStub;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.FileUtils;
import com.xs.utils.LocalLog;
import java.io.DataInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

public class PackageFilesUtil {
    public static void a(PluginInfo pluginInfo) {
        if (pluginInfo != null) {
            try {
                StringBuilder stringBuilder;
                File apkFile = pluginInfo.getApkFile();
                String str = "delete ";
                String str2 = "PackageFilesUtil";
                if (apkFile.exists()) {
                    FileUtils.l(apkFile);
                    if (BuildConfig.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(pluginInfo.getApkFile());
                        LocalLog.i(str2, stringBuilder.toString());
                    }
                }
                apkFile = pluginInfo.getDexFile();
                if (apkFile.exists()) {
                    FileUtils.l(apkFile);
                    if (BuildConfig.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(pluginInfo.getDexFile());
                        LocalLog.i(str2, stringBuilder.toString());
                    }
                }
                int i = VERSION.SDK_INT;
                if (i > 25) {
                    File dexParentDir = pluginInfo.getDexParentDir();
                    String o = FileUtils.o(pluginInfo.getDexFile().getAbsolutePath());
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append(o);
                    stringBuilder2.append(".vdex");
                    File file = new File(dexParentDir, stringBuilder2.toString());
                    FileUtils.l(file);
                    boolean z = BuildConfig.a;
                    if (z) {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append(str);
                        stringBuilder3.append(file);
                        LocalLog.i(str2, stringBuilder3.toString());
                    }
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append(pluginInfo.getApkFile().getAbsolutePath());
                    stringBuilder4.append(".prof");
                    File uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder4.toString());
                    FileUtils.l(uniqueKeyTreeMap);
                    if (z) {
                        StringBuilder stringBuilder5 = new StringBuilder();
                        stringBuilder5.append(str);
                        stringBuilder5.append(uniqueKeyTreeMap);
                        LocalLog.i(str2, stringBuilder5.toString());
                    }
                }
                if (i < 21) {
                    FileUtils.l(pluginInfo.getExtraOdexDir());
                    if (BuildConfig.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(pluginInfo.getExtraOdexDir());
                        LocalLog.i(str2, stringBuilder.toString());
                    }
                }
                if (pluginInfo.getNativeLibsDir().exists()) {
                    FileUtils.l(pluginInfo.getNativeLibsDir());
                    if (BuildConfig.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str);
                        stringBuilder.append(pluginInfo.getNativeLibsDir());
                        LocalLog.i(str2, stringBuilder.toString());
                    }
                }
                apkFile = new File(RePluginInternal.b().getFilesDir(), String.format("plugin_v3_%s.lock", new Object[]{pluginInfo.getApkFile().getName()}));
                FileUtils.l(apkFile);
                if (BuildConfig.a) {
                    StringBuilder stringBuilder6 = new StringBuilder();
                    stringBuilder6.append(str);
                    stringBuilder6.append(apkFile);
                    LocalLog.i(str2, stringBuilder6.toString());
                }
            } catch (IOException e) {
                e.printStackTrace();
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:47:0x0067 A:{SYNTHETIC, Splitter: B:47:0x0067} */
    /* JADX WARNING: Removed duplicated region for block: B:52:0x006f A:{Catch:{ Exception -> 0x006b }} */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x004b A:{Catch:{ all -> 0x0064 }} */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x0050 A:{SYNTHETIC, Splitter: B:34:0x0050} */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0058 A:{Catch:{ Exception -> 0x0054 }} */
    /* JADX WARNING: Missing block: B:22:0x0036, code:
            if (com.qihoo360.mobilesafe.core.BuildConfig.a == false) goto L_0x0061;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static long d(InputStream inputStream) {
        Throwable e;
        Throwable e2;
        Throwable th;
        String str = "";
        String str2 = "PackageFilesUtil";
        AbstractApkParser dataInputStream;
        try {
            dataInputStream = new DataInputStream(inputStream);
            try {
                String readLine = dataInputStream.readLine();
                if (TextUtils.isEmpty(readLine)) {
                    try {
                        dataInputStream.close();
                        if (inputStream != null) {
                            inputStream.close();
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                    return 0;
                }
                long parseLong = Long.parseLong(readLine);
                try {
                    dataInputStream.close();
                    if (inputStream != null) {
                        inputStream.close();
                    }
                } catch (Exception e4) {
                    if (BuildConfig.a) {
                        Log.e(str2, str, e4);
                    }
                }
                return parseLong;
            } catch (Exception e5) {
                e2 = e5;
                try {
                    if (BuildConfig.a) {
                    }
                    if (dataInputStream != null) {
                    }
                    if (inputStream != null) {
                    }
                    return 0;
                } catch (Throwable th2) {
                    e2 = th2;
                    if (dataInputStream != null) {
                        try {
                            dataInputStream.close();
                        } catch (Exception e42) {
                            if (BuildConfig.a) {
                                Log.e(str2, str, e42);
                            }
                            throw e2;
                        }
                    }
                    if (inputStream != null) {
                        inputStream.close();
                    }
                    throw e2;
                }
            }
        } catch (Throwable e6) {
            th = e6;
            dataInputStream = null;
            e2 = th;
            if (BuildConfig.a) {
                Log.e(str2, str, e2);
            }
            if (dataInputStream != null) {
                try {
                    dataInputStream.close();
                } catch (Exception e7) {
                    e = e7;
                    if (BuildConfig.a) {
                        Log.e(str2, str, e);
                    }
                }
            }
            if (inputStream != null) {
                inputStream.close();
            }
            return 0;
        } catch (Throwable e62) {
            th = e62;
            dataInputStream = null;
            e2 = th;
            if (dataInputStream != null) {
            }
            if (inputStream != null) {
            }
            throw e2;
        }
    }

    public static InputStream e(Context context, String str) {
        String str2 = "PackageFilesUtil";
        InputStream inputStream = null;
        if (PluginProviderStub.c(context, str) >= b(context, str)) {
            StringBuilder stringBuilder;
            try {
                inputStream = context.openFileInput(str);
                if (BuildConfig.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Opening in files directory: ");
                    stringBuilder.append(str);
                    LocalLog.i(str2, stringBuilder.toString());
                }
            } catch (Exception unused) {
                if (BuildConfig.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(" in files directory not found, skip.");
                    LocalLog.i(str2, stringBuilder.toString());
                }
            }
        }
        if (inputStream == null) {
            try {
                inputStream = context.getAssets().open(str);
                if (BuildConfig.a) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Opening in assets: ");
                    stringBuilder2.append(str);
                    LocalLog.i(str2, stringBuilder2.toString());
                }
            } catch (FileNotFoundException unused2) {
            } catch (IOException e) {
                if (BuildConfig.a) {
                    Log.w(str2, str, e);
                }
            }
        }
        return inputStream;
    }

    public static long b(Context context, String str) {
        InputStream open;
        try {
            AssetManager assets = context.getAssets();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(".timestamp");
            open = assets.open(stringBuilder.toString());
        } catch (Exception unused) {
            open = null;
        }
        return open != null ? d(open) : 0;
    }

    public static IBinder c(Context context, String str) {
        InputStream openFileInput;
        try {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(".timestamp");
            openFileInput = context.openFileInput(stringBuilder.toString());
        } catch (Exception unused) {
            openFileInput = null;
        }
        return openFileInput != null ? d(openFileInput) : 0;
    }
}