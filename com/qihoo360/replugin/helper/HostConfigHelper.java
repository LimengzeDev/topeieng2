package com.qihoo360.replugin.helper;

import com.qihoo360.replugin.utils.ReflectUtils;

public class HostConfigHelper {
    private static Class<?> a = null;
    public static boolean b = true;
    public static String c = ":GuardService";
    public static int d = 2;
    public static int e = 2;
    public static int f = 2;
    public static int g = 3;
    public static int h = 6;
    public static int i = 2;
    public static int j = 3;
    public static int k = 2;
    public static int l = 2;
    public static boolean m = false;
    public static int n = 10;
    public static int o = 12;

    private static <T> T b(String str) throws NoSuchFieldException {
        try {
            return ReflectUtils.i(a, str);
        } catch (IllegalAccessException e) {
            throw new IllegalStateException(e);
        }
    }

    /*  JADX ERROR: NullPointerException in pass: BlockSplitter
        java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    static {
        /*
        r0 = "com.qihoo360.replugin.gen.RePluginHostConfig";	 Catch:{ ClassNotFoundException -> 0x0008 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ ClassNotFoundException -> 0x0008 }
        a = r0;	 Catch:{ ClassNotFoundException -> 0x0008 }
    L_0x0008:
        r0 = "PERSISTENT_ENABLE";	 Catch:{ NoSuchFieldException -> 0x0016 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x0016 }
        r0 = (java.lang.Boolean) r0;	 Catch:{ NoSuchFieldException -> 0x0016 }
        r0 = r0.booleanValue();	 Catch:{ NoSuchFieldException -> 0x0016 }
        b = r0;	 Catch:{ NoSuchFieldException -> 0x0016 }
    L_0x0016:
        r0 = "PERSISTENT_NAME";	 Catch:{ NoSuchFieldException -> 0x0020 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x0020 }
        r0 = (java.lang.String) r0;	 Catch:{ NoSuchFieldException -> 0x0020 }
        c = r0;	 Catch:{ NoSuchFieldException -> 0x0020 }
    L_0x0020:
        r0 = "ACTIVITY_PIT_USE_APPCOMPAT";	 Catch:{ NoSuchFieldException -> 0x002e }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x002e }
        r0 = (java.lang.Boolean) r0;	 Catch:{ NoSuchFieldException -> 0x002e }
        r0 = r0.booleanValue();	 Catch:{ NoSuchFieldException -> 0x002e }
        m = r0;	 Catch:{ NoSuchFieldException -> 0x002e }
    L_0x002e:
        r0 = "ACTIVITY_PIT_COUNT_TS_STANDARD";	 Catch:{ NoSuchFieldException -> 0x003c }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x003c }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x003c }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x003c }
        d = r0;	 Catch:{ NoSuchFieldException -> 0x003c }
    L_0x003c:
        r0 = "ACTIVITY_PIT_COUNT_TS_SINGLE_TOP";	 Catch:{ NoSuchFieldException -> 0x004a }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x004a }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x004a }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x004a }
        e = r0;	 Catch:{ NoSuchFieldException -> 0x004a }
    L_0x004a:
        r0 = "ACTIVITY_PIT_COUNT_TS_SINGLE_TASK";	 Catch:{ NoSuchFieldException -> 0x0058 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x0058 }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x0058 }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x0058 }
        f = r0;	 Catch:{ NoSuchFieldException -> 0x0058 }
    L_0x0058:
        r0 = "ACTIVITY_PIT_COUNT_TS_SINGLE_INSTANCE";	 Catch:{ NoSuchFieldException -> 0x0066 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x0066 }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x0066 }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x0066 }
        g = r0;	 Catch:{ NoSuchFieldException -> 0x0066 }
    L_0x0066:
        r0 = "ACTIVITY_PIT_COUNT_NTS_STANDARD";	 Catch:{ NoSuchFieldException -> 0x0074 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x0074 }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x0074 }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x0074 }
        h = r0;	 Catch:{ NoSuchFieldException -> 0x0074 }
    L_0x0074:
        r0 = "ACTIVITY_PIT_COUNT_NTS_SINGLE_TOP";	 Catch:{ NoSuchFieldException -> 0x0082 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x0082 }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x0082 }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x0082 }
        i = r0;	 Catch:{ NoSuchFieldException -> 0x0082 }
    L_0x0082:
        r0 = "ACTIVITY_PIT_COUNT_NTS_SINGLE_TASK";	 Catch:{ NoSuchFieldException -> 0x0090 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x0090 }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x0090 }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x0090 }
        j = r0;	 Catch:{ NoSuchFieldException -> 0x0090 }
    L_0x0090:
        r0 = "ACTIVITY_PIT_COUNT_NTS_SINGLE_INSTANCE";	 Catch:{ NoSuchFieldException -> 0x009e }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x009e }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x009e }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x009e }
        k = r0;	 Catch:{ NoSuchFieldException -> 0x009e }
    L_0x009e:
        r0 = "ACTIVITY_PIT_COUNT_TASK";	 Catch:{ NoSuchFieldException -> 0x00ac }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x00ac }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x00ac }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x00ac }
        l = r0;	 Catch:{ NoSuchFieldException -> 0x00ac }
    L_0x00ac:
        r0 = "ADAPTER_COMPATIBLE_VERSION";	 Catch:{ NoSuchFieldException -> 0x00ba }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x00ba }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x00ba }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x00ba }
        n = r0;	 Catch:{ NoSuchFieldException -> 0x00ba }
    L_0x00ba:
        r0 = "ADAPTER_CURRENT_VERSION";	 Catch:{ NoSuchFieldException -> 0x00c8 }
        r0 = com.qihoo360.loader2.PluginStatusController.b(r0);	 Catch:{ NoSuchFieldException -> 0x00c8 }
        r0 = (java.lang.Integer) r0;	 Catch:{ NoSuchFieldException -> 0x00c8 }
        r0 = r0.intValue();	 Catch:{ NoSuchFieldException -> 0x00c8 }
        o = r0;	 Catch:{ NoSuchFieldException -> 0x00c8 }
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.replugin.helper.HostConfigHelper.<clinit>():void");
    }

    public static void a() {
    }
}