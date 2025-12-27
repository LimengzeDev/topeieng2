package com.qihoo360.loader2;

import android.content.Context;
import com.qihoo360.replugin.model.PluginInfo;
import java.util.ArrayList;
import java.util.HashSet;

public class Builder {

    static final class PxAll {
        private final ArrayList<PluginInfo> a = new ArrayList();
        private final HashSet<PluginInfo> b;
        private final ArrayList<PluginInfo> c;

        private final boolean c(ArrayList<PluginInfo> arrayList, PluginInfo pluginInfo, boolean z) {
            for (int i = 0; i < arrayList.size(); i++) {
                PluginInfo pluginInfo2 = (PluginInfo) arrayList.get(i);
                if (pluginInfo2.getName().equals(pluginInfo.getName())) {
                    if (z) {
                        if (PluginInfo.VERSION_COMPARATOR.compare(pluginInfo2, pluginInfo) > 0) {
                            return false;
                        }
                    } else if (PluginInfo.VERSION_COMPARATOR.compare(pluginInfo2, pluginInfo) >= 0) {
                        return false;
                    }
                    this.b.add(arrayList.get(i));
                    arrayList.set(i, pluginInfo);
                    return true;
                }
            }
            arrayList.add(pluginInfo);
            return true;
        }

        PxAll() {
            ArrayList arrayList = new ArrayList();
            arrayList = new ArrayList();
            this.b = new HashSet();
            this.c = new ArrayList();
        }

        final void a(PluginInfo pluginInfo) {
            c(this.a, pluginInfo, false);
            c(this.c, pluginInfo, false);
        }

        final ArrayList<PluginInfo> b() {
            return this.c;
        }
    }

    static final void a(Context context, PxAll pxAll) {
        a(context, pxAll);
    }
}