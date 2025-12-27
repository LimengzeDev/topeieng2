package com.qihoo360.loader.utils;

import android.content.Context;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.utils.FileUtils;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;

public final class ProcessLocker {
    private final Context a;
    private FileOutputStream b;
    private FileChannel c;
    private FileLock d;
    private File e;

    public final synchronized void c() {
        FileLock fileLock = this.d;
        if (fileLock != null) {
            try {
                fileLock.release();
            } catch (Throwable th) {
                LogRelease.c("ws001", th.getMessage(), th);
            }
        }
        FileChannel fileChannel = this.c;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (Throwable th2) {
                LogRelease.c("ws001", th2.getMessage(), th2);
            }
        }
        FileOutputStream fileOutputStream = this.b;
        if (fileOutputStream != null) {
            try {
                fileOutputStream.close();
            } catch (Throwable th22) {
                LogRelease.c("ws001", th22.getMessage(), th22);
            }
        }
        File file = this.e;
        if (file != null && file.exists()) {
            this.e.delete();
        }
    }

    public final synchronized boolean b(int i, int i2) {
        if (this.c == null) {
            return false;
        }
        if (i <= 0) {
            i = 1;
        }
        if (i2 <= 0) {
            i2 = 1;
        }
        int i3 = 0;
        while (i3 < i) {
            try {
                FileLock tryLock = this.c.tryLock();
                this.d = tryLock;
                if (tryLock != null) {
                    return true;
                }
                if (i3 % 1000 == 0) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("wait process lock: ");
                    stringBuilder.append(i3);
                    stringBuilder.append("/");
                    stringBuilder.append(i);
                    LogRelease.d("ws001", stringBuilder.toString());
                }
                Thread.sleep((long) i2, 0);
                i3 += i2;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            } catch (Throwable th) {
                LogRelease.c("ws000", th.getMessage(), th);
                return false;
            }
        }
    }

    public ProcessLocker(Context context, String str, String str2) {
        this.a = context;
        try {
            File postcard = new Postcard(str, str2);
            this.e = postcard;
            if (!postcard.exists()) {
                FileUtils.n(this.e);
                this.e.createNewFile();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(this.e, false);
            this.b = fileOutputStream;
            this.c = fileOutputStream.getChannel();
        } catch (Throwable th) {
            LogRelease.c("ws000", th.getMessage(), th);
        }
    }

    public ProcessLocker(Context context, String str) {
        String str2 = "ws000";
        this.a = context;
        try {
            this.e = new UniqueKeyTreeMap(str);
            FileOutputStream openFileOutput = context.openFileOutput(str, 0);
            this.b = openFileOutput;
            if (openFileOutput != null) {
                this.c = openFileOutput.getChannel();
            }
            if (this.c == null) {
                LogRelease.b(str2, "channel is null");
            }
        } catch (Throwable th) {
            LogRelease.c(str2, th.getMessage(), th);
        }
    }

    public final synchronized boolean a() {
        FileChannel fileChannel = this.c;
        if (fileChannel == null) {
            return false;
        }
        try {
            FileLock tryLock = fileChannel.tryLock();
            this.d = tryLock;
            if (tryLock != null) {
                return true;
            }
        } catch (Throwable th) {
            LogRelease.c("ws000", th.getMessage(), th);
        }
        return false;
    }
}