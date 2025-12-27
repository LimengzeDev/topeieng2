package com.tpln.plugin_load.slient;

import com.tpln.plugin_load.bean.PluginBean;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\b\u0018\u00002\u00020\u0001B#\u0012\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\u0002\u0010\u0006J\u001d\u0010\t\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0003J'\u0010\n\u001a\u00020\u00002\u001c\b\u0002\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eHÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R%\u0010\u0002\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003j\n\u0012\u0004\u0012\u00020\u0004\u0018\u0001`\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0013"}, d2 = {"Lcom/tpln/plugin_load/slient/SilentBean;", "Ljava/io/Serializable;", "appHostPluginList", "Ljava/util/ArrayList;", "Lcom/tpln/plugin_load/bean/PluginBean;", "Lkotlin/collections/ArrayList;", "(Ljava/util/ArrayList;)V", "getAppHostPluginList", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SilentBean.kt */
public final class SilentBean implements Serializable {
    @Nullable
    private final ArrayList<PluginBean> appHostPluginList;

    public SilentBean(@Nullable ArrayList<PluginBean> arrayList) {
        this.appHostPluginList = arrayList;
    }

    public /* synthetic */ SilentBean(ArrayList arrayList, int i, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i & 1) != 0) {
            arrayList = null;
        }
        this(arrayList);
    }

    @Nullable
    public final ArrayList<PluginBean> getAppHostPluginList() {
        return this.appHostPluginList;
    }

    public SilentBean() {
        this(null, 1, null);
    }

    public static /* synthetic */ SilentBean copy$default(SilentBean silentBean, ArrayList arrayList, int i, Object obj) {
        if ((i & 1) != 0) {
            arrayList = silentBean.appHostPluginList;
        }
        return silentBean.copy(arrayList);
    }

    @Nullable
    public final ArrayList<PluginBean> component1() {
        return this.appHostPluginList;
    }

    @NotNull
    public final SilentBean copy(@Nullable ArrayList<PluginBean> arrayList) {
        return new SilentBean(arrayList);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SilentBean)) {
            return false;
        }
        return Intrinsics.b(this.appHostPluginList, ((SilentBean) obj).appHostPluginList);
    }

    public int hashCode() {
        ArrayList arrayList = this.appHostPluginList;
        return arrayList == null ? 0 : arrayList.hashCode();
    }

    @NotNull
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SilentBean(appHostPluginList=");
        stringBuilder.append(this.appHostPluginList);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }
}