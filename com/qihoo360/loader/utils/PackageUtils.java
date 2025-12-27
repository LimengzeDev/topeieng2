package com.qihoo360.loader.utils;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.qihoo360.replugin.helper.LogDebug;

public class PackageUtils {
    public static PackageInfo a(PackageManager packageManager, String str, int i) {
        try {
            return packageManager.getPackageArchiveInfo(str, i);
        } catch (Throwable th) {
            if (LogDebug.a) {
                th.printStackTrace();
            }
            return null;
        }
    }
}