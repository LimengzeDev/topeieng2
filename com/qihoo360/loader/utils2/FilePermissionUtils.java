package com.qihoo360.loader.utils2;

import com.qihoo360.loader2.PluginStatusController;
import com.qihoo360.replugin.utils.ReflectUtils;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class FilePermissionUtils {
    private static Class<?> a;
    private static Method b;

    public static int b(String str, int i, int i2, int i3) {
        try {
            a();
            if (b == null) {
                r7 = new Class[4];
                Class cls = Integer.TYPE;
                r7[1] = cls;
                r7[2] = cls;
                r7[3] = cls;
                b = ReflectUtils.d(a, "setPermissions", r7);
            }
            Object invoke = b.invoke(null, new Object[]{str, Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3)});
            if (invoke != null && (invoke instanceof Integer)) {
                return ((Integer) invoke).intValue();
            }
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (InvocationTargetException e2) {
            e2.printStackTrace();
        } catch (IllegalAccessException e3) {
            e3.printStackTrace();
        }
        return -1;
    }

    private static void a() throws ClassNotFoundException {
        if (a == null) {
            a = PluginStatusController.b("android.os.FileUtils");
        }
    }
}