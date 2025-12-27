package com.qihoo360.loader2;

import android.util.Log;
import com.qihoo360.loader2.IPlugin.Stub;
import com.qihoo360.replugin.RePluginInternal;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class DumpUtils {
    private static final String a = (RePluginInternal.a ? DumpUtils.class.getSimpleName() : "DumpUtils");

    public static void a(FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        void b = PluginManager.b(RePluginInternal.b());
        if (b != null) {
            try {
                String dump = Stub.a(b).dump();
                if (RePluginInternal.a) {
                    String str = a;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("dumpInfo:");
                    stringBuilder.append(dump);
                    Log.d(str, stringBuilder.toString());
                }
                if (printWriter != null) {
                    printWriter.println(dump);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }
}