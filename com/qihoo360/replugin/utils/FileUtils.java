package com.qihoo360.replugin.utils;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.utils.Consts;
import com.qihoo360.replugin.ext.parser.ApkParser;
import com.qihoo360.replugin.packages.RePluginInstaller;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;
import java.nio.charset.Charset;
import java.util.Objects;

public class FileUtils {
    private static void k(File file, File file2, boolean z) throws IOException {
        FileOutputStream apkParser;
        FileChannel channel;
        Throwable th;
        File file3 = file;
        File file4 = file2;
        if (file2.exists()) {
            if (file2.isDirectory()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Destination '");
                stringBuilder.append(file4);
                stringBuilder.append("' exists but is a directory");
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            }
        }
        FileInputStream apkParser2;
        try {
            apkParser2 = new ApkParser(file3);
            try {
                apkParser = new ApkParser(file4);
                try {
                    channel = apkParser2.getChannel();
                } catch (Throwable th2) {
                    th = th2;
                    channel = null;
                    CloseableUtils.d(null, apkParser, channel, apkParser2);
                    throw th;
                }
                try {
                    FileChannel channel2 = apkParser.getChannel();
                    long size = channel.size();
                    long j = 0;
                    while (j < size) {
                        long j2 = size - j;
                        j2 = channel2.transferFrom(channel, j, j2 > 31457280 ? 31457280 : j2);
                        if (j2 == 0) {
                            break;
                        }
                        j += j2;
                    }
                    CloseableUtils.d(channel2, apkParser, channel, apkParser2);
                    long length = file.length();
                    long length2 = file2.length();
                    if (length != length2) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Failed to copy full contents from '");
                        stringBuilder2.append(file3);
                        stringBuilder2.append("' to '");
                        stringBuilder2.append(file4);
                        stringBuilder2.append("' Expected length: ");
                        stringBuilder2.append(length);
                        stringBuilder2.append(" Actual: ");
                        stringBuilder2.append(length2);
                        throw new UniqueKeyTreeMap(stringBuilder2.toString());
                    } else if (z) {
                        file4.setLastModified(file.lastModified());
                    }
                } catch (Throwable th3) {
                    th = th3;
                    CloseableUtils.d(null, apkParser, channel, apkParser2);
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                apkParser = null;
                channel = apkParser;
                CloseableUtils.d(null, apkParser, channel, apkParser2);
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            apkParser2 = null;
            apkParser = apkParser2;
            channel = apkParser;
            CloseableUtils.d(null, apkParser, channel, apkParser2);
            throw th;
        }
    }

    public static void p(File file, File file2) throws IOException {
        Objects.requireNonNull(file, "Source must not be null");
        Objects.requireNonNull(file2, "Destination must not be null");
        String str = "Source '";
        StringBuilder stringBuilder;
        if (file.exists()) {
            String str2 = "' is a directory";
            if (file.isDirectory()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(file);
                stringBuilder.append(str2);
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            }
            str = "Destination '";
            if (file2.exists()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(file2);
                stringBuilder.append("' already exists");
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            } else if (file2.isDirectory()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(file2);
                stringBuilder.append(str2);
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            } else if (!file.renameTo(file2)) {
                e(file, file2);
                if (!file.delete()) {
                    j(file2);
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Failed to delete original file '");
                    stringBuilder2.append(file);
                    stringBuilder2.append("' after copy to '");
                    stringBuilder2.append(file2);
                    stringBuilder2.append("'");
                    throw new UniqueKeyTreeMap(stringBuilder2.toString());
                }
                return;
            } else {
                return;
            }
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append(file);
        stringBuilder.append("' does not exist");
        throw new UniqueKeyTreeMap(stringBuilder.toString());
    }

    public static void f(File file, File file2, boolean z) throws IOException {
        RePluginInstaller.a(file, file2);
        String str = "Source '";
        StringBuilder stringBuilder;
        if (file.isDirectory()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(file);
            stringBuilder.append("' exists but is a directory");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        } else if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(file);
            stringBuilder2.append("' and destination '");
            stringBuilder2.append(file2);
            stringBuilder2.append("' are the same");
            throw new UniqueKeyTreeMap(stringBuilder2.toString());
        } else {
            File parentFile = file2.getParentFile();
            str = "Destination '";
            if (!(parentFile == null || parentFile.mkdirs())) {
                if (!parentFile.isDirectory()) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(str);
                    stringBuilder3.append(parentFile);
                    stringBuilder3.append("' directory cannot be created");
                    throw new UniqueKeyTreeMap(stringBuilder3.toString());
                }
            }
            if (file2.exists()) {
                if (!file2.canWrite()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append(str);
                    stringBuilder.append(file2);
                    stringBuilder.append("' exists but is read-only");
                    throw new UniqueKeyTreeMap(stringBuilder.toString());
                }
            }
            k(file, file2, z);
        }
    }

