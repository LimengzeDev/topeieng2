package com.qihoo360.loader2;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.text.TextUtils;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.mobilesafe.api.Pref;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.component.process.PluginProcessHost;
import com.qihoo360.replugin.helper.HostConfigHelper;
import com.qihoo360.replugin.helper.JSONHelper;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import org.json.JSONArray;
import org.json.JSONObject;

public class PluginContainers {
    private final Object a = new Object();
    private HashMap<String, ActivityState> b = new HashMap();
    private TaskAffinityStates c = new TaskAffinityStates();
    private LaunchModeStates d = new LaunchModeStates();
    private final Map<String, ProcessStates> e = new HashMap();

    static final class ActivityState {
        final String a;
        int b;
        String c;
        String d;
        long e;
        final ArrayList<WeakReference<Activity>> f;

        private final void k(String str, Activity activity) {
            StringBuilder stringBuilder;
            int i = this.b;
            String str2 = "ws001";
            if (i != 1) {
                if (i != 2) {
                    if (i == 0) {
                        if (LogDebug.a) {
                            LogDebug.e(str2, "PACM: create: relaunch activity: blank");
                        }
                        return;
                    }
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("PACM: create: invalid s=");
                        stringBuilder.append(t(this.b));
                        stringBuilder.append(" e=registered c=");
                        stringBuilder.append(this.a);
                        LogDebug.h(str2, stringBuilder.toString());
                    }
                    return;
                }
            }
            if (!TextUtils.equals(this.c, str)) {
                if (LogDebug.a) {
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("PACM: create: invalid plugin=");
                    stringBuilder2.append(str);
                    stringBuilder2.append(" this.plugin=");
                    stringBuilder2.append(this.c);
                    LogDebug.h(str2, stringBuilder2.toString());
                }
            } else if (TextUtils.equals(this.d, activity.getClass().getName())) {
                if (this.b == 2 && LogDebug.a) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("PACM: create: relaunch activity: history: container=");
                    stringBuilder3.append(this.a);
                    stringBuilder3.append(" plugin=");
                    stringBuilder3.append(str);
                    stringBuilder3.append(" activity=");
                    stringBuilder3.append(activity);
                    LogDebug.e(str2, stringBuilder3.toString());
                }
                i(activity);
                this.e = System.currentTimeMillis();
            } else {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("PACM: create: invalid a=");
                    stringBuilder.append(activity.getClass().getName());
                    stringBuilder.append(" this.a=");
                    stringBuilder.append(this.d);
                    LogDebug.h(str2, stringBuilder.toString());
                }
            }
        }

        private final void p(String str, String str2) {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    this.b = 1;
                    this.c = str;
                    this.d = str2;
                    j();
                    this.e = System.currentTimeMillis();
                    PluginContainers.m(this.c, this.d, this.a);
                    return;
                }
            }
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PACM: occupy: invalid s=");
                stringBuilder.append(t(this.b));
                stringBuilder.append(" plugin=");
                stringBuilder.append(str);
                stringBuilder.append(" activity=");
                stringBuilder.append(str2);
                LogDebug.h("ws001", stringBuilder.toString());
            }
        }

        final void m(Activity activity, Intent intent) {
            try {
                PluginIntent pluginIntent = new PluginIntent(intent);
                pluginIntent.n(this.c);
                pluginIntent.j(this.d);
                pluginIntent.o(IPluginManager.PROCESS_AUTO);
                pluginIntent.k(this.a);
                intent.putExtra(IPluginManager.KEY_COMPATIBLE, true);
                intent.setComponent(new Postcard(PluginContext.getPackageName(), this.a));
                activity.startActivity(intent);
            } catch (Throwable th) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("f.a fs: ");
                stringBuilder.append(th.getMessage());
                LogRelease.c("ws001", stringBuilder.toString(), th);
            }
        }

        private final void s(String str, String str2, long j) {
            if (!TextUtils.isEmpty(str)) {
                if (!TextUtils.isEmpty(str2)) {
                    this.b = 2;
                    this.c = str;
                    this.d = str2;
                    j();
                    this.e = j;
                    return;
                }
            }
            if (LogDebug.a) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("PACM: restore: invalid s=");
                stringBuilder.append(t(this.b));
                stringBuilder.append(" plugin=");
                stringBuilder.append(str);
                stringBuilder.append(" activity=");
                stringBuilder.append(str2);
                LogDebug.h("ws001", stringBuilder.toString());
            }
        }

        public ActivityState(ActivityState activityState) {
            this.a = activityState.a;
            this.b = activityState.b;
            this.c = activityState.c;
            this.d = activityState.d;
            this.e = activityState.e;
            this.f = new ArrayList(activityState.f);
        }

        public String toString() {
            if (!LogDebug.a) {
                return super.toString();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(" state=");
            stringBuilder.append(t(this.b));
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(" plugin=");
            stringBuilder3.append(this.c);
            String stringBuilder4 = stringBuilder3.toString();
            StringBuilder stringBuilder5 = new StringBuilder();
            stringBuilder5.append(" activity=");
            stringBuilder5.append(this.d);
            String stringBuilder6 = stringBuilder5.toString();
            StringBuilder stringBuilder7 = new StringBuilder();
            stringBuilder7.append(" size=");
            stringBuilder7.append(this.f.size());
            String stringBuilder8 = stringBuilder7.toString();
            StringBuilder stringBuilder9 = new StringBuilder();
            stringBuilder9.append("ActivityState {container=");
            stringBuilder9.append(this.a);
            stringBuilder9.append(stringBuilder2);
            stringBuilder9.append(stringBuilder4);
            stringBuilder9.append(stringBuilder6);
            stringBuilder9.append(stringBuilder8);
            stringBuilder9.append("}");
            return stringBuilder9.toString();
        }

        private final void j() {
            if (LogDebug.a) {
                Iterator it = this.f.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference.get() != null) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("PACM: clean refs: exist a=");
                        stringBuilder.append(weakReference.get());
                        LogDebug.h("ws001", stringBuilder.toString());
                    }
                }
            }
            this.f.clear();
        }

        private final boolean n() {
            for (int size = this.f.size() - 1; size >= 0; size--) {
                if (((WeakReference) this.f.get(size)).get() == null) {
                    this.f.remove(size);
                }
            }
            return this.f.size() > 0;
        }

        private final void q() {
            this.b = 0;
            this.c = null;
            this.d = null;
            j();
            this.e = System.currentTimeMillis();
        }

        private final void r(Activity activity) {
            for (int size = this.f.size() - 1; size >= 0; size--) {
                if (((WeakReference) this.f.get(size)).get() == activity) {
                    this.f.remove(size);
                    return;
                }
            }
        }

        ActivityState(String str) {
            this.a = str;
            this.f = new ArrayList();
        }

        private final void i(Activity activity) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                if (((WeakReference) it.next()).get() == activity) {
                    return;
                }
            }
            this.f.add(new WeakReference(activity));
        }

        private final void l() {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                Activity activity = (Activity) ((WeakReference) it.next()).get();
                if (activity != null) {
                    activity.finish();
                }
            }
        }

        private final boolean o(String str, String str2) {
            return TextUtils.equals(this.c, str) && TextUtils.equals(this.d, str2);
        }

        static final String t(int i) {
            return i != 0 ? i != 1 ? i != 2 ? "unknown" : "restored" : "occupied" : "none";
        }
    }

    private final ActivityState d(ActivityInfo activityInfo, HashMap<String, ActivityState> hashMap, String str, String str2, Intent intent) {
        String str3 = "ws001";
        if (hashMap == null) {
            if (LogDebug.a) {
                PluginServiceManager.a(str3, "PACM: alloc fail, map is null");
            }
            return null;
        }
        ActivityState activityState;
        StringBuilder stringBuilder;
        for (ActivityState activityState2 : hashMap.values()) {
            if (activityState2.o(str, str2)) {
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("PACM: alloc registered container=");
                    stringBuilder.append(activityState2.a);
                    PluginServiceManager.a(str3, stringBuilder.toString());
                }
                return activityState2;
            }
        }
        Iterator it = hashMap.values().iterator();
        while (true) {
            String str4 = "L";
            if (it.hasNext()) {
                activityState2 = (ActivityState) it.next();
                if (activityState2.b == 0) {
                    if (activityInfo.screenOrientation == 0) {
                        if (activityState2.a.endsWith(str4)) {
                            if (LogDebug.a) {
                                stringBuilder = new StringBuilder();
                                stringBuilder.append("PACM: alloc empty landscape container=");
                                stringBuilder.append(activityState2.a);
                                PluginServiceManager.a(str3, stringBuilder.toString());
                            }
                            activityState2.p(str, str2);
                            return activityState2;
                        }
                    } else if (!activityState2.a.endsWith(str4)) {
                        if (LogDebug.a) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("PACM: alloc empty container=");
                            stringBuilder.append(activityState2.a);
                            PluginServiceManager.a(str3, stringBuilder.toString());
                        }
                        activityState2.p(str, str2);
                        return activityState2;
                    }
                }
            } else {
                activityState2 = null;
                for (ActivityState activityState3 : hashMap.values()) {
                    if (!activityState3.n()) {
                        if (activityState2 == null) {
                            if (activityInfo.screenOrientation == 0) {
                                if (activityState3.a.endsWith(str4)) {
                                }
                            } else if (activityState3.a.endsWith(str4)) {
                            }
                        } else if (activityState3.e < activityState2.e) {
                            if (activityInfo.screenOrientation == 0) {
                                if (activityState3.a.endsWith(str4)) {
                                }
                            } else if (activityState3.a.endsWith(str4)) {
                            }
                        }
                        activityState2 = activityState3;
                    }
                }
                if (activityState2 != null) {
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("PACM: alloc recycled container=");
                        stringBuilder.append(activityState2.a);
                        PluginServiceManager.a(str3, stringBuilder.toString());
                    }
                    activityState2.p(str, str2);
                    return activityState2;
                }
                ActivityState activityState4 = null;
                for (ActivityState activityState22 : hashMap.values()) {
                    if (activityState4 == null) {
                        if (activityInfo.screenOrientation == 0) {
                            if (activityState22.a.endsWith(str4)) {
                            }
                        } else if (activityState22.a.endsWith(str4)) {
                        }
                    } else if (activityState22.e < activityState4.e) {
                        if (activityInfo.screenOrientation == 0) {
                            if (activityState22.a.endsWith(str4)) {
                            }
                        } else if (activityState22.a.endsWith(str4)) {
                        }
                    }
                    activityState4 = activityState22;
                }
                if (activityState4 != null) {
                    if (LogDebug.a) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("PACM: force alloc container=");
                        stringBuilder.append(activityState4.a);
                        LogDebug.h(str3, stringBuilder.toString());
                    }
                    activityState4.l();
                    activityState4.p(str, str2);
                    return activityState4;
                }
                if (LogDebug.a) {
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("PACM: alloc failed: plugin=");
                    stringBuilder.append(str);
                    stringBuilder.append(" activity=");
                    stringBuilder.append(str2);
                    LogDebug.h(str3, stringBuilder.toString());
                }
                return null;
            }
        }
    }

    final void f(Activity activity, Intent intent, String str, String str2, String str3, String str4, int i) {
        ActivityState activityState;
        ActivityState activityState2;
        synchronized (this.a) {
            HashMap hashMap = this.b;
            activityState = (ActivityState) hashMap.get(str);
            activityState2 = (ActivityState) hashMap.get(str2);
        }
        StringBuilder stringBuilder;
        if (activityState == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("f.a fi: cc: inv c.c=");
            stringBuilder.append(str);
            LogRelease.b("ws001", stringBuilder.toString());
        } else if (activityState2 == null) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("f.a fi: cc: inv t.c=");
            stringBuilder.append(str2);
            LogRelease.b("ws001", stringBuilder.toString());
        } else {
            StringBuilder stringBuilder2;
            if (activityState2.b == 0) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("f.a fi: cc: ok, t.c empty, t.c=");
                stringBuilder2.append(str2);
                LogRelease.b("ws001", stringBuilder2.toString());
                activityState2.p(str3, str4);
            } else if (activityState2.o(str3, str4)) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("f.a fi: cc: same, t.c=");
                stringBuilder2.append(str2);
                LogRelease.b("ws001", stringBuilder2.toString());
            } else {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("f.a fi: cc: fly, force, t.c=");
                stringBuilder2.append(str2);
                LogRelease.b("ws001", stringBuilder2.toString());
                if (activityState2.n()) {
                    LogRelease.b("ws001", "f.a fi: cc: exists instances");
                }
                activityState2.p(str3, str4);
            }
            if (activityState != activityState2) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("f.a fi: t t.c=");
                stringBuilder2.append(str2);
                LogRelease.b("ws001", stringBuilder2.toString());
                if (LogDebug.a) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("forward fly: container=");
                    stringBuilder2.append(str2);
                    stringBuilder2.append(" plugin=");
                    stringBuilder2.append(str3);
                    stringBuilder2.append(" activity=");
                    stringBuilder2.append(str4);
                    LogDebug.e("ws001", stringBuilder2.toString());
                }
                activityState.q();
            } else {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("f.a fi: same t.c=");
                stringBuilder2.append(str2);
                LogRelease.d("ws001", stringBuilder2.toString());
                if (LogDebug.a) {
                    stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("forward registered: container=");
                    stringBuilder2.append(str2);
                    stringBuilder2.append(" plugin=");
                    stringBuilder2.append(str3);
                    stringBuilder2.append(" activity=");
                    stringBuilder2.append(str4);
                    LogDebug.e("ws001", stringBuilder2.toString());
                }
            }
            activityState2.m(activity, intent);
        }
    }

    private final void k() {
        String str = "ws001";
        StringBuilder stringBuilder;
        try {
            Map ipcGetAll = Pref.ipcGetAll();
            if (LogDebug.a) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("PACM: restore table: size=");
                stringBuilder.append(ipcGetAll.size());
                PluginServiceManager.a(str, stringBuilder.toString());
            }
            for (Entry entry : ipcGetAll.entrySet()) {
                String str2 = (String) entry.getKey();
                Object value = entry.getValue();
                ActivityState activityState = (ActivityState) this.b.get(str2);
                String[] split = value.toString().split(":");
                if (activityState != null && split != null && split.length == 3) {
                    String str3 = split[0];
                    String str4 = split[1];
                    long parseLong = Long.parseLong(split[2]);
                    if (LogDebug.a) {
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("PACM: restore table:  container=");
                        stringBuilder2.append(str2);
                        stringBuilder2.append(" plugin=");
                        stringBuilder2.append(str3);
                        stringBuilder2.append(" activity=");
                        stringBuilder2.append(str4);
                        PluginServiceManager.a(str, stringBuilder2.toString());
                    }
                    if (!(TextUtils.isEmpty(str3) || TextUtils.isEmpty(str4))) {
                        activityState.s(str3, str4, parseLong);
                    }
                } else if (LogDebug.a) {
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append("PACM: invalid table: k=");
                    stringBuilder3.append(str2);
                    stringBuilder3.append(" v=");
                    stringBuilder3.append(value);
                    LogDebug.h(str, stringBuilder3.toString());
                }
            }
        } catch (Throwable th) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("PACM: init e=");
            stringBuilder.append(th.getMessage());
            LogRelease.c(str, stringBuilder.toString(), th);
        }
    }

    String c(ActivityInfo activityInfo, String str, String str2, int i, Intent intent, String str3) {
        ActivityState d;
        ProcessStates processStates = (ProcessStates) this.e.get(str3);
        str3 = activityInfo.applicationInfo.packageName;
        if (LogDebug.a) {
            PluginServiceManager.a("task-affinity", String.format("插件 %s 默认 TaskAffinity 为 %s", new Object[]{str, str3}));
            PluginServiceManager.a("task-affinity", String.format("%s 的 TaskAffinity 为 %s", new Object[]{str2, activityInfo.taskAffinity}));
        }
        if (activityInfo.launchMode == 3) {
            synchronized (this.a) {
                d = d(activityInfo, processStates.b.d(activityInfo.launchMode, activityInfo.theme), str, str2, intent);
            }
        } else if (str3.equals(activityInfo.taskAffinity)) {
            synchronized (this.a) {
                d = d(activityInfo, processStates.b.d(activityInfo.launchMode, activityInfo.theme), str, str2, intent);
            }
        } else {
            synchronized (this.a) {
                d = d(activityInfo, processStates.a.a(activityInfo), str, str2, intent);
            }
        }
        return d != null ? d.a : null;
    }

    final void i(int i, HashSet<String> hashSet) {
        if (i == -1 || PluginProcessHost.a(i) || PluginManager.c()) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(PluginContext.getPackageName());
            stringBuilder.append(".loader.a.Activity");
            String stringBuilder2 = stringBuilder.toString();
            if (i == -1 || PluginProcessHost.a(i)) {
                String str = "N1";
                LaunchModeStates launchModeStates = this.d;
                HashMap hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 0, true, HostConfigHelper.d);
                launchModeStates = this.d;
                hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 0, false, HostConfigHelper.h);
                launchModeStates = this.d;
                hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 1, true, HostConfigHelper.e);
                launchModeStates = this.d;
                hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 1, false, HostConfigHelper.i);
                launchModeStates = this.d;
                hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 2, true, HostConfigHelper.f);
                launchModeStates = this.d;
                hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 2, false, HostConfigHelper.j);
                launchModeStates = this.d;
                hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 3, true, HostConfigHelper.g);
                launchModeStates = this.d;
                hashMap = this.b;
                stringBuilder = new StringBuilder();
                stringBuilder.append(stringBuilder2);
                stringBuilder.append(str);
                launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 3, false, HostConfigHelper.k);
                this.c.b(stringBuilder2, str, this.b, hashSet);
                for (int i2 = 0; i2 < 3; i2++) {
                    ProcessStates processStates = new ProcessStates();
                    Map map = this.e;
                    StringBuilder stringBuilder3 = new StringBuilder();
                    stringBuilder3.append(":p");
                    stringBuilder3.append(i2);
                    map.put(stringBuilder3.toString(), processStates);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("p");
                    stringBuilder.append(i2);
                    j(stringBuilder2, hashSet, processStates, stringBuilder.toString());
                }
                k();
            }
        }
    }

    final String b(ActivityInfo activityInfo, String str, String str2, int i, Intent intent) {
        ActivityState d;
        String str3 = activityInfo.applicationInfo.packageName;
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("originTaskAffinity is ");
            stringBuilder.append(activityInfo.taskAffinity);
            PluginServiceManager.a("task-affinity", stringBuilder.toString());
        }
        if (activityInfo.launchMode == 3) {
            synchronized (this.a) {
                d = d(activityInfo, this.d.d(activityInfo.launchMode, activityInfo.theme), str, str2, intent);
            }
        } else if (str3.equals(activityInfo.taskAffinity)) {
            synchronized (this.a) {
                d = d(activityInfo, this.d.d(activityInfo.launchMode, activityInfo.theme), str, str2, intent);
            }
        } else {
            synchronized (this.a) {
                d = d(activityInfo, this.c.a(activityInfo), str, str2, intent);
            }
        }
        return d != null ? d.a : null;
    }

    final String e() {
        JSONArray jSONArray = new JSONArray();
        for (Entry entry : this.b.entrySet()) {
            String str = (String) entry.getKey();
            ActivityState activityState = (ActivityState) entry.getValue();
            if (!(TextUtils.isEmpty(activityState.c) || TextUtils.isEmpty(activityState.d))) {
                JSONObject jSONObject = new JSONObject();
                JSONHelper.a(jSONObject, IPluginManager.KEY_PROCESS, IPC.getCurrentProcessName());
                JSONHelper.a(jSONObject, "className", str);
                JSONHelper.a(jSONObject, IPluginManager.KEY_PLUGIN, activityState.c);
                JSONHelper.a(jSONObject, "realClassName", activityState.d);
                JSONHelper.a(jSONObject, "state", ActivityState.t(activityState.b));
                ArrayList arrayList = activityState.f;
                JSONHelper.a(jSONObject, "refs", Integer.valueOf(arrayList != null ? arrayList.size() : 0));
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray.toString();
    }

    /* JADX WARNING: Missing block: B:17:0x0038, code:
            r1 = (long) r6.b.size();
            r4 = new java.lang.StringBuilder();
            r4.append("not found: c=");
            r4.append(r7);
            r4.append(" pool=");
            r4.append(r1);
            com.qihoo360.replugin.helper.LogRelease.b("ws001", r4.toString());
     */
    /* JADX WARNING: Missing block: B:18:0x005e, code:
            return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    final ActivityState l(String str) {
        if (str == null) {
            return null;
        }
        synchronized (this.a) {
            ActivityState activityState = (ActivityState) this.b.get(str);
            if (activityState == null || activityState.b == 0) {
            } else {
                if (LogDebug.a) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("found: ");
                    stringBuilder.append(activityState);
                    PluginServiceManager.a("ws001", stringBuilder.toString());
                }
                ActivityState activityState2 = new ActivityState(activityState);
                return activityState2;
            }
        }
    }

    private void j(String str, HashSet<String> hashSet, ProcessStates processStates, String str2) {
        String str3 = str;
        ProcessStates processStates2 = processStates;
        String toUpperCase = str2.toUpperCase();
        LaunchModeStates launchModeStates = processStates2.b;
        HashMap hashMap = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(toUpperCase);
        launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 0, true, HostConfigHelper.d);
        LaunchModeStates launchModeStates2 = processStates2.b;
        HashMap hashMap2 = this.b;
        StringBuilder stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str3);
        stringBuilder2.append(toUpperCase);
        HashSet<String> hashSet2 = hashSet;
        launchModeStates2.a(hashMap2, hashSet2, stringBuilder2.toString(), 0, false, HostConfigHelper.h);
        launchModeStates = processStates2.b;
        hashMap = this.b;
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(toUpperCase);
        launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 1, true, HostConfigHelper.e);
        launchModeStates2 = processStates2.b;
        hashMap2 = this.b;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str3);
        stringBuilder2.append(toUpperCase);
        launchModeStates2.a(hashMap2, hashSet2, stringBuilder2.toString(), 1, false, HostConfigHelper.i);
        launchModeStates = processStates2.b;
        hashMap = this.b;
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(toUpperCase);
        launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 2, true, HostConfigHelper.f);
        launchModeStates2 = processStates2.b;
        hashMap2 = this.b;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str3);
        stringBuilder2.append(toUpperCase);
        launchModeStates2.a(hashMap2, hashSet2, stringBuilder2.toString(), 2, false, HostConfigHelper.j);
        launchModeStates = processStates2.b;
        hashMap = this.b;
        stringBuilder = new StringBuilder();
        stringBuilder.append(str3);
        stringBuilder.append(toUpperCase);
        launchModeStates.a(hashMap, hashSet, stringBuilder.toString(), 3, true, HostConfigHelper.g);
        launchModeStates2 = processStates2.b;
        hashMap2 = this.b;
        stringBuilder2 = new StringBuilder();
        stringBuilder2.append(str3);
        stringBuilder2.append(toUpperCase);
        launchModeStates2.a(hashMap2, hashSet2, stringBuilder2.toString(), 3, false, HostConfigHelper.k);
        processStates2.a.b(str3, toUpperCase, this.b, hashSet);
    }

    final void g(String str, Activity activity, String str2) {
        ComponentName componentName = activity.getComponentName();
        if (componentName != null) {
            str2 = componentName.getClassName();
        }
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PACM: activity created h=");
            stringBuilder.append(activity.hashCode());
            stringBuilder.append(" class=");
            stringBuilder.append(activity.getClass().getName());
            stringBuilder.append(" container=");
            stringBuilder.append(str2);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        synchronized (this.a) {
            ActivityState activityState = (ActivityState) this.b.get(str2);
            if (activityState != null) {
                activityState.k(str, activity);
            }
        }
    }

    final void h(Activity activity) {
        ComponentName componentName = activity.getComponentName();
        String className = componentName != null ? componentName.getClassName() : null;
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("PACM: activity destroy h=");
            stringBuilder.append(activity.hashCode());
            stringBuilder.append(" class=");
            stringBuilder.append(activity.getClass().getName());
            stringBuilder.append(" container=");
            stringBuilder.append(className);
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        if (className != null) {
            synchronized (this.a) {
                ActivityState activityState = (ActivityState) this.b.get(className);
                if (activityState != null) {
                    activityState.r(activity);
                }
            }
        }
    }

    private static final void m(String str, String str2, String str3) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        str = ":";
        stringBuilder.append(str);
        stringBuilder.append(str2);
        stringBuilder.append(str);
        stringBuilder.append(System.currentTimeMillis());
        str = stringBuilder.toString();
        if (LogDebug.a) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("PACM: save 2 pref: k=");
            stringBuilder2.append(str3);
            stringBuilder2.append(" v=");
            stringBuilder2.append(str);
            PluginServiceManager.a("ws001", stringBuilder2.toString());
        }
        Pref.ipcSet(str3, str);
    }
}