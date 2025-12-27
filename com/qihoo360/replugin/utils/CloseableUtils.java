package com.qihoo360.replugin.utils;

import android.database.Cursor;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.ZipFile;

public class CloseableUtils {
    public static void d(Closeable... closeableArr) {
        if (closeableArr != null) {
            for (Closeable b : closeableArr) {
                b(b);
            }
        }
    }

    public static void a(Cursor cursor) {
        if (cursor != null) {
            try {
                cursor.close();
            } catch (Exception unused) {
            }
        }
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static void c(ZipFile zipFile) {
        if (zipFile != null) {
            try {
                zipFile.close();
            } catch (Exception unused) {
            }
        }
    }
}