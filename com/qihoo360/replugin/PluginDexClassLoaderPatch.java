package com.qihoo360.replugin;

import com.qihoo360.loader2.PluginManager;
import com.qihoo360.loader2.PluginStatusController;

/*  JADX ERROR: NullPointerException in pass: ReSugarCode
    java.lang.NullPointerException: Attempt to invoke interface method 'java.util.Iterator java.util.List.iterator()' on a null object reference
    	at jadx.core.dex.visitors.ReSugarCode.initClsEnumMap(Unknown Source:22)
    	at jadx.core.dex.visitors.ReSugarCode.visit(Unknown Source:0)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
    	at jadx.core.ProcessClass.process(Unknown Source:68)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
/*  JADX ERROR: NullPointerException in pass: ExtractFieldInit
    java.lang.NullPointerException: Attempt to invoke interface method 'java.util.Iterator java.util.List.iterator()' on a null object reference
    	at jadx.core.dex.visitors.ExtractFieldInit.checkStaticFieldsInit(Unknown Source:27)
    	at jadx.core.dex.visitors.ExtractFieldInit.visit(Unknown Source:22)
    	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:0)
    	at jadx.core.ProcessClass.process(Unknown Source:54)
    	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
    	at jadx.core.ProcessClass.process(Unknown Source:68)
    	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
    	at jadx.api.JavaClass.decompile(Unknown Source:19)
    */
public class PluginDexClassLoaderPatch {
    private static final String[] a = null;
    private static final String[] b = null;

    private static int a(String str) {
        for (String startsWith : a) {
            if (str.startsWith(startsWith)) {
                return 1;
            }
        }
        return 0;
    }

    private static int b(String str) {
        for (String startsWith : b) {
            if (str.startsWith(startsWith)) {
                return 1;
            }
        }
        return 0;
    }

    public static boolean c(String str) {
        if (PluginStatusController.b(str) == 0) {
            if (PluginManager.a(str) == 0) {
                return false;
            }
        }
        return true;
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: android.s.ￛﾦￛﾢￛﾨￛﾠ cannot be cast to android.s.im in method: com.qihoo360.replugin.PluginDexClassLoaderPatch.<clinit>():void, dex: 
        	at jadx.core.dex.nodes.MethodNode.load(Unknown Source:89)
        	at jadx.core.dex.nodes.ClassNode.load(Unknown Source:45)
        	at jadx.core.ProcessClass.process(Unknown Source:24)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        Caused by: java.lang.ClassCastException: android.s.ￛﾦￛﾢￛﾨￛﾠ cannot be cast to android.s.im
        	at jadx.core.dex.instructions.InsnDecoder.filledNewArray(Unknown Source:1)
        	at jadx.core.dex.instructions.InsnDecoder.decode(Unknown Source:1108)
        	at jadx.core.dex.instructions.InsnDecoder.process(Unknown Source:19)
        	at jadx.core.dex.nodes.MethodNode.load(Unknown Source:36)
        	... 6 more
        */
    static {
        /*
        // Can't load method instructions: Load method exception: android.s.ۦۢۨ۠ cannot be cast to android.s.im in method: com.qihoo360.replugin.PluginDexClassLoaderPatch.<clinit>():void, dex: 
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.replugin.PluginDexClassLoaderPatch.<clinit>():void");
    }
}