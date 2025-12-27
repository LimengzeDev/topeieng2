package com.alibaba.android.arouter.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.os.Build.VERSION;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.alibaba.android.arouter.thread.DefaultPoolExecutor;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import com.xs.utils.LocalLog;
import dalvik.system.DexFile;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ClassUtils {
    private static final String EXTRACTED_NAME_EXT = ".classes";
    private static final String EXTRACTED_SUFFIX = ".zip";
    private static final String KEY_DEX_NUMBER = "dex.number";
    private static final String PREFS_FILE = "multidex.version";
    private static final String SECONDARY_FOLDER_NAME;
    private static final int VM_WITH_MULTIDEX_VERSION_MAJOR = 2;
    private static final int VM_WITH_MULTIDEX_VERSION_MINOR = 1;

    public static List<String> getSourcePaths(Context context) throws NameNotFoundException, IOException {
        ApplicationInfo applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), 0);
        File uniqueKeyTreeMap = new UniqueKeyTreeMap(applicationInfo.sourceDir);
        ArrayList arrayList = new ArrayList();
        arrayList.add(applicationInfo.sourceDir);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(uniqueKeyTreeMap.getName());
        stringBuilder.append(EXTRACTED_NAME_EXT);
        String stringBuilder2 = stringBuilder.toString();
        if (!isVMMultidexCapable()) {
            int i = getMultiDexPreferences(context).getInt(KEY_DEX_NUMBER, 1);
            File postcard = new Postcard(applicationInfo.dataDir, SECONDARY_FOLDER_NAME);
            int i2 = 2;
            while (i2 <= i) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append(stringBuilder2);
                stringBuilder3.append(i2);
                stringBuilder3.append(EXTRACTED_SUFFIX);
                File file = new File(postcard, stringBuilder3.toString());
                if (file.isFile()) {
                    arrayList.add(file.getAbsolutePath());
                    i2++;
                } else {
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("Missing extracted secondary dex file '");
                    stringBuilder4.append(file.getPath());
                    stringBuilder4.append("'");
                    throw new UniqueKeyTreeMap(stringBuilder4.toString());
                }
            }
        }
        if (ARouter.debuggable()) {
            arrayList.addAll(tryLoadInstantRunDexFile(applicationInfo));
        }
        return arrayList;
    }

    private static List<String> tryLoadInstantRunDexFile(ApplicationInfo applicationInfo) {
        ArrayList arrayList = new ArrayList();
        String str = "Found InstantRun support";
        String str2 = "ARouter::";
        if (VERSION.SDK_INT >= 21) {
            String[] strArr = applicationInfo.splitSourceDirs;
            if (strArr != null) {
                arrayList.addAll(Arrays.asList(strArr));
                Log.d(str2, str);
                return arrayList;
            }
        }
        try {
            Class[] clsArr = new Class[1];
            int i = 0;
            clsArr[0] = String.class;
            File uniqueKeyTreeMap = new UniqueKeyTreeMap((String) Class.forName("com.android.tools.fd.runtime.Paths").getMethod("getDexFileDirectory", clsArr).invoke(null, new Object[]{applicationInfo.packageName}));
            if (uniqueKeyTreeMap.exists() && uniqueKeyTreeMap.isDirectory()) {
                File[] listFiles = uniqueKeyTreeMap.listFiles();
                int length = listFiles.length;
                while (i < length) {
                    File file = listFiles[i];
                    if (file != null && file.exists() && file.isFile() && file.getName().endsWith(".dex")) {
                        arrayList.add(file.getAbsolutePath());
                    }
                    i++;
                }
                Log.d(str2, str);
            }
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("InstantRun support error, ");
            stringBuilder.append(e.getMessage());
            Log.e(str2, stringBuilder.toString());
        }
        return arrayList;
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0061  */
    /* JADX WARNING: Missing block: B:5:0x001b, code:
            if (java.lang.Integer.valueOf(java.lang.System.getProperty("ro.build.version.sdk")).intValue() >= 21) goto L_0x001d;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static boolean isVMMultidexCapable() {
        String str;
        StringBuilder stringBuilder;
        boolean z = false;
        if (isYunOS()) {
            str = "'YunOS'";
        } else {
            str = "'Android'";
            String property = System.getProperty("java.vm.version");
            if (property != null) {
                Matcher matcher = Pattern.compile("(\\d+)\\.(\\d+)(\\.\\d+)?").matcher(property);
                if (matcher.matches()) {
                    try {
                        int parseInt = Integer.parseInt(matcher.group(1));
                        int parseInt2 = Integer.parseInt(matcher.group(2));
                        if (parseInt <= 2) {
                            if (parseInt == 2 && parseInt2 >= 1) {
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("VM with name ");
            stringBuilder.append(str);
            stringBuilder.append(z ? " has multidex support" : " does not have multidex support");
            LocalLog.i("ARouter::", stringBuilder.toString());
            return z;
        }
        z = true;
        stringBuilder = new StringBuilder();
        stringBuilder.append("VM with name ");
        stringBuilder.append(str);
        if (z) {
        }
        stringBuilder.append(z ? " has multidex support" : " does not have multidex support");
        LocalLog.i("ARouter::", stringBuilder.toString());
        return z;
    }

    public static Set<String> getFileNameByPackageName(Context context, final String str) throws NameNotFoundException, IOException, InterruptedException {
        final HashSet hashSet = new HashSet();
        List<String> sourcePaths = getSourcePaths(context);
        final CountDownLatch cancelableCountDownLatch = new CancelableCountDownLatch(sourcePaths.size());
        for (final String str2 : sourcePaths) {
            DefaultPoolExecutor.getInstance().execute(new Runnable() {
                /* JADX WARNING: Missing block: B:18:0x0057, code:
            if (r0 == null) goto L_0x005c;
     */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                public void run() {
                    AbstractApkParser abstractApkParser = null;
                    try {
                        if (str2.endsWith(ClassUtils.EXTRACTED_SUFFIX)) {
                            String str = str2;
                            StringBuilder stringBuilder = new StringBuilder();
                            stringBuilder.append(str2);
                            stringBuilder.append(".tmp");
                            abstractApkParser = DexFile.loadDex(str, stringBuilder.toString(), 0);
                        } else {
                            abstractApkParser = new UniqueKeyTreeMap(str2);
                        }
                        Enumeration entries = abstractApkParser.entries();
                        while (entries.hasMoreElements()) {
                            String str2 = (String) entries.nextElement();
                            if (str2.startsWith(str)) {
                                hashSet.add(str2);
                            }
                        }
                        if (abstractApkParser != null) {
                            try {
                                abstractApkParser.close();
                            } catch (Throwable unused) {
                            }
                        }
                    } catch (Throwable th) {
                        if (abstractApkParser != null) {
                            try {
                                abstractApkParser.close();
                            } catch (Throwable unused2) {
                            }
                        }
                        cancelableCountDownLatch.countDown();
                    }
                    cancelableCountDownLatch.countDown();
                }
            });
        }
        cancelableCountDownLatch.await();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Filter ");
        stringBuilder.append(hashSet.size());
        stringBuilder.append(" classes by packageName <");
        stringBuilder.append(str);
        stringBuilder.append(">");
        Log.d("ARouter::", stringBuilder.toString());
        return hashSet;
    }

    private static boolean isYunOS() {
        try {
            String property = System.getProperty("ro.yunos.version");
            String property2 = System.getProperty("java.vm.name");
            return (property2 != null && property2.toLowerCase().contains("lemur")) || (property != null && property.trim().length() > 0);
        } catch (Exception unused) {
            return false;
        }
    }

    static {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("code_cache");
        stringBuilder.append(File.separator);
        stringBuilder.append("secondary-dexes");
        SECONDARY_FOLDER_NAME = stringBuilder.toString();
    }

    private static SharedPreferences getMultiDexPreferences(Context context) {
        return context.getSharedPreferences(PREFS_FILE, VERSION.SDK_INT < 11 ? 0 : 4);
    }
}