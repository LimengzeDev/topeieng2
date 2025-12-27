package com.qihoo360.replugin.model;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import android.text.TextUtils;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.loader2.Constant;
import com.qihoo360.loader2.PluginNativeLibsHelper;
import com.qihoo360.loader2.VMRuntimeCompat;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.RePluginInternal;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.utils.FileUtils;
import java.io.File;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.MatchResult;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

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
public class PluginInfo implements Serializable, Parcelable, Cloneable {
    public static final Creator<PluginInfo> CREATOR = null;
    public static final int FRAMEWORK_VERSION_UNKNOWN = 0;
    public static final String PI_ALI = "ali";
    public static final String PI_COVER = "cover";
    public static final String PI_COVERINFO = "coverinfo";
    public static final String PI_DELINFO = "delinfo";
    public static final String PI_FRM_VER = "frm_ver";
    public static final String PI_HIGH = "high";
    public static final String PI_LOW = "low";
    public static final String PI_NAME = "name";
    public static final String PI_PATH = "path";
    public static final String PI_PKGNAME = "pkgname";
    public static final String PI_TYPE = "type";
    public static final String PI_UPINFO = "upinfo";
    public static final String PI_USED = "used";
    public static final String PI_VER = "ver";
    public static final String PI_VERV = "verv";
    public static final String[] QUERY_COLUMNS = null;
    private static final Pattern REGEX = null;
    private static final String TAG = "PluginInfo";
    public static final int TYPE_BUILTIN = 2;
    public static final int TYPE_EXTRACTED = 11;
    public static final int TYPE_NOT_INSTALL = 10;
    public static final int TYPE_PN_INSTALLED = 1;
    public static final int TYPE_PN_JAR = 3;
    public static final Comparator<PluginInfo> VERSION_COMPARATOR = null;
    private static final long serialVersionUID = -6531475023210445876L;
    private boolean mIsPendingCover;
    private final transient Map<String, Object> mJson;
    private PluginInfo mParentInfo;
    private PluginInfo mPendingCover;
    private PluginInfo mPendingDelete;
    private PluginInfo mPendingUpdate;

