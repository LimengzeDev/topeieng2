package s.h.e.l.l;

import android.app.Application;
import android.content.Context;
import android.os.Build;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import com.qihoo360.replugin.ext.parser.ApkParser;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.CheckedInputStream;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

public final class S extends Application {
    public static String f = null;
    public static boolean l = false;
    public static boolean m = true;
    public static Application n = null;
    public static String p = null;

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0027 A:{SYNTHETIC, Splitter: B:14:0x0027} */
    /* JADX WARNING: Removed duplicated region for block: B:39:? A:{SYNTHETIC, RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x002c A:{SYNTHETIC, Splitter: B:17:0x002c} */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0036 A:{SYNTHETIC, Splitter: B:23:0x0036} */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x003b A:{SYNTHETIC, Splitter: B:26:0x003b} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static {
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null == null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null == null) {
            }
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040 A:{SYNTHETIC, Splitter: B:21:0x0040} */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0045 A:{SYNTHETIC, Splitter: B:24:0x0045} */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x002b A:{Catch:{ Exception -> 0x0058 }} */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x004f A:{SYNTHETIC, Splitter: B:30:0x004f} */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0054 A:{SYNTHETIC, Splitter: B:33:0x0054} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static String a() {
        Object obj;
        String str;
        Field declaredField;
        Throwable th;
        Object obj2 = null;
        Object obj3;
        try {
            obj = new Object();
            try {
                obj3 = new Object();
                if (obj != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e5) {
                    }
                }
                str = "armeabi";
                declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
                declaredField.setAccessible(true);
                obj = declaredField.get(null);
                if (obj == null) {
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj = null;
            if (obj != null) {
            }
            if (null != null) {
            }
            str = "armeabi";
            declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
            if (obj == null) {
            }
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        str = "armeabi";
        try {
            declaredField = Build.class.getDeclaredField("SUPPORTED_ABIS");
            declaredField.setAccessible(true);
            obj = declaredField.get(null);
            return (obj == null && Arrays.toString((String[]) obj).contains("x86")) ? "x86" : str;
        } catch (Exception e9) {
            try {
                Method declaredMethod = Build.class.getDeclaredMethod("getString", new Class[]{String.class});
                declaredMethod.setAccessible(true);
                return (String) declaredMethod.invoke(null, new Object[]{"ro.product.cpu.abi"});
            } catch (Exception e10) {
                return str;
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x007b A:{SYNTHETIC, Splitter: B:28:0x007b} */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0080 A:{SYNTHETIC, Splitter: B:31:0x0080} */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x008a A:{SYNTHETIC, Splitter: B:37:0x008a} */
    /* JADX WARNING: Removed duplicated region for block: B:40:0x008f A:{SYNTHETIC, Splitter: B:40:0x008f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(String str) throws IOException {
        String format;
        String format2;
        File postcard;
        File postcard2;
        ZipFile uniqueKeyTreeMap;
        ZipEntry entry;
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                format = String.format("assets/ijm_lib/%s/libexec.so", new Object[]{str});
                format2 = String.format("assets/ijm_lib/%s/libexecmain.so", new Object[]{str});
                postcard = new Postcard(p, "libexec.so");
                postcard2 = new Postcard(p, "libexecmain.so");
                uniqueKeyTreeMap = new UniqueKeyTreeMap(f);
                entry = uniqueKeyTreeMap.getEntry(format);
                c(uniqueKeyTreeMap, entry, postcard);
                if (m) {
                }
                uniqueKeyTreeMap.close();
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            format = String.format("assets/ijm_lib/%s/libexec.so", new Object[]{str});
            format2 = String.format("assets/ijm_lib/%s/libexecmain.so", new Object[]{str});
            postcard = new Postcard(p, "libexec.so");
            postcard2 = new Postcard(p, "libexecmain.so");
            uniqueKeyTreeMap = new UniqueKeyTreeMap(f);
            entry = uniqueKeyTreeMap.getEntry(format);
            c(uniqueKeyTreeMap, entry, postcard);
            if (m) {
            }
            uniqueKeyTreeMap.close();
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        format = String.format("assets/ijm_lib/%s/libexec.so", new Object[]{str});
        format2 = String.format("assets/ijm_lib/%s/libexecmain.so", new Object[]{str});
        postcard = new Postcard(p, "libexec.so");
        postcard2 = new Postcard(p, "libexecmain.so");
        uniqueKeyTreeMap = new UniqueKeyTreeMap(f);
        entry = uniqueKeyTreeMap.getEntry(format);
        if (!(entry == null || entry.getCrc() == g(postcard))) {
            c(uniqueKeyTreeMap, entry, postcard);
        }
        if (m) {
            entry = uniqueKeyTreeMap.getEntry(format2);
            if (!(entry == null || entry.getCrc() == g(postcard2))) {
                c(uniqueKeyTreeMap, entry, postcard2);
            }
        }
        uniqueKeyTreeMap.close();
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0020 A:{Catch:{ IOException -> 0x0063 }} */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x003b A:{SYNTHETIC} */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0046 A:{SYNTHETIC, Splitter: B:22:0x0046} */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004b A:{SYNTHETIC, Splitter: B:25:0x004b} */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0020 A:{Catch:{ IOException -> 0x0063 }} */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x003b A:{SYNTHETIC} */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0055 A:{SYNTHETIC, Splitter: B:31:0x0055} */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005a A:{SYNTHETIC, Splitter: B:34:0x005a} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void c(ZipFile zipFile, ZipEntry zipEntry, File file) {
        InputStream inputStream;
        FileOutputStream apkParser;
        byte[] bArr;
        int read;
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                if (!file.getParentFile().exists()) {
                }
                inputStream = zipFile.getInputStream(zipEntry);
                apkParser = new ApkParser(file);
                bArr = new byte[1024];
                while (true) {
                    read = inputStream.read(bArr);
                    if (read == -1) {
                    }
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            if (file.getParentFile().exists()) {
            }
            inputStream = zipFile.getInputStream(zipEntry);
            apkParser = new ApkParser(file);
            bArr = new byte[1024];
            while (true) {
                read = inputStream.read(bArr);
                if (read == -1) {
                }
            }
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        try {
            if (file.getParentFile().exists()) {
                file.getParentFile().mkdirs();
            }
            inputStream = zipFile.getInputStream(zipEntry);
            apkParser = new ApkParser(file);
            bArr = new byte[1024];
            while (true) {
                read = inputStream.read(bArr);
                if (read == -1) {
                    inputStream.close();
                    apkParser.close();
                    return;
                }
                apkParser.write(bArr, 0, read);
            }
        } catch (IOException e9) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x006a A:{SYNTHETIC, Splitter: B:53:0x006a} */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x006f A:{SYNTHETIC, Splitter: B:56:0x006f} */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0079 A:{SYNTHETIC, Splitter: B:62:0x0079} */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x007e A:{SYNTHETIC, Splitter: B:65:0x007e} */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x006a A:{SYNTHETIC, Splitter: B:53:0x006a} */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x006f A:{SYNTHETIC, Splitter: B:56:0x006f} */
    /* JADX WARNING: Removed duplicated region for block: B:62:0x0079 A:{SYNTHETIC, Splitter: B:62:0x0079} */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x007e A:{SYNTHETIC, Splitter: B:65:0x007e} */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0023 A:{SYNTHETIC, Splitter: B:17:0x0023} */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0028 A:{SYNTHETIC, Splitter: B:20:0x0028} */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x003b  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x0032 A:{SYNTHETIC, Splitter: B:26:0x0032} */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0037 A:{SYNTHETIC, Splitter: B:29:0x0037} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long g(File file) {
        Throwable th;
        Object obj;
        AbstractApkParser abstractApkParser;
        long j = 0;
        AbstractApkParser abstractApkParser2 = null;
        Object obj2 = null;
        Object obj3;
        try {
            obj3 = new Object();
            try {
                Object obj4 = new Object();
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj4 != null) {
                    try {
                        obj4.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj3 != null) {
                }
                if (null != null) {
                }
                if (file.exists()) {
                }
                return j;
            } catch (Throwable th2) {
                th = th2;
                if (obj3 != null) {
                }
                if (null != null) {
                }
                throw th;
            }
        } catch (Exception e4) {
            obj3 = null;
            if (obj3 != null) {
                try {
                    obj3.hashCode();
                } catch (Exception e5) {
                }
            }
            if (null != null) {
                try {
                    obj2.hashCode();
                } catch (Exception e6) {
                }
            }
            if (file.exists()) {
            }
            return j;
        } catch (Throwable th3) {
            th = th3;
            obj3 = null;
            if (obj3 != null) {
                try {
                    obj3.hashCode();
                } catch (Exception e7) {
                }
            }
            if (null != null) {
                try {
                    obj2.hashCode();
                } catch (Exception e8) {
                }
            }
            throw th;
        }
        if (file.exists()) {
            CRC32 crc32 = new CRC32();
            AbstractApkParser apkParser;
            try {
                apkParser = new ApkParser(file);
                try {
                    CheckedInputStream checkedInputStream = new CheckedInputStream(apkParser, crc32);
                    try {
                        do {
                        } while (checkedInputStream.read(new byte[1024]) != -1);
                        j = crc32.getValue();
                        if (apkParser != null) {
                            try {
                                apkParser.close();
                            } catch (IOException e9) {
                            }
                        }
                        if (checkedInputStream != null) {
                            try {
                                checkedInputStream.close();
                            } catch (IOException e10) {
                            }
                        }
                    } catch (Exception e11) {
                        obj = checkedInputStream;
                        abstractApkParser = apkParser;
                        if (abstractApkParser != null) {
                        }
                        if (abstractApkParser2 != null) {
                        }
                        return j;
                    } catch (Throwable th4) {
                        th = th4;
                        obj = checkedInputStream;
                        if (apkParser != null) {
                        }
                        if (abstractApkParser2 != null) {
                        }
                        throw th;
                    }
                } catch (Exception e12) {
                    abstractApkParser = apkParser;
                    if (abstractApkParser != null) {
                    }
                    if (abstractApkParser2 != null) {
                    }
                    return j;
                } catch (Throwable th5) {
                    th = th5;
                    if (apkParser != null) {
                    }
                    if (abstractApkParser2 != null) {
                    }
                    throw th;
                }
            } catch (Exception e13) {
                abstractApkParser = null;
                if (abstractApkParser != null) {
                    try {
                        abstractApkParser.close();
                    } catch (IOException e14) {
                    }
                }
                if (abstractApkParser2 != null) {
                    try {
                        abstractApkParser2.close();
                    } catch (IOException e15) {
                    }
                }
                return j;
            } catch (Throwable th6) {
                th = th6;
                apkParser = null;
                if (apkParser != null) {
                    try {
                        apkParser.close();
                    } catch (IOException e16) {
                    }
                }
                if (abstractApkParser2 != null) {
                    try {
                        abstractApkParser2.close();
                    } catch (IOException e17) {
                    }
                }
                throw th;
            }
        }
        return j;
    }

    /* JADX WARNING: Removed duplicated region for block: B:39:0x0050 A:{SYNTHETIC, Splitter: B:39:0x0050} */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x002e A:{SYNTHETIC, EDGE_INSN: B:73:0x002e->B:17:0x002e ?: BREAK  , EDGE_INSN: B:73:0x002e->B:17:0x002e ?: BREAK  } */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0030 A:{SYNTHETIC, Splitter: B:18:0x0030} */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0038 A:{SYNTHETIC, Splitter: B:24:0x0038} */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x003d A:{SYNTHETIC, Splitter: B:27:0x003d} */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0050 A:{SYNTHETIC, Splitter: B:39:0x0050} */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x002e A:{SYNTHETIC, EDGE_INSN: B:73:0x002e->B:17:0x002e ?: BREAK  , EDGE_INSN: B:73:0x002e->B:17:0x002e ?: BREAK  , EDGE_INSN: B:73:0x002e->B:17:0x002e ?: BREAK  } */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0030 A:{SYNTHETIC, Splitter: B:18:0x0030} */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0047 A:{SYNTHETIC, Splitter: B:33:0x0047} */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x004c A:{SYNTHETIC, Splitter: B:36:0x004c} */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x0077 A:{SYNTHETIC, Splitter: B:55:0x0077} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static boolean il() {
        boolean z;
        AbstractApkParser bufferedReader;
        String readLine;
        Throwable th;
        AbstractApkParser abstractApkParser = null;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                }
                if (null != null) {
                }
                z = false;
                bufferedReader = new BufferedReader(new InputStreamReader(new UniqueKeyTreeMap("/proc/self/maps")));
                do {
                    try {
                        readLine = bufferedReader.readLine();
                        if (readLine == null) {
                        }
                    } catch (Exception e4) {
                        abstractApkParser = bufferedReader;
                    } catch (Throwable th2) {
                        th = th2;
                        if (bufferedReader != null) {
                        }
                        throw th;
                    }
                } while (!readLine.contains("/bin/linker64"));
                z = true;
                if (bufferedReader != null) {
                }
                return z;
            } catch (Throwable th3) {
                Throwable th4 = th3;
                obj3 = obj2;
                th = th4;
                if (obj3 != null) {
                }
                if (null != null) {
                }
                throw th;
            }
        } catch (Exception e5) {
            obj2 = null;
            if (obj2 != null) {
                try {
                    obj2.hashCode();
                } catch (Exception e6) {
                }
            }
            if (null != null) {
                try {
                    obj.hashCode();
                } catch (Exception e7) {
                }
            }
            z = false;
            bufferedReader = new BufferedReader(new InputStreamReader(new UniqueKeyTreeMap("/proc/self/maps")));
            do {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                }
            } while (!readLine.contains("/bin/linker64"));
            z = true;
            if (bufferedReader != null) {
            }
            return z;
        } catch (Throwable th5) {
            th = th5;
            obj3 = null;
            if (obj3 != null) {
                try {
                    obj3.hashCode();
                } catch (Exception e8) {
                }
            }
            if (null != null) {
                try {
                    obj.hashCode();
                } catch (Exception e9) {
                }
            }
            throw th;
        }
        z = false;
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(new UniqueKeyTreeMap("/proc/self/maps")));
            do {
                readLine = bufferedReader.readLine();
                if (readLine == null) {
                    break;
                } else if (readLine.contains("/lib64/libart.so") || readLine.contains("/lib64/libaoc.so")) {
                    z = true;
                }
            } while (!readLine.contains("/bin/linker64"));
            z = true;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e10) {
                }
            }
        } catch (Exception e11) {
            if (abstractApkParser != null) {
                try {
                    abstractApkParser.close();
                } catch (IOException e12) {
                }
            }
            return z;
        } catch (Throwable th6) {
            th = th6;
            bufferedReader = null;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e13) {
                }
            }
            throw th;
        }
        return z;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x001a A:{Catch:{ Exception -> 0x0076 }} */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028 A:{Catch:{ Exception -> 0x0076 }} */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0058 A:{SYNTHETIC, Splitter: B:29:0x0058} */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x005d A:{SYNTHETIC, Splitter: B:32:0x005d} */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x001a A:{Catch:{ Exception -> 0x0076 }} */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028 A:{Catch:{ Exception -> 0x0076 }} */
    /* JADX WARNING: Removed duplicated region for block: B:63:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0040 A:{Catch:{ Exception -> 0x0076 }} */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x0085  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x008b  */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x0067 A:{SYNTHETIC, Splitter: B:38:0x0067} */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x006c A:{SYNTHETIC, Splitter: B:41:0x006c} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void l(Context context) {
        String a;
        String ld;
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                if (p == null) {
                }
                if (f == null) {
                }
                a = a();
                ld = ld(context);
                if (ld.equals("")) {
                }
                if (ld == null) {
                }
                if (il()) {
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            if (p == null) {
            }
            if (f == null) {
            }
            a = a();
            ld = ld(context);
            if (ld.equals("")) {
            }
            if (ld == null) {
            }
            if (il()) {
            }
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        try {
            if (p == null) {
                p = context.getFilesDir().getAbsolutePath();
            }
            if (f == null) {
                f = context.getPackageCodePath();
            }
            a = a();
            ld = ld(context);
            if (ld.equals("")) {
                ld = a;
            }
            if (ld == null && ld.contains("x86")) {
                if (il()) {
                    c("x86_64");
                } else {
                    c("x86");
                }
            } else if (il()) {
                c("arm64-v8a");
            } else {
                c("armeabi");
            }
        } catch (Exception e9) {
            try {
                c("armeabi");
            } catch (Exception e10) {
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:31:0x0037 A:{SYNTHETIC, Splitter: B:31:0x0037} */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A:{SYNTHETIC, RETURN, ORIG_RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x001f A:{SYNTHETIC, Splitter: B:16:0x001f} */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0024 A:{SYNTHETIC, Splitter: B:19:0x0024} */
    /* JADX WARNING: Removed duplicated region for block: B:50:? A:{SYNTHETIC, RETURN, ORIG_RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0037 A:{SYNTHETIC, Splitter: B:31:0x0037} */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x002e A:{SYNTHETIC, Splitter: B:25:0x002e} */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0033 A:{SYNTHETIC, Splitter: B:28:0x0033} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static String ld(Context context) {
        String str;
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                str = "";
                if (context == null) {
                }
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            str = "";
            if (context == null) {
            }
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        str = "";
        if (context == null) {
            return str;
        }
        try {
            InputStream open = context.getAssets().open("images/icon_max_data_encrypted_xxxxx.png");
            if (open == null) {
                return str;
            }
            open.close();
            byte[] bArr = new byte[20];
            FileInputStream apkParser = new ApkParser(new UniqueKeyTreeMap("/system/bin/linker"));
            if (apkParser == null) {
                return str;
            }
            apkParser.read(bArr);
            apkParser.close();
            switch (bArr[18]) {
                case (byte) 3:
                    return "x86";
                case (byte) 40:
                    return "armeabi";
                default:
                    return str;
            }
        } catch (Exception e9) {
            return str;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0053 A:{SYNTHETIC, Splitter: B:16:0x0053} */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0058 A:{SYNTHETIC, Splitter: B:19:0x0058} */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0062 A:{SYNTHETIC, Splitter: B:25:0x0062} */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0067 A:{SYNTHETIC, Splitter: B:28:0x0067} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void sp() {
        Method declaredMethod;
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                declaredMethod = Class.forName("com.ijm.dataencryption.DETool").getDeclaredMethod("loadDEso", new Class[]{String.class, String.class, String.class});
                declaredMethod.setAccessible(true);
                declaredMethod.invoke(null, new Object[]{f, p, "com.ReadApp.client"});
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            declaredMethod = Class.forName("com.ijm.dataencryption.DETool").getDeclaredMethod("loadDEso", new Class[]{String.class, String.class, String.class});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, new Object[]{f, p, "com.ReadApp.client"});
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        try {
            declaredMethod = Class.forName("com.ijm.dataencryption.DETool").getDeclaredMethod("loadDEso", new Class[]{String.class, String.class, String.class});
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(null, new Object[]{f, p, "com.ReadApp.client"});
        } catch (Exception e9) {
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x002b A:{SYNTHETIC, Splitter: B:16:0x002b} */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x0030 A:{SYNTHETIC, Splitter: B:19:0x0030} */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x003a A:{SYNTHETIC, Splitter: B:25:0x003a} */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x003f A:{SYNTHETIC, Splitter: B:28:0x003f} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    protected void attachBaseContext(Context context) {
        Throwable th;
        super.attachBaseContext(context);
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                l(context);
                N.l(this, "com.ReadApp.client");
                N.r(this, "com.readapp.newreadappeng.application.GlobalApplication");
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            l(context);
            N.l(this, "com.ReadApp.client");
            N.r(this, "com.readapp.newreadappeng.application.GlobalApplication");
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        l(context);
        N.l(this, "com.ReadApp.client");
        N.r(this, "com.readapp.newreadappeng.application.GlobalApplication");
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:19:0x002c A:{SYNTHETIC, Splitter: B:19:0x002c} */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0031 A:{SYNTHETIC, Splitter: B:22:0x0031} */
    /* JADX WARNING: Removed duplicated region for block: B:13:0x001f  */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x003b A:{SYNTHETIC, Splitter: B:28:0x003b} */
    /* JADX WARNING: Removed duplicated region for block: B:31:0x0040 A:{SYNTHETIC, Splitter: B:31:0x0040} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean onCreate() {
        Throwable th;
        Object obj = null;
        Object obj2;
        Object obj3;
        try {
            obj2 = new Object();
            try {
                obj3 = new Object();
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e) {
                    }
                }
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e2) {
                    }
                }
            } catch (Exception e3) {
                if (obj2 != null) {
                    try {
                        obj2.hashCode();
                    } catch (Exception e4) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e5) {
                    }
                }
                N.ra(this, "com.readapp.newreadappeng.application.GlobalApplication");
                if (n != null) {
                }
                super.onCreate();
                return;
            } catch (Throwable th2) {
                Throwable th3 = th2;
                obj3 = obj2;
                th = th3;
                if (obj3 != null) {
                    try {
                        obj3.hashCode();
                    } catch (Exception e6) {
                    }
                }
                if (null != null) {
                    try {
                        obj.hashCode();
                    } catch (Exception e7) {
                    }
                }
                throw th;
            }
        } catch (Exception e8) {
            obj2 = null;
            if (obj2 != null) {
            }
            if (null != null) {
            }
            N.ra(this, "com.readapp.newreadappeng.application.GlobalApplication");
            if (n != null) {
            }
            super.onCreate();
            return;
        } catch (Throwable th4) {
            th = th4;
            obj3 = null;
            if (obj3 != null) {
            }
            if (null != null) {
            }
            throw th;
        }
        N.ra(this, "com.readapp.newreadappeng.application.GlobalApplication");
        if (n != null) {
            n.onCreate();
        }
        super.onCreate();
        return;
    }
}