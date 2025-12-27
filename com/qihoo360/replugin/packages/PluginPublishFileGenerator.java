package com.qihoo360.replugin.packages;

import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.utils.CloseableUtils;
import com.qihoo360.replugin.utils.FileUtils;
import com.qihoo360.replugin.utils.IOUtils;
import com.qihoo360.replugin.utils.basic.SecurityUtil;
import java.io.Closeable;
import java.io.DataOutputStream;

class PluginPublishFileGenerator {
    static boolean a(String str, String str2, int i, int i2, int i3) {
        Closeable q;
        Throwable th;
        Closeable closeable = null;
        Closeable s;
        try {
            DataOutputStream dataOutputStream;
            q = FileUtils.q(new UniqueKeyTreeMap(str));
            try {
                s = FileUtils.s(new UniqueKeyTreeMap(str2));
                try {
                    dataOutputStream = new DataOutputStream(s);
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        th.printStackTrace();
                        return false;
                    } finally {
                        CloseableUtils.b(closeable);
                        CloseableUtils.b(s);
                        CloseableUtils.b(q);
                    }
                }
            } catch (Throwable th3) {
                th = th3;
                s = null;
                th.printStackTrace();
                return false;
            }
            try {
                dataOutputStream.writeInt(i);
                dataOutputStream.writeInt(i2);
                dataOutputStream.writeInt(i3);
                String d = SecurityUtil.d(str);
                if (TextUtils.isEmpty(d)) {
                    CloseableUtils.b(dataOutputStream);
                    CloseableUtils.b(s);
                    CloseableUtils.b(q);
                    return false;
                }
                dataOutputStream.writeUTF(d);
                dataOutputStream.writeInt(0);
                dataOutputStream.writeInt((int) new UniqueKeyTreeMap(str).length());
                IOUtils.a(q, dataOutputStream);
                CloseableUtils.b(dataOutputStream);
                CloseableUtils.b(s);
                CloseableUtils.b(q);
                return true;
            } catch (Throwable th4) {
                th = th4;
                closeable = dataOutputStream;
                th.printStackTrace();
                return false;
            }
        } catch (Throwable th5) {
            th = th5;
            s = null;
            q = s;
            th.printStackTrace();
            return false;
        }
    }
}