    public static final PluginInfo build(File file) {
        StringBuilder stringBuilder;
        Matcher matcher = REGEX.matcher(file.getName());
        String str = "ws001";
        if (matcher != null) {
            if (matcher.matches()) {
                MatchResult toMatchResult = matcher.toMatchResult();
                if (toMatchResult != null) {
                    if (toMatchResult.groupCount() == 4) {
                        PluginInfo pluginInfo = new PluginInfo(toMatchResult.group(1), Integer.parseInt(toMatchResult.group(2)), Integer.parseInt(toMatchResult.group(3)), Integer.parseInt(toMatchResult.group(4)), 1, 0, file.getPath(), -1, -1, -1, null);
                        if (LogDebug.a) {
                            StringBuilder stringBuilder2 = new StringBuilder();
                            stringBuilder2.append("PluginInfo.build: found plugin, name=");
                            stringBuilder2.append(pluginInfo.getName());
                            stringBuilder2.append(" low=");
                            stringBuilder2.append(pluginInfo.getLowInterfaceApi());
                            stringBuilder2.append(" high=");
                            stringBuilder2.append(pluginInfo.getHighInterfaceApi());
                            stringBuilder2.append(" ver=");
                            stringBuilder2.append(pluginInfo.getVersion());
                            PluginServiceManager.a(str, stringBuilder2.toString());
                        }
                        return pluginInfo;
                    }
                }
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("PluginInfo.build: skip, no match2, file=");
                    stringBuilder.append(file.getAbsolutePath());
                    PluginServiceManager.a(str, stringBuilder.toString());
                }
                return null;
            }
        }
        if (LogDebug.a) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("PluginInfo.build: skip, no match1, file=");
            stringBuilder.append(file.getAbsolutePath());
            PluginServiceManager.a(str, stringBuilder.toString());
        }
        return null;
    }

    private void toContentString(StringBuilder stringBuilder) {
        stringBuilder.append('<');
        stringBuilder.append(getName());
        stringBuilder.append(':');
        stringBuilder.append(getVersion());
        stringBuilder.append('(');
        stringBuilder.append(getFrameworkVersion());
        stringBuilder.append(')');
        stringBuilder.append("> ");
        if (this.mParentInfo != null) {
            stringBuilder.append("[HAS_PARENT] ");
        }
        if (getType() == 2) {
            stringBuilder.append("[BUILTIN] ");
        } else {
            stringBuilder.append("[APK] ");
        }
        if (isDexExtracted()) {
            stringBuilder.append("[DEX_EXTRACTED] ");
        }
        if (RePlugin.isPluginRunning(getName())) {
            stringBuilder.append("[RUNNING] ");
        }
        String[] runningProcessesByPlugin = RePlugin.getRunningProcessesByPlugin(getName());
        if (runningProcessesByPlugin != null) {
            stringBuilder.append("processes=");
            stringBuilder.append(Arrays.toString(runningProcessesByPlugin));
            stringBuilder.append(' ');
        }
        if (this.mJson != null) {
            stringBuilder.append("js=");
            stringBuilder.append(this.mJson);
            stringBuilder.append(' ');
        }
        stringBuilder.append("dex=");
        stringBuilder.append(getDexFile());
        stringBuilder.append(' ');
        stringBuilder.append("nlib=");
        stringBuilder.append(getNativeLibsDir());
    }

    public static final PluginInfo buildFromBuiltInJson(JSONObject jSONObject) {
        String optString = jSONObject.optString("pkg");
        String optString2 = jSONObject.optString(PI_NAME);
        String optString3 = jSONObject.optString(PI_PATH);
        if (!(TextUtils.isEmpty(optString2) || TextUtils.isEmpty(optString))) {
            if (!TextUtils.isEmpty(optString3)) {
                int i = Constant.a;
                PluginInfo pluginInfo = new PluginInfo(optString, optString2, jSONObject.optInt(PI_LOW, i), jSONObject.optInt(PI_HIGH, i), jSONObject.optInt(PI_VER), optString3, 2);
                int optInt = jSONObject.optInt("frm");
                if (optInt < 1) {
                    optInt = RePlugin.getConfig().c();
                }
                pluginInfo.setFrameworkVersion(optInt);
                return pluginInfo;
            }
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("buildFromBuiltInJson: Invalid json. j=");
            stringBuilder.append(jSONObject);
            PluginServiceManager.a(TAG, stringBuilder.toString());
        }
        return null;
    }

    private PluginInfo(String str, String str2, int i, int i2, int i3, String str3, int i4) {
        this.mJson = new CancelableCountDownLatch(16);
        if (i <= 0) {
            i = Constant.a;
        }
        if (i2 <= 0) {
            i2 = Constant.a;
        }
        put(PI_PKGNAME, str);
        put(PI_ALI, str2);
        put(PI_NAME, makeName(str, str2));
        put(PI_LOW, Integer.valueOf(i));
        put(PI_HIGH, Integer.valueOf(i2));
        setVersion(i3);
        setPath(str3);
        setType(i4);
    }

    public static final PluginInfo build(Cursor cursor) {
        return new PluginInfo(cursor.getString(0), cursor.getInt(1), cursor.getInt(2), cursor.getInt(3), cursor.getInt(4), cursor.getInt(5), cursor.getString(6), cursor.getInt(7), cursor.getInt(8), cursor.getInt(9), cursor.getString(10));
    }

    public static PluginInfo parseFromPackageInfo(PackageInfo packageInfo, String str) {
        int i;
        int i2;
        String str2;
        ApplicationInfo applicationInfo = packageInfo.applicationInfo;
        String str3 = packageInfo.packageName;
        Bundle bundle = applicationInfo.metaData;
        int i3 = 0;
        if (bundle != null) {
            String string = bundle.getString("com.qihoo360.plugin.name");
            int i4 = bundle.getInt("com.qihoo360.plugin.version.low");
            i = bundle.getInt("com.qihoo360.plugin.version.high");
            i2 = bundle.getInt("com.qihoo360.plugin.version.ver");
            int i5 = i4;
            str2 = string;
            i3 = i5;
        } else {
            str2 = null;
            i = 0;
            i2 = 0;
        }
        if (i3 <= 0) {
            i3 = Constant.a;
        }
        PluginInfo pluginInfo = new PluginInfo(str3, str2, i3, i <= 0 ? Constant.a : i, i2 <= 0 ? packageInfo.versionCode : i2, str, 10);
        pluginInfo.setFrameworkVersionByMeta(bundle);
        return pluginInfo;
    }

    private void initPluginInfo(JSONObject jSONObject) {
        Iterator keys = jSONObject.keys();
        while (keys.hasNext()) {
            String str = (String) keys.next();
            put(str, jSONObject.opt(str));
        }
        JSONObject optJSONObject = jSONObject.optJSONObject(PI_UPINFO);
        if (optJSONObject != null) {
            setPendingUpdate(new PluginInfo(optJSONObject));
        }
        optJSONObject = jSONObject.optJSONObject(PI_DELINFO);
        if (optJSONObject != null) {
            setPendingDelete(new PluginInfo(optJSONObject));
        }
        optJSONObject = jSONObject.optJSONObject(PI_COVERINFO);
        if (optJSONObject != null) {
            setPendingCover(new PluginInfo(optJSONObject));
        }
        setIsPendingCover(jSONObject.optBoolean(PI_COVER));
    }

    public final void to(Intent intent) {
        intent.putExtra(PI_NAME, getName());
        intent.putExtra(PI_LOW, getLowInterfaceApi());
        intent.putExtra(PI_HIGH, getHighInterfaceApi());
        intent.putExtra(PI_VER, getVersion());
        intent.putExtra(PI_TYPE, getType());
        intent.putExtra("v5type", getV5Type());
        intent.putExtra(PI_PATH, getPath());
        intent.putExtra("v5index", getV5Index());
        intent.putExtra("v5offset", getV5Offset());
        intent.putExtra("v5length", getV5Length());
        intent.putExtra("v5md5", getV5MD5());
    }

    private PluginInfo(Parcel parcel) {
        JSONObject uniqueKeyTreeMap;
        Throwable e;
        this.mJson = new CancelableCountDownLatch(16);
        String readString;
        try {
            readString = parcel.readString();
            try {
                uniqueKeyTreeMap = new UniqueKeyTreeMap(readString);
            } catch (JSONException e2) {
                e = e2;
            }
        } catch (JSONException e3) {
            e = e3;
            readString = null;
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PluginInfo: mJson error! s=");
                stringBuilder.append(readString);
                LogDebug.d(TAG, stringBuilder.toString(), e);
            }
            uniqueKeyTreeMap = new JSONObject();
            initPluginInfo(uniqueKeyTreeMap);
        }
        initPluginInfo(uniqueKeyTreeMap);
    }

    private PluginInfo(String str, int i, int i2, int i3) {
        this.mJson = new CancelableCountDownLatch(16);
        put(PI_NAME, str);
        put(PI_LOW, Integer.valueOf(i));
        put(PI_HIGH, Integer.valueOf(i2));
        put(PI_VER, Integer.valueOf(i3));
    }

    private PluginInfo(String str, int i, int i2, int i3, int i4, int i5, String str2, int i6, int i7, int i8, String str3) {
        this(str, str, i, i2, i3, str2, i4);
        put("v5type", Integer.valueOf(i5));
        put("v5index", Integer.valueOf(i6));
        put("v5offset", Integer.valueOf(i7));
        put("v5length", Integer.valueOf(i8));
        put("v5md5", str3);
    }

    public final boolean canReplaceForPn(PluginInfo pluginInfo) {
        return getType() != 11 && pluginInfo.getType() == 11 && getName().equals(pluginInfo.getName()) && getLowInterfaceApi() == pluginInfo.getLowInterfaceApi() && getHighInterfaceApi() == pluginInfo.getHighInterfaceApi() && getVersion() == pluginInfo.getVersion();
    }

    public File getDexParentDir() {
        Context b = RePluginInternal.b();
        if (VERSION.SDK_INT <= 25) {
            return getIsPendingCover() ? b.getDir("p_c", 0) : b.getDir("p_od", 0);
        } else {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(getApkDir());
            String str = File.separator;
            stringBuilder.append(str);
            stringBuilder.append("oat");
            stringBuilder.append(str);
            stringBuilder.append(VMRuntimeCompat.a());
            return new UniqueKeyTreeMap(stringBuilder.toString());
        }
    }

    public static PluginInfo parseFromJsonText(String str) {
        try {
            JSONObject uniqueKeyTreeMap = new UniqueKeyTreeMap(str);
            return (uniqueKeyTreeMap.has(PI_PKGNAME) && uniqueKeyTreeMap.has(PI_TYPE) && uniqueKeyTreeMap.has(PI_VER)) ? new PluginInfo(uniqueKeyTreeMap) : null;
        } catch (JSONException e) {
            if (LogDebug.a) {
                e.printStackTrace();
            }
            return null;
        }
    }

    public final boolean deleteObsolote(Context context) {
        if (getType() != 1 || TextUtils.isEmpty(getPath())) {
            return true;
        }
        boolean delete = new UniqueKeyTreeMap(getPath()).delete();
        PluginNativeLibsHelper.a(getNativeLibsDir());
        return delete;
    }

    public String getApkDir() {
        Context b = RePluginInternal.b();
        return (getIsPendingCover() ? b.getDir("p_c", 0) : b.getDir("p_a", 0)).getAbsolutePath();
    }

    public File getDexFile() {
        File dexParentDir;
        StringBuilder stringBuilder;
        if (VERSION.SDK_INT > 25) {
            dexParentDir = getDexParentDir();
            stringBuilder = new StringBuilder();
            stringBuilder.append(makeInstalledFileName());
            stringBuilder.append(".odex");
            return new File(dexParentDir, stringBuilder.toString());
        }
        dexParentDir = getDexParentDir();
        stringBuilder = new StringBuilder();
        stringBuilder.append(makeInstalledFileName());
        stringBuilder.append(".dex");
        return new File(dexParentDir, stringBuilder.toString());
    }

    @Deprecated
    public File getOldNativeLibsDir() {
        Context b = RePluginInternal.b();
        return new File(getIsPendingCover() ? b.getDir("p_c", 0) : b.getDir("p_n", 0), makeInstalledFileName());
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PInfo { ");
        toContentString(stringBuilder);
        stringBuilder.append(" }");
        return stringBuilder.toString();
    }

    public void update(PluginInfo pluginInfo) {
        setVersion(pluginInfo.getVersion());
        setPath(pluginInfo.getPath());
        setType(pluginInfo.getType());
        setPackageName(pluginInfo.getPackageName());
        setAlias(pluginInfo.getAlias());
    }

    public void updateAll(PluginInfo pluginInfo) {
        synchronized (this.mJson) {
            this.mJson.clear();
            for (String str : pluginInfo.mJson.keySet()) {
                this.mJson.put(str, pluginInfo.mJson.get(str));
            }
        }
    }

    private <T> T get(String str, T t) {
        synchronized (this.mJson) {
            T t2 = this.mJson.get(str);
            if (t.getClass().isInstance(t2)) {
                t = t2;
            }
        }
        return t;
    }

    private PluginInfo(JSONObject jSONObject) {
        this.mJson = new CancelableCountDownLatch(16);
        initPluginInfo(jSONObject);
    }

    private final long buildCompareValue() {
        return ((((long) (getHighInterfaceApi() & 32767)) << 48) | (((long) (getLowInterfaceApi() & 65535)) << 32)) | ((long) getVersion());
    }

    static PluginInfo createByJO(JSONObject jSONObject) {
        if (jSONObject != null) {
            if (jSONObject.length() != 0) {
                PluginInfo pluginInfo = new PluginInfo(jSONObject);
                return TextUtils.isEmpty(pluginInfo.getName()) ? null : pluginInfo;
            }
        }
        return null;
    }

    private File getDexDir(File file, String str) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(makeInstalledFileName());
        stringBuilder.append(str);
        File file2 = new File(file, stringBuilder.toString());
        if (!file2.exists()) {
            file2.mkdir();
        }
        return file2;
    }

    public Object clone() {
        try {
            return new PluginInfo(new UniqueKeyTreeMap(getJSON().toString()));
        } catch (JSONException e) {
            e.printStackTrace();
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        try {
            return ((PluginInfo) obj).mJson.toString().equals(this.mJson.toString());
        } catch (Exception unused) {
            return false;
        }
    }

    public boolean isUsed() {
        if (getParentInfo() != null) {
            return getParentInfo().isUsed();
        }
        return ((Boolean) get(PI_USED, Boolean.FALSE)).booleanValue();
    }

    public String makeInstalledFileName() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(getPackageName().toLowerCase());
        stringBuilder.append(getLowInterfaceApi());
        stringBuilder.append(getHighInterfaceApi());
        stringBuilder.append(getVersion());
        stringBuilder.append("ak");
        return Integer.toString(stringBuilder.toString().hashCode() - 88);
    }

    public final boolean match() {
        boolean isPluginBlocked = RePlugin.getConfig().b().isPluginBlocked(this);
        if (LogDebug.a && isPluginBlocked) {
            PluginServiceManager.a("ws001", "match result: plugin is blocked");
        }
        return isPluginBlocked ^ 1;
    }

    public void setFrameworkVersionByMeta(Bundle bundle) {
        int c = RePlugin.getConfig().c();
        int i = bundle != null ? bundle.getInt("com.qihoo360.framework.ver", c) : 0;
        if (i >= 1) {
            c = i;
        }
        setFrameworkVersion(c);
    }

    public void setIsPendingCover(boolean z) {
        this.mIsPendingCover = z;
        String str = PI_COVER;
        if (z) {
            put(str, Boolean.TRUE);
        } else {
            this.mJson.remove(str);
        }
    }

    public void setPendingCover(PluginInfo pluginInfo) {
        this.mPendingCover = pluginInfo;
        String str = PI_COVERINFO;
        if (pluginInfo != null) {
            put(str, pluginInfo.getJSON());
        } else {
            this.mJson.remove(str);
        }
    }

    public void setPendingDelete(PluginInfo pluginInfo) {
        this.mPendingDelete = pluginInfo;
        String str = PI_DELINFO;
        if (pluginInfo != null) {
            put(str, pluginInfo.getJSON());
        } else {
            this.mJson.remove(str);
        }
    }

    public void setPendingUpdate(PluginInfo pluginInfo) {
        this.mPendingUpdate = pluginInfo;
        String str = PI_UPINFO;
        if (pluginInfo != null) {
            put(str, pluginInfo.getJSON());
        } else {
            this.mJson.remove(str);
        }
    }

    final void to(MatrixCursor matrixCursor) {
        matrixCursor.newRow().add(getName()).add(Integer.valueOf(getLowInterfaceApi())).add(Integer.valueOf(getHighInterfaceApi())).add(Integer.valueOf(getVersion())).add(Integer.valueOf(getType())).add(Integer.valueOf(getV5Type())).add(getPath()).add(Integer.valueOf(getV5Index())).add(Integer.valueOf(getV5Offset())).add(Integer.valueOf(getV5Length())).add(getV5MD5());
    }

    private String makeName(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return !TextUtils.isEmpty(str) ? str : "";
        } else {
            return str2;
        }
    }

    private void setAlias(String str) {
        if (!TextUtils.equals(str, getAlias())) {
            put(PI_ALI, str);
        }
    }

    private void setPackageName(String str) {
        if (!TextUtils.equals(str, getPackageName())) {
            put(PI_PKGNAME, str);
        }
    }

    private void setVersion(int i) {
        put(PI_VER, Integer.valueOf(i));
        put(PI_VERV, Long.valueOf(buildCompareValue()));
    }

    public File getNativeLibsDir() {
        return new Postcard(getOldNativeLibsDir().getAbsolutePath(), VMRuntimeCompat.a());
    }

    public boolean isDexExtracted() {
        File dexFile = getDexFile();
        return dexFile.exists() && FileUtils.v(dexFile) > 0;
    }

    /* synthetic */ PluginInfo(Parcel parcel, AnonymousClass1 anonymousClass1) {
        super(parcel);
    }

    public static final PluginInfo build(String str, int i, int i2, int i3) {
        return new PluginInfo(str, i, i2, i3);
    }

    public static final PluginInfo buildV5(String str, int i, int i2, int i3, int i4, String str2, int i5, int i6, int i7, String str3) {
        return new PluginInfo(str, i, i2, i3, 3, i4, str2, i5, i6, i7, str3);
    }

    public static final String format(String str, int i, int i2, int i3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = "-";
        stringBuilder.append(str);
        stringBuilder.append(i);
        stringBuilder.append(str);
        stringBuilder.append(i2);
        stringBuilder.append(str);
        stringBuilder.append(i3);
        return stringBuilder.toString();
    }

    private String formatName() {
        return format(getName(), getLowInterfaceApi(), getHighInterfaceApi(), getVersion());
    }

    public String getAlias() {
        return (String) get(PI_ALI, "");
    }

    public File getApkFile() {
        String apkDir = getApkDir();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(makeInstalledFileName());
        stringBuilder.append(".jar");
        return new Postcard(apkDir, stringBuilder.toString());
    }

    public File getExtraDexDir() {
        return getDexDir(getDexParentDir(), "_ed");
    }

    public File getExtraOdexDir() {
        return getDexDir(getDexParentDir(), "_eod");
    }

    public int getFrameworkVersion() {
        return ((Integer) get(PI_FRM_VER, Integer.valueOf(0))).intValue();
    }

    public int getHighInterfaceApi() {
        return ((Integer) get(PI_HIGH, Integer.valueOf(Constant.a))).intValue();
    }

    public boolean getIsPendingCover() {
        return this.mIsPendingCover;
    }

    public JSONObject getJSON() {
        return new JSONObject(this.mJson);
    }

    public int getLowInterfaceApi() {
        return ((Integer) get(PI_LOW, Integer.valueOf(Constant.a))).intValue();
    }

    public String getName() {
        return (String) get(PI_NAME, "");
    }

    public String getPackageName() {
        return (String) get(PI_PKGNAME, "");
    }

    public PluginInfo getParentInfo() {
        return this.mParentInfo;
    }

    public String getPath() {
        return (String) get(PI_PATH, "");
    }

    public PluginInfo getPendingCover() {
        return this.mPendingCover;
    }

    public PluginInfo getPendingDelete() {
        return this.mPendingDelete;
    }

    public PluginInfo getPendingUpdate() {
        return this.mPendingUpdate;
    }

    public int getType() {
        return ((Integer) get(PI_TYPE, Integer.valueOf(0))).intValue();
    }

    public int getV5Index() {
        return ((Integer) get("v5index", Integer.valueOf(-1))).intValue();
    }

    public int getV5Length() {
        return ((Integer) get("v5length", Integer.valueOf(-1))).intValue();
    }

    public String getV5MD5() {
        return (String) get("v5md5", "");
    }

    public int getV5Offset() {
        return ((Integer) get("v5offset", Integer.valueOf(-1))).intValue();
    }

    public int getV5Type() {
        return ((Integer) get("v5type", Integer.valueOf(0))).intValue();
    }

    public int getVersion() {
        return ((Integer) get(PI_VER, Integer.valueOf(0))).intValue();
    }

    public long getVersionValue() {
        return ((Long) get(PI_VERV, Long.valueOf(0))).longValue();
    }

    public int hashCode() {
        return this.mJson.hashCode();
    }

    public boolean isNeedCover() {
        return this.mPendingCover != null;
    }

    public boolean isNeedUninstall() {
        return this.mPendingDelete != null;
    }

    public boolean isNeedUpdate() {
        return this.mPendingUpdate != null;
    }

    public boolean isPnPlugin() {
        int type = getType();
        if (type == 1 || type == 3) {
            return true;
        }
        return type == 2;
    }

    public <T> void put(String str, T t) {
        if (str == null) {
            return;
        }
        if (t != null) {
            this.mJson.put(str, t);
        }
    }

    public void setFrameworkVersion(int i) {
        put(PI_FRM_VER, Integer.valueOf(i));
    }

    public void setIsUsed(boolean z) {
        put(PI_USED, Boolean.valueOf(z));
    }

    public void setParentInfo(PluginInfo pluginInfo) {
        this.mParentInfo = pluginInfo;
    }

    public void setPath(String str) {
        put(PI_PATH, str);
    }

    public void setType(int i) {
        put(PI_TYPE, Integer.valueOf(i));
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(getJSON().toString());
    }

    /*  JADX ERROR: Method load error
        jadx.core.utils.exceptions.DecodeException: Load method exception: android.s.ￛﾦￛﾢￛﾨￛﾠ cannot be cast to android.s.im in method: com.qihoo360.replugin.model.PluginInfo.<clinit>():void, dex: 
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
        // Can't load method instructions: Load method exception: android.s.ۦۢۨ۠ cannot be cast to android.s.im in method: com.qihoo360.replugin.model.PluginInfo.<clinit>():void, dex: 
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.replugin.model.PluginInfo.<clinit>():void");
    }

    public int describeContents() {
        return 0;
    }
}