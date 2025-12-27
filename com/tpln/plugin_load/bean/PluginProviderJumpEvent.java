package com.tpln.plugin_load.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/tpln/plugin_load/bean/PluginProviderJumpEvent;", "", "progress", "", "event", "", "packageName", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getEvent", "()Ljava/lang/String;", "getPackageName", "getProgress", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tpln/plugin_load/bean/PluginProviderJumpEvent;", "equals", "", "other", "hashCode", "toString", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginProviderJumpEvent.kt */
public final class PluginProviderJumpEvent {
    @Nullable
    private final String event;
    @Nullable
    private final String packageName;
    @Nullable
    private final Integer progress;

    public PluginProviderJumpEvent(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
        this.progress = num;
        this.event = str;
        this.packageName = str2;
    }

    public /* synthetic */ PluginProviderJumpEvent(Integer num, String str, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        this(num, str, str2);
    }

    @Nullable
    public final String getEvent() {
        return this.event;
    }

    @Nullable
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    public final Integer getProgress() {
        return this.progress;
    }

    public static /* synthetic */ PluginProviderJumpEvent copy$default(PluginProviderJumpEvent pluginProviderJumpEvent, Integer num, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            num = pluginProviderJumpEvent.progress;
        }
        if ((i & 2) != 0) {
            str = pluginProviderJumpEvent.event;
        }
        if ((i & 4) != 0) {
            str2 = pluginProviderJumpEvent.packageName;
        }
        return pluginProviderJumpEvent.copy(num, str, str2);
    }

    @Nullable
    public final int component1() {
        return this.progress;
    }

    @Nullable
    public final int component2() {
        return this.event;
    }

    @Nullable
    public final int component3() {
        return this.packageName;
    }

    @NotNull
    public final PluginProviderJumpEvent copy(@Nullable Integer num, @Nullable String str, @Nullable String str2) {
        return new PluginProviderJumpEvent(num, str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PluginProviderJumpEvent)) {
            return false;
        }
        PluginProviderJumpEvent pluginProviderJumpEvent = (PluginProviderJumpEvent) obj;
        return Intrinsics.b(this.progress, pluginProviderJumpEvent.progress) && Intrinsics.b(this.event, pluginProviderJumpEvent.event) && Intrinsics.b(this.packageName, pluginProviderJumpEvent.packageName);
    }

    public int hashCode() {
        Integer num = this.progress;
        int i = 0;
        int hashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.event;
        hashCode = (hashCode + (str == null ? 0 : str.hashCode())) * 31;
        str = this.packageName;
        if (str != null) {
            i = str.hashCode();
        }
        return hashCode + i;
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PluginProviderJumpEvent(progress=");
        stringBuilder.append(this.progress);
        stringBuilder.append(", event=");
        stringBuilder.append(this.event);
        stringBuilder.append(", packageName=");
        stringBuilder.append(this.packageName);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}