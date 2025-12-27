package com.tpln.plugin_load.bean;

import android.content.Intent;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.utils.ReflectUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b,\b\b\u0018\u00002\u00020\u0001Bc\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fJ\t\u0010,\u001a\u00020\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\nHÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010#J\u0010\u00103\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010(Jl\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00105J\u0013\u00106\u001a\u00020\u000e2\b\u00107\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00108\u001a\u00020\fHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0011\"\u0004\b\u001d\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001e\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0010\n\u0002\u0010&\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u001e\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0010\n\u0002\u0010+\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006:"}, d2 = {"Lcom/tpln/plugin_load/bean/PluginEventBean;", "", "eventName", "", "plugin", "activity", "intent", "Landroid/content/Intent;", "pittedIntent", "pluginInfo", "Lcom/qihoo360/replugin/model/PluginInfo;", "process", "", "startActivityResult", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;Landroid/content/Intent;Lcom/qihoo360/replugin/model/PluginInfo;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getActivity", "()Ljava/lang/String;", "setActivity", "(Ljava/lang/String;)V", "getEventName", "setEventName", "getIntent", "()Landroid/content/Intent;", "setIntent", "(Landroid/content/Intent;)V", "getPittedIntent", "setPittedIntent", "getPlugin", "setPlugin", "getPluginInfo", "()Lcom/qihoo360/replugin/model/PluginInfo;", "setPluginInfo", "(Lcom/qihoo360/replugin/model/PluginInfo;)V", "getProcess", "()Ljava/lang/Integer;", "setProcess", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartActivityResult", "()Ljava/lang/Boolean;", "setStartActivityResult", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/content/Intent;Landroid/content/Intent;Lcom/qihoo360/replugin/model/PluginInfo;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/tpln/plugin_load/bean/PluginEventBean;", "equals", "other", "hashCode", "toString", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginEventBean.kt */
public final class PluginEventBean {
    @Nullable
    private String activity;
    @NotNull
    private String eventName;
    @Nullable
    private Intent intent;
    @Nullable
    private Intent pittedIntent;
    @Nullable
    private String plugin;
    @Nullable
    private PluginInfo pluginInfo;
    @Nullable
    private Integer process;
    @Nullable
    private Boolean startActivityResult;

    public PluginEventBean(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Intent intent, @Nullable Intent intent2, @Nullable PluginInfo pluginInfo, @Nullable Integer num, @Nullable Boolean bool) {
        ReflectUtils.g(str, "eventName");
        this.eventName = str;
        this.plugin = str2;
        this.activity = str3;
        this.intent = intent;
        this.pittedIntent = intent2;
        this.pluginInfo = pluginInfo;
        this.process = num;
        this.startActivityResult = bool;
    }

    public /* synthetic */ PluginEventBean(String str, String str2, String str3, Intent intent, Intent intent2, PluginInfo pluginInfo, Integer num, Boolean bool, int i, DefaultConstructorMarker defaultConstructorMarker) {
        int i2 = i;
        String str4 = (i2 & 1) != 0 ? "" : str;
        Integer num2 = null;
        String str5 = (i2 & 2) != 0 ? null : str2;
        String str6 = (i2 & 4) != 0 ? null : str3;
        Intent intent3 = (i2 & 8) != 0 ? null : intent;
        Intent intent4 = (i2 & 16) != 0 ? null : intent2;
        PluginInfo pluginInfo2 = (i2 & 32) != 0 ? null : pluginInfo;
        if ((i2 & 64) == 0) {
            num2 = num;
        }
        this(str4, str5, str6, intent3, intent4, pluginInfo2, num2, (i2 & 128) != 0 ? Boolean.FALSE : bool);
    }

