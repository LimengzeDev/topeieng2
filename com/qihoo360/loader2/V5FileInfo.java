package com.qihoo360.loader2;

import android.content.Context;
import android.content.pm.PackageInfo;
import com.qihoo360.loader.utils.PackageUtils;
import com.qihoo360.loader.utils.StringUtils;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.ext.parser.ApkParser;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.CloseableUtils;
import com.qihoo360.replugin.utils.FileUtils;
import com.qihoo360.replugin.utils.basic.SecurityUtil;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.File;
import java.util.Locale;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class V5FileInfo {
    private static final Pattern d = Pattern.compile("^v-plugin-([^.-]+).jar$");
    private static final Pattern e = Pattern.compile("^plugin-s-([^.-]+).jar$");
    private static final Pattern f = Pattern.compile("^p-n-([^.-]+).jar$");
    private static final Pattern g = Pattern.compile("^p-m-([^.-]+).jar$");
    String a;
    File b;
    int c;

    /* JADX WARNING: Removed duplicated region for block: B:141:0x03be  */
    /* JADX WARNING: Removed duplicated region for block: B:140:0x03b9  */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x041b A:{Catch:{ all -> 0x042a }} */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x041b A:{Catch:{ all -> 0x042a }} */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x041b A:{Catch:{ all -> 0x042a }} */
    /* JADX WARNING: Removed duplicated region for block: B:162:0x041b A:{Catch:{ all -> 0x042a }} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    final PluginInfo d(Context context, File file, boolean z, boolean z2, boolean z3) {
        Closeable dataInputStream;
        Throwable th;
        File file2 = file;
        String str = "ws001";
        Closeable apkParser;
        try {
            Closeable closeable;
            apkParser = new ApkParser(this.b);
            try {
                dataInputStream = new DataInputStream(apkParser);
            } catch (Throwable th2) {
                th = th2;
                closeable = apkParser;
                dataInputStream = null;
                try {
                    if (LogDebug.a) {
                    }
                    CloseableUtils.b(apkParser);
                    CloseableUtils.b(dataInputStream);
                    return null;
                } catch (Throwable th3) {
                    CloseableUtils.b(apkParser);
                    CloseableUtils.b(dataInputStream);
                }
            }
            try {
                int i;
                if (this.c == 3) {
                    try {
                        dataInputStream.skip(16);
                        i = 16;
                    } catch (Throwable th4) {
                        th = th4;
                        if (LogDebug.a) {
                            LogDebug.b(str, th.getMessage(), th);
                        }
                        CloseableUtils.b(apkParser);
                        CloseableUtils.b(dataInputStream);
                        return null;
                    }
                }
                i = 0;
                int readInt = dataInputStream.readInt();
                i += 4;
                int readInt2 = dataInputStream.readInt();
                i += 4;
                int readInt3 = dataInputStream.readInt();
                i += 4;
                String readUTF = dataInputStream.readUTF();
                String str2 = " name=";
                StringBuilder stringBuilder;
                if (readUTF.length() != 32) {
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("update v5 plugin: invalid md5 length: length=");
                        stringBuilder.append(readUTF.length());
                        stringBuilder.append(str2);
                        stringBuilder.append(this.a);
                        PluginServiceManager.a(str, stringBuilder.toString());
                    }
                    CloseableUtils.b(apkParser);
                    CloseableUtils.b(dataInputStream);
                    return null;
                }
                i += readUTF.length() + 2;
                int readInt4 = dataInputStream.readInt();
                i += 4;
                closeable = apkParser;
                try {
                    dataInputStream.skip((long) readInt4);
                    i += readInt4;
                    int readInt5 = dataInputStream.readInt();
                    i += 4;
                    boolean z4 = LogDebug.a;
                    if (z4) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("update v5 plugin: low=");
                        stringBuilder2.append(readInt);
                        stringBuilder2.append(" high=");
                        stringBuilder2.append(readInt2);
                        stringBuilder2.append(" ver=");
                        stringBuilder2.append(readInt3);
                        stringBuilder2.append(" md5=");
                        stringBuilder2.append(readUTF);
                        stringBuilder2.append(" custom=");
                        stringBuilder2.append(readInt4);
                        stringBuilder2.append(" length=");
                        stringBuilder2.append(readInt5);
                        stringBuilder2.append(str2);
                        stringBuilder2.append(this.a);
                        PluginServiceManager.a(str, stringBuilder2.toString());
                    }
                    if (((long) (i + readInt5)) == this.b.length()) {
                        i = Constant.a;
                        if (readInt >= i) {
                            if (readInt2 >= readInt) {
                                if (readInt2 - readInt <= 1024) {
                                    PluginInfo build = PluginInfo.build(this.a, readInt, readInt2, readInt3);
                                    if (!z || !RePlugin.getConfig().b().isPluginBlocked(build)) {
                                        PluginInfo build2;
                                        if (z2) {
                                            String str3;
                                            StringBuilder stringBuilder3;
                                            int i2;
                                            StringBuilder stringBuilder4;
                                            StringBuilder stringBuilder5 = new StringBuilder();
                                            stringBuilder5.append(PluginInfo.format(this.a, readInt, readInt2, readInt3));
                                            stringBuilder5.append(".jar");
                                            File file3 = new File(file2, stringBuilder5.toString());
                                            String str4 = "";
                                            if (file3.exists()) {
                                                str3 = str2;
                                                if (file3.length() == ((long) readInt5)) {
                                                    if (z4) {
                                                        stringBuilder3 = new StringBuilder();
                                                        stringBuilder3.append("update v5 plugin: checking target ...  name=");
                                                        stringBuilder3.append(this.a);
                                                        PluginServiceManager.a(str, stringBuilder3.toString());
                                                    }
                                                    byte[] a = SecurityUtil.a(file3);
                                                    if (readUTF.equals((a != null ? StringUtils.a(a) : str4).toLowerCase(Locale.ENGLISH))) {
                                                        if (z4) {
                                                            stringBuilder = new StringBuilder();
                                                            stringBuilder.append("update v5 plugin: target match name=");
                                                            stringBuilder.append(this.a);
                                                            PluginServiceManager.a(str, stringBuilder.toString());
                                                        }
                                                        build2 = PluginInfo.build(file3);
                                                    }
                                                }
                                            } else {
                                                str3 = str2;
                                            }
                                            if (z4) {
                                                stringBuilder3 = new StringBuilder();
                                                stringBuilder3.append("update v5 plugin: extract ... name=");
                                                stringBuilder3.append(this.a);
                                                PluginServiceManager.a(str, stringBuilder3.toString());
                                            }
                                            int i3 = 1;
                                            File file4 = new File(file2, String.format("%s_plugin.tmp", new Object[]{this.a}));
                                            FileUtils.g(dataInputStream, file4);
                                            String str5 = str4;
                                            if (file4.length() != ((long) readInt5)) {
                                                if (z4) {
                                                    stringBuilder = new StringBuilder();
                                                    stringBuilder.append("update v5 plugin: extract file length=");
                                                    stringBuilder.append(file4.length());
                                                    stringBuilder.append(" expected=");
                                                    stringBuilder.append(readInt5);
                                                    PluginServiceManager.a(str, stringBuilder.toString());
                                                }
                                                i2 = 1;
                                            } else {
                                                i2 = 0;
                                            }
                                            if (i2 == 0) {
                                                byte[] a2 = SecurityUtil.a(file4);
                                                String toLowerCase = (a2 != null ? StringUtils.a(a2) : str5).toLowerCase(Locale.ENGLISH);
                                                if (!readUTF.equals(toLowerCase)) {
                                                    if (z4) {
                                                        stringBuilder4 = new StringBuilder();
                                                        stringBuilder4.append("update v5 plugin: extract=");
                                                        stringBuilder4.append(toLowerCase);
                                                        stringBuilder4.append(" orig=");
                                                        stringBuilder4.append(readUTF);
                                                        stringBuilder4.append(", delete tmpfile name=");
                                                        stringBuilder4.append(this.a);
                                                        PluginServiceManager.a(str, stringBuilder4.toString());
                                                    }
                                                    i2 = 1;
                                                }
                                            }
                                            if (i2 == 0) {
                                                PackageInfo a3;
                                                try {
                                                    a3 = PackageUtils.a(context.getPackageManager(), file4.getAbsolutePath(), 64);
                                                } catch (Throwable th5) {
                                                    if (LogDebug.a) {
                                                        LogDebug.b(str, th5.getMessage(), th5);
                                                    }
                                                    a3 = null;
                                                }
                                                if (a3 == null) {
                                                    if (LogDebug.a) {
                                                        stringBuilder4 = new StringBuilder();
                                                        stringBuilder4.append("update v5 plugin: can't fetch package info:  name=");
                                                        stringBuilder4.append(this.a);
                                                        PluginServiceManager.a(str, stringBuilder4.toString());
                                                    }
                                                    i2 = 1;
                                                }
                                                if (z3 && !CertUtils.a(a3)) {
                                                    if (LogDebug.a) {
                                                        stringBuilder4 = new StringBuilder();
                                                        stringBuilder4.append("update v5 plugin: invalid cert:  name=");
                                                        stringBuilder4.append(this.a);
                                                        PluginServiceManager.a(str, stringBuilder4.toString());
                                                    }
                                                    stringBuilder4 = new StringBuilder();
                                                    stringBuilder4.append("uv5p ic n=");
                                                    stringBuilder4.append(this.a);
                                                    LogRelease.b(str, stringBuilder4.toString());
                                                    if (!RePluginInternal.a) {
                                                        i2 = 1;
                                                    }
                                                }
                                                if (LogDebug.a) {
                                                    stringBuilder4 = new StringBuilder();
                                                    stringBuilder4.append("update v5 plugin: package=");
                                                    stringBuilder4.append(a3 != null ? a3.packageName : str5);
                                                    stringBuilder4.append(" delete=");
                                                    stringBuilder4.append(i2 != 0 ? "true" : "false");
                                                    stringBuilder4.append(str3);
                                                    stringBuilder4.append(this.a);
                                                    PluginServiceManager.a(str, stringBuilder4.toString());
                                                }
                                            }
                                            build2 = PluginInfo.build(file3);
                                            if (build2 == null) {
                                                i2 = 1;
                                            }
                                            if (i2 == 0) {
                                                if (!PluginNativeLibsHelper.f(file4.getAbsolutePath(), build2.getNativeLibsDir())) {
                                                    if (i3 == 0) {
                                                        FileUtils.l(file4);
                                                    } else {
                                                        if (LogDebug.a) {
                                                            stringBuilder4 = new StringBuilder();
                                                            stringBuilder4.append("update v5 plugin: extract success name=");
                                                            stringBuilder4.append(this.a);
                                                            PluginServiceManager.a(str, stringBuilder4.toString());
                                                        }
                                                        if (file3.exists()) {
                                                            FileUtils.l(file3);
                                                        }
                                                        FileUtils.p(file4, file3);
                                                    }
                                                }
                                            }
                                            i3 = i2;
                                            if (i3 == 0) {
                                            }
                                        } else {
                                            if (z4) {
                                                stringBuilder = new StringBuilder();
                                                stringBuilder.append("update v5 plugin: delay extract f=");
                                                stringBuilder.append(this.b);
                                                PluginServiceManager.a(str, stringBuilder.toString());
                                            }
                                            build2 = PluginInfo.buildV5(this.a, readInt, readInt2, readInt3, this.c, this.b.getAbsolutePath(), -1, -1, -1, null);
                                        }
                                        CloseableUtils.b(closeable);
                                        CloseableUtils.b(dataInputStream);
                                        return build2;
                                    } else if (z4) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("update v5 plugin: failed, plugin is blocked, name=");
                                        stringBuilder.append(this.a);
                                        stringBuilder.append(",low=");
                                        stringBuilder.append(readInt);
                                        stringBuilder.append(",high=");
                                        stringBuilder.append(readInt2);
                                        stringBuilder.append(",ver=");
                                        stringBuilder.append(readInt3);
                                        PluginServiceManager.a(str, stringBuilder.toString());
                                    }
                                }
                            }
                            if (z4) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("update v5 plugin: invalid plugin.high=");
                                stringBuilder.append(readInt2);
                                stringBuilder.append(" plugin.low=");
                                stringBuilder.append(readInt);
                                PluginServiceManager.a(str, stringBuilder.toString());
                            }
                        } else if (z4) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("update v5 plugin: not supported plugin.low=");
                            stringBuilder.append(readInt);
                            stringBuilder.append(" host.compatible.ver=");
                            stringBuilder.append(i);
                            stringBuilder.append(str2);
                            stringBuilder.append(this.a);
                            PluginServiceManager.a(str, stringBuilder.toString());
                        }
                    } else if (z4) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("update v5 plugin: invalid length: calc.length=");
                        stringBuilder.append(this.b.length() - ((long) i));
                        stringBuilder.append(str2);
                        stringBuilder.append(this.a);
                        PluginServiceManager.a(str, stringBuilder.toString());
                    }
                    CloseableUtils.b(closeable);
                    CloseableUtils.b(dataInputStream);
                    return null;
                } catch (Throwable th6) {
                    th5 = th6;
                    apkParser = closeable;
                    if (LogDebug.a) {
                    }
                    CloseableUtils.b(apkParser);
                    CloseableUtils.b(dataInputStream);
                    return null;
                }
            } catch (Throwable th7) {
                th5 = th7;
                closeable = apkParser;
                if (LogDebug.a) {
                }
                CloseableUtils.b(apkParser);
                CloseableUtils.b(dataInputStream);
                return null;
            }
        } catch (Throwable th8) {
            th5 = th8;
            apkParser = null;
            dataInputStream = null;
            if (LogDebug.a) {
            }
            CloseableUtils.b(apkParser);
            CloseableUtils.b(dataInputStream);
            return null;
        }
    }

    static final V5FileInfo a(File file, int i) {
        String name = file.getName();
        Matcher matcher = i == 3 ? d.matcher(name) : i == 2 ? e.matcher(name) : i == 4 ? g.matcher(name) : f.matcher(name);
        V5FileInfo v5FileInfo = null;
        if (matcher != null) {
            if (matcher.matches()) {
                MatchResult toMatchResult = matcher.toMatchResult();
                if (toMatchResult != null) {
                    if (toMatchResult.groupCount() == 1) {
                        if (file.exists()) {
                            if (file.isFile()) {
                                v5FileInfo = new V5FileInfo();
                                v5FileInfo.a = toMatchResult.group(1);
                                v5FileInfo.b = file;
                                v5FileInfo.c = i;
                                if (LogDebug.a) {
                                    StringBuilder stringBuilder = new StringBuilder();
                                    stringBuilder.append("V5FileInfo.build: found plugin, name=");
                                    stringBuilder.append(v5FileInfo.a);
                                    stringBuilder.append(" file=");
                                    stringBuilder.append(file.getAbsolutePath());
                                    PluginServiceManager.a("ws001", stringBuilder.toString());
                                }
                            }
                        }
                    }
                }
            }
        }
        return v5FileInfo;
    }

    static final int b(String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("p-n-");
        stringBuilder.append(str);
        stringBuilder.append(".jar");
        return stringBuilder.toString();
    }

    final PluginInfo c(Context context, File file, boolean z, boolean z2) {
        return d(context, file, true, z, z2);
    }
}