    public static void d(File file, File file2, boolean z) throws IOException {
        RePluginInstaller.a(file, file2);
        String str = "Source '";
        StringBuilder stringBuilder;
        if (!file.isDirectory()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(file);
            stringBuilder.append("' exists but is not a directory");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        } else if (file.getCanonicalPath().equals(file2.getCanonicalPath())) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(str);
            stringBuilder2.append(file);
            stringBuilder2.append("' and destination '");
            stringBuilder2.append(file2);
            stringBuilder2.append("' are the same");
            throw new UniqueKeyTreeMap(stringBuilder2.toString());
        } else {
            if (file2.exists()) {
                if (!file2.canWrite()) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Destination '");
                    stringBuilder.append(file2);
                    stringBuilder.append("' exists but is read-only");
                    throw new UniqueKeyTreeMap(stringBuilder.toString());
                }
            }
            for (File file3 : file.listFiles()) {
                f(file3, new File(file2, file3.getName()), z);
            }
        }
    }

    public static FileOutputStream t(File file, boolean z) throws IOException {
        if (file.exists()) {
            String str = "File '";
            StringBuilder stringBuilder;
            if (file.isDirectory()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(file);
                stringBuilder.append("' exists but is a directory");
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            } else if (!file.canWrite()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(file);
                stringBuilder.append("' cannot be written to");
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            }
        } else {
            File parentFile = file.getParentFile();
            if (!(parentFile == null || parentFile.mkdirs())) {
                if (!parentFile.isDirectory()) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Directory '");
                    stringBuilder2.append(parentFile);
                    stringBuilder2.append("' could not be created");
                    throw new UniqueKeyTreeMap(stringBuilder2.toString());
                }
            }
        }
        return new FileOutputStream(file, z);
    }

    public static void l(File file) throws IOException {
        if (file.exists()) {
            if (file.isDirectory()) {
                i(file);
            } else {
                boolean exists = file.exists();
                if (!file.delete()) {
                    if (exists) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Unable to delete file: ");
                        stringBuilder.append(file);
                        throw new UniqueKeyTreeMap(stringBuilder.toString());
                    }
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("File does not exist: ");
                    stringBuilder2.append(file);
                    throw new UniqueKeyTreeMap(stringBuilder2.toString());
                }
            }
        }
    }

    public static void m(File file) throws IOException {
        StringBuilder stringBuilder;
        if (file.exists()) {
            if (!file.isDirectory()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("File ");
                stringBuilder.append(file);
                stringBuilder.append(" exists and is not a directory. Unable to create directory.");
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            }
        } else if (!file.mkdirs()) {
            if (!file.isDirectory()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to create directory ");
                stringBuilder.append(file);
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            }
        }
    }

    private static File[] y(File file) throws IOException {
        StringBuilder stringBuilder;
        if (!file.exists()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(file);
            stringBuilder.append(" does not exist");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        } else if (file.isDirectory()) {
            File[] listFiles = file.listFiles();
            if (listFiles != null) {
                return listFiles;
            }
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Failed to list contents of ");
            stringBuilder2.append(file);
            throw new UniqueKeyTreeMap(stringBuilder2.toString());
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(file);
            stringBuilder.append(" is not a directory");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        }
    }

    public static FileInputStream q(File file) throws IOException {
        String str = "File '";
        StringBuilder stringBuilder;
        if (!file.exists()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(file);
            stringBuilder.append("' does not exist");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        } else if (file.isDirectory()) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(file);
            stringBuilder.append("' exists but is a directory");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        } else if (file.canRead()) {
            return new ApkParser(file);
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(file);
            stringBuilder.append("' cannot be read");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        }
    }

    public static String o(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int lastIndexOf = str.lastIndexOf(Consts.DOT);
        int lastIndexOf2 = str.lastIndexOf(File.separator);
        if (lastIndexOf2 == -1) {
            if (lastIndexOf != -1) {
                str = str.substring(0, lastIndexOf);
            }
            return str;
        } else if (lastIndexOf == -1) {
            return str.substring(lastIndexOf2 + 1);
        } else {
            return lastIndexOf2 < lastIndexOf ? str.substring(lastIndexOf2 + 1, lastIndexOf) : str.substring(lastIndexOf2 + 1);
        }
    }

    public static long v(File file) {
        if (file.exists()) {
            return file.isDirectory() ? x(file) : file.length();
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(file);
            stringBuilder.append(" does not exist");
            throw new UniqueKeyTreeMap(stringBuilder.toString());
        }
    }

    public static void A(File file, String str, Charset charset, boolean z) throws IOException {
        Throwable th;
        Closeable t;
        try {
            t = t(file, z);
            try {
                IOUtils.j(str, t, charset);
                t.close();
                CloseableUtils.b(t);
            } catch (Throwable th2) {
                th = th2;
                CloseableUtils.b(t);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            t = null;
            CloseableUtils.b(t);
            throw th;
        }
    }

    public static void h(InputStream inputStream, File file) throws IOException {
        FileOutputStream s = s(file);
        try {
            IOUtils.a(inputStream, s);
            s.close();
        } finally {
            CloseableUtils.b(s);
        }
    }

    public static void i(File file) throws IOException {
        if (file.exists()) {
            b(file);
            if (!file.delete()) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Unable to delete directory ");
                stringBuilder.append(file);
                stringBuilder.append(Consts.DOT);
                throw new UniqueKeyTreeMap(stringBuilder.toString());
            }
        }
    }

    private static File a(File file, File file2) throws FileNotFoundException {
        Objects.requireNonNull(file, "Source must not be null");
        Objects.requireNonNull(file2, "Destination must not be null");
        if (file.exists()) {
            return;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Source '");
        stringBuilder.append(file);
        stringBuilder.append("' does not exist");
        throw new UniqueKeyTreeMap(stringBuilder.toString());
    }

    public static void b(File file) throws IOException {
        IOException e = null;
        for (File l : y(file)) {
            try {
                l(l);
            } catch (IOException e2) {
                e = e2;
            }
        }
        if (e != null) {
            throw e;
        }
    }

    public static String u(File file, Charset charset) throws IOException {
        Throwable th;
        Closeable q;
        try {
            q = q(file);
            try {
                String i = IOUtils.i(q, Charsets.a(charset));
                CloseableUtils.b(q);
                return i;
            } catch (Throwable th2) {
                th = th2;
                CloseableUtils.b(q);
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
            q = null;
            CloseableUtils.b(q);
            throw th;
        }
    }

    public static void g(InputStream inputStream, File file) throws IOException {
        try {
            h(inputStream, file);
        } finally {
            CloseableUtils.b(inputStream);
        }
    }

    public static InputStream r(Context context, String str) {
        AssetManager assets = context.getAssets();
        if (assets == null) {
            return null;
        }
        try {
            return assets.open(str);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }

    private static long w(File file) {
        return file.isDirectory() ? x(file) : file.length();
    }

    private static long x(File file) {
        File[] listFiles = file.listFiles();
        if (listFiles == null) {
            return 0;
        }
        long j = 0;
        for (File w : listFiles) {
            j += w(w);
            if (j < 0) {
                break;
            }
        }
        return j;
    }

    public static void n(File file) throws IOException {
        file = file.getParentFile();
        if (file != null) {
            m(file);
        }
    }

    public static void c(File file, File file2) throws IOException {
        d(file, file2, true);
    }

    public static void e(File file, File file2) throws IOException {
        f(file, file2, true);
    }

    public static FileOutputStream s(File file) throws IOException {
        return t(file, false);
    }

    public static void z(File file, String str, Charset charset) throws IOException {
        A(file, str, charset, false);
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
    public static boolean j(java.io.File r2) {
        /*
        r0 = 0;
        if (r2 != 0) goto L_0x0004;
    L_0x0003:
        return r0;
    L_0x0004:
        r1 = r2.isDirectory();	 Catch:{ Exception -> 0x000d }
        if (r1 == 0) goto L_0x000d;	 Catch:{ Exception -> 0x000d }
    L_0x000a:
        b(r2);	 Catch:{ Exception -> 0x000d }
    L_0x000d:
        r2 = r2.delete();	 Catch:{ Exception -> 0x0012 }
        return r2;
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.replugin.utils.FileUtils.j(java.io.File):boolean");
    }
}