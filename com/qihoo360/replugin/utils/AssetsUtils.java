package com.qihoo360.replugin.utils;

import android.content.Context;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.PluginNativeLibsHelper;
import com.qihoo360.replugin.component.provider.PluginProviderHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class AssetsUtils {

    /* renamed from: com.qihoo360.replugin.utils.AssetsUtils$1 */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] a;

        /*  JADX ERROR: NullPointerException in pass: BlockSplitter
            java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
            	at jadx.core.ProcessClass.process(Unknown Source:68)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        static {
            /*
            r0 = com.qihoo360.replugin.utils.AssetsUtils.QuickExtractResult.values();
            r0 = r0.length;
            r0 = new int[r0];
            a = r0;
            r1 = com.qihoo360.replugin.utils.AssetsUtils.QuickExtractResult.FAIL;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0012 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0012 }
        L_0x0012:
            r0 = a;	 Catch:{ NoSuchFieldError -> 0x001d }
            r1 = com.qihoo360.replugin.utils.AssetsUtils.QuickExtractResult.EXISTED;	 Catch:{ NoSuchFieldError -> 0x001d }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001d }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001d }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001d }
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.replugin.utils.AssetsUtils.1.<clinit>():void");
        }
    }

    public enum QuickExtractResult {
        SUCCESS,
        FAIL,
        EXISTED
    }

    public static final QuickExtractResult b(Context context, String str, String str2, String str3, String str4) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append("/");
        stringBuilder.append(str3);
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder.toString());
        File parentFile = uniqueKeyTreeMap.getParentFile();
        String str5 = "ws001";
        StringBuilder stringBuilder2;
        if (parentFile.exists() || parentFile.mkdirs()) {
            if (parentFile.exists()) {
                if (parentFile.isDirectory()) {
                    if (uniqueKeyTreeMap.exists()) {
                        return QuickExtractResult.EXISTED;
                    }
                    boolean a = a(context, str, str2, str3);
                    if (LogDebug.a) {
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("create new: ");
                        stringBuilder3.append(uniqueKeyTreeMap.getPath());
                        stringBuilder3.append(a ? " ok" : " error");
                        Log.d(str5, stringBuilder3.toString());
                    }
                    if (a) {
                        return QuickExtractResult.SUCCESS;
                    }
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("a u e rc f ");
                    stringBuilder2.append(uniqueKeyTreeMap.getPath());
                    Log.e(str5, stringBuilder2.toString());
                    return QuickExtractResult.FAIL;
                }
            }
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append("can't create dir: ");
            stringBuilder2.append(parentFile.getPath());
            Log.e(str5, stringBuilder2.toString());
            return QuickExtractResult.FAIL;
        }
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append("can't create: ");
        stringBuilder2.append(parentFile.getPath());
        Log.e(str5, stringBuilder2.toString());
        return QuickExtractResult.FAIL;
    }

    public static final boolean a(Context context, String str, String str2, String str3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str2);
        stringBuilder.append("/");
        stringBuilder.append(str3);
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder.toString());
        InputStream r = FileUtils.r(context, str);
        if (r == null) {
            if (LogDebug.a) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("extractTo: Fail to open ");
                stringBuilder2.append(str);
                stringBuilder2.append("from Assets");
                PluginProviderHelper.c("ws001", stringBuilder2.toString());
            }
            return false;
        }
        boolean e;
        try {
            FileUtils.g(r, uniqueKeyTreeMap);
            e = true;
            return e;
        } catch (IOException e2) {
            e = e2;
            e.printStackTrace();
            return false;
        } finally {
            CloseableUtils.b(r);
        }
    }

    public static final boolean c(Context context, PluginInfo pluginInfo, String str, String str2, String str3) {
        int i = AnonymousClass1.a[b(context, pluginInfo.getPath(), str, str2, str3).ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append("/");
            stringBuilder.append(str2);
            File uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder.toString());
            boolean f = PluginNativeLibsHelper.f(uniqueKeyTreeMap.getAbsolutePath(), pluginInfo.getNativeLibsDir());
            if (!f) {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("a u e rc f so ");
                stringBuilder2.append(uniqueKeyTreeMap.getPath());
                LogRelease.b("ws001", stringBuilder2.toString());
                return f;
            }
        }
        return true;
    }
}