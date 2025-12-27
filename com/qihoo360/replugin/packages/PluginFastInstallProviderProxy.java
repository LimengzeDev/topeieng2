package com.qihoo360.replugin.packages;

import android.content.ContentProviderClient;
import android.content.ContentResolver;
import android.content.Context;
import android.os.RemoteException;
import com.qihoo360.loader2.PluginUtils;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;

public class PluginFastInstallProviderProxy {
    private static final byte[] a = new byte[0];
    private static ContentProviderClient b;

    private static void a(Context context) {
        ContentProviderClient contentProviderClient = b;
        if (contentProviderClient == null) {
            synchronized (a) {
                ContentProviderClient contentProviderClient2 = b;
                if (contentProviderClient2 != null) {
                    return contentProviderClient2;
                }
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver == null) {
                    LogRelease.b("ws001", "pipp.gp: cr n");
                    return 
/*
Method generation error in method: com.qihoo360.replugin.packages.PluginFastInstallProviderProxy.a(android.content.Context):void, dex: 
jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x001e: RETURN  (0 void) in method: com.qihoo360.replugin.packages.PluginFastInstallProviderProxy.a(android.content.Context):void, dex: 
	at jadx.core.codegen.InsnGen.makeInsn(Unknown Source:86)
	at jadx.core.codegen.InsnGen.makeInsn(Unknown Source:1)
	at jadx.core.codegen.RegionGen.makeSimpleBlock(Unknown Source:46)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:6)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeRegionIndent(Unknown Source:3)
	at jadx.core.codegen.RegionGen.makeIf(Unknown Source:43)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:34)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeRegionIndent(Unknown Source:3)
	at jadx.core.codegen.RegionGen.makeSynchronizedRegion(Unknown Source:26)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:74)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeRegionIndent(Unknown Source:3)
	at jadx.core.codegen.RegionGen.makeIf(Unknown Source:43)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:34)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.RegionGen.makeSimpleRegion(Unknown Source:24)
	at jadx.core.codegen.RegionGen.makeRegion(Unknown Source:20)
	at jadx.core.codegen.MethodGen.addInstructions(Unknown Source:40)
	at jadx.core.codegen.ClassGen.addMethod(Unknown Source:103)
	at jadx.core.codegen.ClassGen.addMethods(Unknown Source:51)
	at jadx.core.codegen.ClassGen.addClassBody(Unknown Source:22)
	at jadx.core.codegen.ClassGen.addClassCode(Unknown Source:24)
	at jadx.core.codegen.ClassGen.makeClass(Unknown Source:5)
	at jadx.core.codegen.CodeGen.visit(Unknown Source:13)
	at jadx.core.ProcessClass.process(Unknown Source:71)
	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
	at jadx.api.JavaClass.decompile(Unknown Source:19)
Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Unknown type in literalToString: void
	at jadx.core.codegen.TypeGen.literalToString(Unknown Source:45)
	at jadx.core.codegen.TypeGen.literalToString(Unknown Source:8)
	at jadx.core.codegen.InsnGen.lit(Unknown Source:10)
	at jadx.core.codegen.InsnGen.addArg(Unknown Source:30)
	at jadx.core.codegen.InsnGen.makeInsnBody(Unknown Source:852)
	at jadx.core.codegen.InsnGen.makeInsn(Unknown Source:48)
	... 40 more

*/

    public static boolean b(Context context, PluginInfo pluginInfo) {
        String str = "PluginFastInstallPr";
        boolean z = true;
        if (pluginInfo.isDexExtracted()) {
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("install: Already loaded, no need to install. pi=");
                stringBuilder.append(pluginInfo);
                LogDebug.h(str, stringBuilder.toString());
            }
            return true;
        }
        void a = PluginUtils.a(context);
        if (a == null) {
            return false;
        }
        try {
            int update = a.update(PluginFastInstallProvider.b, PluginFastInstallProvider.b(pluginInfo), "inst", null);
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("install: Install. pi=");
                stringBuilder2.append(pluginInfo);
                stringBuilder2.append("; result=");
                stringBuilder2.append(update);
                LogDebug.e(str, stringBuilder2.toString());
            }
            if (update <= 0) {
                z = false;
            }
            return z;
        } catch (RemoteException e) {
            e.printStackTrace();
            return false;
        }
    }
}