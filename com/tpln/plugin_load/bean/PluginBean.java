package com.tpln.plugin_load.bean;

import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.plugin_load.fragment.PluginLoadFragment;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b0\n\u0002\u0010\u0000\n\u0002\b\u0003\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\f\u001a\u00020\u0007\u0012\b\b\u0002\u0010\r\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010¢\u0006\u0002\u0010\u0012J\t\u00101\u001a\u00020\u0003HÆ\u0003J\t\u00102\u001a\u00020\u0007HÆ\u0003J\t\u00103\u001a\u00020\u0003HÆ\u0003J\t\u00104\u001a\u00020\u0010HÆ\u0003J\t\u00105\u001a\u00020\u0010HÆ\u0003J\t\u00106\u001a\u00020\u0003HÆ\u0003J\t\u00107\u001a\u00020\u0003HÆ\u0003J\t\u00108\u001a\u00020\u0007HÆ\u0003J\t\u00109\u001a\u00020\u0007HÆ\u0003J\t\u0010:\u001a\u00020\u0007HÆ\u0003J\t\u0010;\u001a\u00020\u0007HÆ\u0003J\t\u0010<\u001a\u00020\u0007HÆ\u0003J\t\u0010=\u001a\u00020\u0007HÆ\u0003J\u0001\u0010>\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\r\u001a\u00020\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u0010HÆ\u0001J\u0013\u0010?\u001a\u00020\u00102\b\u0010@\u001a\u0004\u0018\u00010AHÖ\u0003J\t\u0010B\u001a\u00020\u0003HÖ\u0001J\t\u0010C\u001a\u00020\u0007HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001a\u0010\t\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001a\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0018\"\u0004\b\u001c\u0010\u001aR\u001a\u0010\f\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0018\"\u0004\b\u001e\u0010\u001aR\u001a\u0010\r\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001a\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\u0018\"\u0004\b\"\u0010\u001aR\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0014\"\u0004\b$\u0010\u0016R\u001a\u0010\u0011\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010%\"\u0004\b&\u0010'R\u001a\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010%\"\u0004\b(\u0010'R\u001a\u0010\u000e\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u0014\"\u0004\b*\u0010\u0016R\u001a\u0010\n\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u0018\"\u0004\b,\u0010\u001aR\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\u0014\"\u0004\b.\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0018\"\u0004\b0\u0010\u001a¨\u0006D"}, d2 = {"Lcom/tpln/plugin_load/bean/PluginBean;", "Ljava/io/Serializable;", "id", "", "appId", "versionCode", "versionName", "", "downloadLink", "appName", "packageName", "appSize", "checkCode", "classPath", "level", "isSilent", "", "isDownloaded", "(IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZZ)V", "getAppId", "()I", "setAppId", "(I)V", "getAppName", "()Ljava/lang/String;", "setAppName", "(Ljava/lang/String;)V", "getAppSize", "setAppSize", "getCheckCode", "setCheckCode", "getClassPath", "setClassPath", "getDownloadLink", "setDownloadLink", "getId", "setId", "()Z", "setDownloaded", "(Z)V", "setSilent", "getLevel", "setLevel", "getPackageName", "setPackageName", "getVersionCode", "setVersionCode", "getVersionName", "setVersionName", "component1", "component10", "component11", "component12", "component13", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "hashCode", "toString", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginBean.kt */
public final class PluginBean implements Serializable {
    private int appId;
    @NotNull
    private String appName;
    @NotNull
    private String appSize;
    @NotNull
    private String checkCode;
    @NotNull
    private String classPath;
    @NotNull
    private String downloadLink;
    private int id;
    private boolean isDownloaded;
    private boolean isSilent;
    private int level;
    @NotNull
    private String packageName;
    private int versionCode;
    @NotNull
    private String versionName;

    public PluginBean(int i, int i2, int i3, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, int i4, boolean z, boolean z2) {
        ReflectUtils.g(str, "versionName");
        ReflectUtils.g(str2, "downloadLink");
        ReflectUtils.g(str3, "appName");
        ReflectUtils.g(str4, "packageName");
        ReflectUtils.g(str5, "appSize");
        ReflectUtils.g(str6, "checkCode");
        ReflectUtils.g(str7, PluginLoadFragment.CLASSPATH);
        this.id = i;
        this.appId = i2;
        this.versionCode = i3;
        this.versionName = str;
        this.downloadLink = str2;
        this.appName = str3;
        this.packageName = str4;
        this.appSize = str5;
        this.checkCode = str6;
        this.classPath = str7;
        this.level = i4;
        this.isSilent = z;
        this.isDownloaded = z2;
    }

    public /* synthetic */ PluginBean(int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i4, boolean z, boolean z2, int i5, DefaultConstructorMarker defaultConstructorMarker) {
        int i6 = i5;
        int i7 = -1;
        int i8 = (i6 & 1) != 0 ? -1 : i;
        boolean z3 = false;
        int i9 = (i6 & 2) != 0 ? 0 : i2;
        int i10 = (i6 & 4) != 0 ? -1 : i3;
        String str8 = "";
        String str9 = (i6 & 8) != 0 ? str8 : str;
        String str10 = (i6 & 16) != 0 ? str8 : str2;
        String str11 = (i6 & 32) != 0 ? str8 : str3;
        String str12 = (i6 & 64) != 0 ? str8 : str4;
        String str13 = (i6 & 128) != 0 ? str8 : str5;
        String str14 = (i6 & 256) != 0 ? str8 : str6;
        if ((i6 & 512) == 0) {
            str8 = str7;
        }
        if ((i6 & 1024) == 0) {
            i7 = i4;
        }
        boolean z4 = (i6 & 2048) != 0 ? false : z;
        if ((i6 & 4096) == 0) {
            z3 = z2;
        }
        this(i8, i9, i10, str9, str10, str11, str12, str13, str14, str8, i7, z4, z3);
    }

    public final int getAppId() {
        return this.appId;
    }

    @NotNull
    public final String getAppName() {
        return this.appName;
    }

    @NotNull
    public final String getAppSize() {
        return this.appSize;
    }

    @NotNull
    public final String getCheckCode() {
        return this.checkCode;
    }

    @NotNull
    public final String getClassPath() {
        return this.classPath;
    }

    @NotNull
    public final String getDownloadLink() {
        return this.downloadLink;
    }

    public final int getId() {
        return this.id;
    }

    public final int getLevel() {
        return this.level;
    }

    @NotNull
    public final String getPackageName() {
        return this.packageName;
    }

    public final int getVersionCode() {
        return this.versionCode;
    }

    @NotNull
    public final String getVersionName() {
        return this.versionName;
    }

    public final boolean isDownloaded() {
        return this.isDownloaded;
    }

    public final boolean isSilent() {
        return this.isSilent;
    }

    public final void setAppId(int i) {
        this.appId = i;
    }

    public final void setAppName(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.appName = str;
    }

    public final void setAppSize(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.appSize = str;
    }

    public final void setCheckCode(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.checkCode = str;
    }

    public final void setClassPath(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.classPath = str;
    }

    public final void setDownloadLink(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.downloadLink = str;
    }

    public final void setDownloaded(boolean z) {
        this.isDownloaded = z;
    }

    public final void setId(int i) {
        this.id = i;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setPackageName(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.packageName = str;
    }

    public final void setSilent(boolean z) {
        this.isSilent = z;
    }

    public final void setVersionCode(int i) {
        this.versionCode = i;
    }

    public final void setVersionName(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.versionName = str;
    }

    public PluginBean() {
        this(0, 0, 0, null, null, null, null, null, null, null, 0, false, false, 8191, null);
    }

    public static /* synthetic */ PluginBean copy$default(PluginBean pluginBean, int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i4, boolean z, boolean z2, int i5, Object obj) {
        PluginBean pluginBean2 = pluginBean;
        int i6 = i5;
        return pluginBean.copy((i6 & 1) != 0 ? pluginBean2.id : i, (i6 & 2) != 0 ? pluginBean2.appId : i2, (i6 & 4) != 0 ? pluginBean2.versionCode : i3, (i6 & 8) != 0 ? pluginBean2.versionName : str, (i6 & 16) != 0 ? pluginBean2.downloadLink : str2, (i6 & 32) != 0 ? pluginBean2.appName : str3, (i6 & 64) != 0 ? pluginBean2.packageName : str4, (i6 & 128) != 0 ? pluginBean2.appSize : str5, (i6 & 256) != 0 ? pluginBean2.checkCode : str6, (i6 & 512) != 0 ? pluginBean2.classPath : str7, (i6 & 1024) != 0 ? pluginBean2.level : i4, (i6 & 2048) != 0 ? pluginBean2.isSilent : z, (i6 & 4096) != 0 ? pluginBean2.isDownloaded : z2);
    }

    public final int component1() {
        return this.id;
    }

    @NotNull
    public final String component10() {
        return this.classPath;
    }

    public final int component11() {
        return this.level;
    }

    public final boolean component12() {
        return this.isSilent;
    }

    public final boolean component13() {
        return this.isDownloaded;
    }

    public final int component2() {
        return this.appId;
    }

    public final int component3() {
        return this.versionCode;
    }

    @NotNull
    public final String component4() {
        return this.versionName;
    }

    @NotNull
    public final String component5() {
        return this.downloadLink;
    }

    @NotNull
    public final String component6() {
        return this.appName;
    }

    @NotNull
    public final String component7() {
        return this.packageName;
    }

    @NotNull
    public final String component8() {
        return this.appSize;
    }

    @NotNull
    public final String component9() {
        return this.checkCode;
    }

    @NotNull
    public final PluginBean copy(int i, int i2, int i3, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4, @NotNull String str5, @NotNull String str6, @NotNull String str7, int i4, boolean z, boolean z2) {
        String str8 = str;
        ReflectUtils.g(str8, "versionName");
        String str9 = str2;
        ReflectUtils.g(str9, "downloadLink");
        String str10 = str3;
        ReflectUtils.g(str10, "appName");
        String str11 = str4;
        ReflectUtils.g(str11, "packageName");
        String str12 = str5;
        ReflectUtils.g(str12, "appSize");
        String str13 = str6;
        ReflectUtils.g(str13, "checkCode");
        String str14 = str7;
        ReflectUtils.g(str14, PluginLoadFragment.CLASSPATH);
        return new PluginBean(i, i2, i3, str8, str9, str10, str11, str12, str13, str14, i4, z, z2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PluginBean)) {
            return false;
        }
        PluginBean pluginBean = (PluginBean) obj;
        return this.id == pluginBean.id && this.appId == pluginBean.appId && this.versionCode == pluginBean.versionCode && Intrinsics.b(this.versionName, pluginBean.versionName) && Intrinsics.b(this.downloadLink, pluginBean.downloadLink) && Intrinsics.b(this.appName, pluginBean.appName) && Intrinsics.b(this.packageName, pluginBean.packageName) && Intrinsics.b(this.appSize, pluginBean.appSize) && Intrinsics.b(this.checkCode, pluginBean.checkCode) && Intrinsics.b(this.classPath, pluginBean.classPath) && this.level == pluginBean.level && this.isSilent == pluginBean.isSilent && this.isDownloaded == pluginBean.isDownloaded;
    }

    public int hashCode() {
        int hashCode = ((((((((((((((((((((this.id * 31) + this.appId) * 31) + this.versionCode) * 31) + this.versionName.hashCode()) * 31) + this.downloadLink.hashCode()) * 31) + this.appName.hashCode()) * 31) + this.packageName.hashCode()) * 31) + this.appSize.hashCode()) * 31) + this.checkCode.hashCode()) * 31) + this.classPath.hashCode()) * 31) + this.level) * 31;
        int i = this.isSilent;
        int i2 = 1;
        if (i != 0) {
            i = 1;
        }
        hashCode = (hashCode + i) * 31;
        boolean z = this.isDownloaded;
        if (!z) {
            i2 = z;
        }
        return hashCode + i2;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PluginBean(id=");
        stringBuilder.append(this.id);
        stringBuilder.append(", appId=");
        stringBuilder.append(this.appId);
        stringBuilder.append(", versionCode=");
        stringBuilder.append(this.versionCode);
        stringBuilder.append(", versionName=");
        stringBuilder.append(this.versionName);
        stringBuilder.append(", downloadLink=");
        stringBuilder.append(this.downloadLink);
        stringBuilder.append(", appName=");
        stringBuilder.append(this.appName);
        stringBuilder.append(", packageName=");
        stringBuilder.append(this.packageName);
        stringBuilder.append(", appSize=");
        stringBuilder.append(this.appSize);
        stringBuilder.append(", checkCode=");
        stringBuilder.append(this.checkCode);
        stringBuilder.append(", classPath=");
        stringBuilder.append(this.classPath);
        stringBuilder.append(", level=");
        stringBuilder.append(this.level);
        stringBuilder.append(", isSilent=");
        stringBuilder.append(this.isSilent);
        stringBuilder.append(", isDownloaded=");
        stringBuilder.append(this.isDownloaded);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}