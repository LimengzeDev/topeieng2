package com.qihoo360.loader.utils;

import android.app.Application;
import android.content.Context;
import android.util.Log;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginClassLoader;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.utils.ReflectUtils;

public class PatchClassLoaderUtils {
    public static boolean a(Application application) {
        String str = "mClassLoader";
        try {
            Context baseContext = application.getBaseContext();
            String str2 = "ws001";
            StringBuilder stringBuilder;
            if (baseContext == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("pclu.p: nf mb. ap cl=");
                stringBuilder.append(application.getClass());
                LogRelease.b(str2, stringBuilder.toString());
                return false;
            }
            Object g = ReflectUtils.g(baseContext, "mPackageInfo");
            String str3 = "pclu.p: nf mpi. mb cl=";
            if (g == null) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str3);
                stringBuilder2.append(baseContext.getClass());
                LogRelease.b(str2, stringBuilder2.toString());
                return false;
            }
            boolean z = LogDebug.a;
            String str4 = "PatchClassLoaderUtils";
            if (z) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("patch: mBase cl=");
                stringBuilder3.append(baseContext.getClass());
                stringBuilder3.append("; mPackageInfo cl=");
                stringBuilder3.append(g.getClass());
                Log.d(str4, stringBuilder3.toString());
            }
            ClassLoader classLoader = (ClassLoader) ReflectUtils.g(g, str);
            if (classLoader == null) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str3);
                stringBuilder.append(baseContext.getClass());
                stringBuilder.append("; mpi cl=");
                stringBuilder.append(g.getClass());
                LogRelease.b(str2, stringBuilder.toString());
                return false;
            }
            RePluginClassLoader createClassLoader = RePlugin.getConfig().b().createClassLoader(classLoader.getParent(), classLoader);
            ReflectUtils.m(g, str, createClassLoader);
            Thread.currentThread().setContextClassLoader(createClassLoader);
            if (z) {
                Log.d(str4, "patch: patch mClassLoader ok");
            }
            return true;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }
}