    @Nullable
    public final String getActivity() {
        return this.activity;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final Intent getIntent() {
        return this.intent;
    }

    @Nullable
    public final Intent getPittedIntent() {
        return this.pittedIntent;
    }

    @Nullable
    public final String getPlugin() {
        return this.plugin;
    }

    @Nullable
    public final PluginInfo getPluginInfo() {
        return this.pluginInfo;
    }

    @Nullable
    public final Integer getProcess() {
        return this.process;
    }

    @Nullable
    public final Boolean getStartActivityResult() {
        return this.startActivityResult;
    }

    public final void setActivity(@Nullable String str) {
        this.activity = str;
    }

    public final void setEventName(@NotNull String str) {
        ReflectUtils.g(str, "<set-?>");
        this.eventName = str;
    }

    public final void setIntent(@Nullable Intent intent) {
        this.intent = intent;
    }

    public final void setPittedIntent(@Nullable Intent intent) {
        this.pittedIntent = intent;
    }

    public final void setPlugin(@Nullable String str) {
        this.plugin = str;
    }

    public final void setPluginInfo(@Nullable PluginInfo pluginInfo) {
        this.pluginInfo = pluginInfo;
    }

    public final void setProcess(@Nullable Integer num) {
        this.process = num;
    }

    public final void setStartActivityResult(@Nullable Boolean bool) {
        this.startActivityResult = bool;
    }

    public PluginEventBean() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public static /* synthetic */ PluginEventBean copy$default(PluginEventBean pluginEventBean, String str, String str2, String str3, Intent intent, Intent intent2, PluginInfo pluginInfo, Integer num, Boolean bool, int i, Object obj) {
        PluginEventBean pluginEventBean2 = pluginEventBean;
        int i2 = i;
        return pluginEventBean.copy((i2 & 1) != 0 ? pluginEventBean2.eventName : str, (i2 & 2) != 0 ? pluginEventBean2.plugin : str2, (i2 & 4) != 0 ? pluginEventBean2.activity : str3, (i2 & 8) != 0 ? pluginEventBean2.intent : intent, (i2 & 16) != 0 ? pluginEventBean2.pittedIntent : intent2, (i2 & 32) != 0 ? pluginEventBean2.pluginInfo : pluginInfo, (i2 & 64) != 0 ? pluginEventBean2.process : num, (i2 & 128) != 0 ? pluginEventBean2.startActivityResult : bool);
    }

    @NotNull
    public final int component1() {
        return this.eventName;
    }

    @Nullable
    public final int component2() {
        return this.plugin;
    }

    @Nullable
    public final int component3() {
        return this.activity;
    }

    @Nullable
    public final String component4() {
        return this.intent;
    }

    @Nullable
    public final String component5() {
        return this.pittedIntent;
    }

    @Nullable
    public final String component6() {
        return this.pluginInfo;
    }

    @Nullable
    public final String component7() {
        return this.process;
    }

    @Nullable
    public final String component8() {
        return this.startActivityResult;
    }

    @NotNull
    public final PluginEventBean copy(@NotNull String str, @Nullable String str2, @Nullable String str3, @Nullable Intent intent, @Nullable Intent intent2, @Nullable PluginInfo pluginInfo, @Nullable Integer num, @Nullable Boolean bool) {
        String str4 = str;
        ReflectUtils.g(str, "eventName");
        return new PluginEventBean(str4, str2, str3, intent, intent2, pluginInfo, num, bool);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PluginEventBean)) {
            return false;
        }
        PluginEventBean pluginEventBean = (PluginEventBean) obj;
        return Intrinsics.b(this.eventName, pluginEventBean.eventName) && Intrinsics.b(this.plugin, pluginEventBean.plugin) && Intrinsics.b(this.activity, pluginEventBean.activity) && Intrinsics.b(this.intent, pluginEventBean.intent) && Intrinsics.b(this.pittedIntent, pluginEventBean.pittedIntent) && Intrinsics.b(this.pluginInfo, pluginEventBean.pluginInfo) && Intrinsics.b(this.process, pluginEventBean.process) && Intrinsics.b(this.startActivityResult, pluginEventBean.startActivityResult);
    }

    public int hashCode() {
        int hashCode = this.eventName.hashCode() * 31;
        String str = this.plugin;
        int i = 0;
        hashCode = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        str = this.activity;
        hashCode = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        Intent intent = this.intent;
        hashCode = (hashCode + (intent == null ? 0 : intent.hashCode())) * 31;
        intent = this.pittedIntent;
        hashCode = (hashCode + (intent == null ? 0 : intent.hashCode())) * 31;
        PluginInfo pluginInfo = this.pluginInfo;
        hashCode = (hashCode + (pluginInfo == null ? 0 : pluginInfo.hashCode())) * 31;
        Integer num = this.process;
        hashCode = (hashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.startActivityResult;
        if (bool != null) {
            i = bool.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PluginEventBean(eventName=");
        stringBuilder.append(this.eventName);
        stringBuilder.append(", plugin=");
        stringBuilder.append(this.plugin);
        stringBuilder.append(", activity=");
        stringBuilder.append(this.activity);
        stringBuilder.append(", intent=");
        stringBuilder.append(this.intent);
        stringBuilder.append(", pittedIntent=");
        stringBuilder.append(this.pittedIntent);
        stringBuilder.append(", pluginInfo=");
        stringBuilder.append(this.pluginInfo);
        stringBuilder.append(", process=");
        stringBuilder.append(this.process);
        stringBuilder.append(", startActivityResult=");
        stringBuilder.append(this.startActivityResult);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}