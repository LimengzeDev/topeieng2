package com.qihoo360.loader2;

import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.utils.CloseableUtils;
import com.qihoo360.replugin.utils.FileUtils;
import com.xs.utils.LocalLog;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public class PluginNativeLibsHelper {
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0099 A:{Catch:{ all -> 0x00a4 }} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean f(String str, File file) {
        Throwable th;
        String str2 = "PluginNativeLibsHelper";
        if (BuildConfig.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("install(): Start. apkp=");
            stringBuilder.append(str);
            stringBuilder.append("; nd=");
            stringBuilder.append(file.getAbsolutePath());
            Log.d(str2, stringBuilder.toString());
        }
        a(file);
        ZipFile zipFile = null;
        try {
            ZipFile uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
            try {
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                e(uniqueKeyTreeMap, hashMap, hashMap2);
                for (String str3 : hashMap2.keySet()) {
                    String c = c((Set) hashMap2.get(str3), str3);
                    if (BuildConfig.a) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("install(): Ready to extract. so=");
                        stringBuilder2.append(str3);
                        stringBuilder2.append("; sop=");
                        stringBuilder2.append(c);
                        Log.d(str2, stringBuilder2.toString());
                    }
                    if (c != null) {
                        b(uniqueKeyTreeMap, (ZipEntry) hashMap.get(c), new File(file, str3));
                    }
                }
                CloseableUtils.c(uniqueKeyTreeMap);
                return true;
            } catch (Throwable th2) {
                th = th2;
                zipFile = uniqueKeyTreeMap;
                try {
                    if (BuildConfig.a) {
                        th.printStackTrace();
                    }
                    a(file);
                    return false;
                } finally {
                    CloseableUtils.c(zipFile);
                }
            }
        } catch (Throwable th3) {
            th = th3;
            if (BuildConfig.a) {
            }
            a(file);
            return false;
        }
    }

    private static void e(ZipFile zipFile, Map<String, ZipEntry> map, Map<String, Set<String>> map2) {
        Enumeration entries = zipFile.entries();
        while (entries.hasMoreElements()) {
            ZipEntry zipEntry = (ZipEntry) entries.nextElement();
            String name = zipEntry.getName();
            if (!name.contains("../")) {
                if (name.startsWith("lib/") && !zipEntry.isDirectory()) {
                    map.put(name, zipEntry);
                    String name2 = new UniqueKeyTreeMap(name).getName();
                    Set set = (Set) map2.get(name2);
                    if (set == null) {
                        set = new TreeSet();
                        map2.put(name2, set);
                    }
                    set.add(name);
                }
            }
        }
    }

    private static String c(Set<String> set, String str) {
        if (set != null) {
            if (set.size() > 0) {
                boolean b = VMRuntimeCompat.b();
                String[] strArr = b ? BuildCompat.c : BuildCompat.b;
                String d = d(set, str, strArr);
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("findSoPathForAbis: Find so path. name=");
                    stringBuilder.append(str);
                    stringBuilder.append("; list=");
                    stringBuilder.append(d);
                    stringBuilder.append("; Host-is-64bit?=");
                    stringBuilder.append(b);
                    stringBuilder.append("; abis=");
                    stringBuilder.append(Arrays.toString(strArr));
                    PluginServiceManager.a("PluginNativeLibsHelper", stringBuilder.toString());
                }
                return d;
            }
        }
        return null;
    }

    private static void b(ZipFile zipFile, ZipEntry zipEntry, File file) throws IOException {
        Throwable th;
        Closeable inputStream;
        try {
            inputStream = zipFile.getInputStream(zipEntry);
            try {
                FileUtils.g(inputStream, file);
                if (BuildConfig.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("extractFile(): Success! fn=");
                    stringBuilder.append(file.getName());
                    LocalLog.i("PluginNativeLibsHelper", stringBuilder.toString());
                }
                CloseableUtils.b(inputStream);
            } catch (Throwable th2) {
                th = th2;
                CloseableUtils.b(inputStream);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
            CloseableUtils.b(inputStream);
            throw th;
        }
    }

    private static String d(Set<String> set, String str, String[] strArr) {
        Arrays.sort(strArr);
        for (String str2 : set) {
            String str3 = "";
            String replaceFirst = str2.replaceFirst("lib/", str3);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("/");
            stringBuilder.append(str);
            replaceFirst = replaceFirst.replace(stringBuilder.toString(), str3);
            if (!TextUtils.isEmpty(replaceFirst) && Arrays.binarySearch(strArr, replaceFirst) >= 0) {
                return str2;
            }
        }
        return null;
    }

    public static void a(File file) {
        if (file.exists()) {
            try {
                FileUtils.l(file);
            } catch (IOException e) {
                e.printStackTrace();
            } catch (IllegalArgumentException e2) {
                e2.printStackTrace();
            }
        }
    }
}