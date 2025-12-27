package com.qihoo360.loader2;

import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

class LaunchModeStates {
    private Map<String, HashMap<String, ActivityState>> a = new HashMap();

    void a(Map<String, ActivityState> map, HashSet<String> hashSet, String str, int i, boolean z, int i2) {
        String b = b(i, z);
        HashMap hashMap = (HashMap) this.a.get(b);
        if (hashMap == null) {
            hashMap = new HashMap();
            this.a.put(b, hashMap);
        }
        for (int i3 = 0; i3 < i2; i3++) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(b);
            stringBuilder.append(i3);
            String stringBuilder2 = stringBuilder.toString();
            StringBuilder stringBuilder3 = new StringBuilder();
            stringBuilder3.append(str);
            stringBuilder3.append(b);
            stringBuilder3.append(i3);
            stringBuilder3.append("L");
            String stringBuilder4 = stringBuilder3.toString();
            if (RePlugin.getConfig().i()) {
                StringBuilder stringBuilder5 = new StringBuilder();
                String str2 = "LaunchModeStates.add(";
                stringBuilder5.append(str2);
                stringBuilder5.append(stringBuilder2);
                String str3 = ")";
                stringBuilder5.append(str3);
                String str4 = "launchMode";
                PluginServiceManager.a(str4, stringBuilder5.toString());
                stringBuilder5 = new StringBuilder();
                stringBuilder5.append(str2);
                stringBuilder5.append(stringBuilder4);
                stringBuilder5.append(str3);
                PluginServiceManager.a(str4, stringBuilder5.toString());
            }
            ActivityState uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder2);
            hashMap.put(stringBuilder2, uniqueKeyTreeMap);
            map.put(stringBuilder2, uniqueKeyTreeMap);
            hashSet.add(stringBuilder2);
            ActivityState uniqueKeyTreeMap2 = new UniqueKeyTreeMap(stringBuilder4);
            hashMap.put(stringBuilder4, uniqueKeyTreeMap2);
            map.put(stringBuilder4, uniqueKeyTreeMap2);
            hashSet.add(stringBuilder4);
        }
    }

    LaunchModeStates() {
    }

    private static String b(int i, boolean z) {
        StringBuilder stringBuilder;
        String c = c(i);
        if (z) {
            stringBuilder = new StringBuilder();
            stringBuilder.append(c);
            c = "TS";
        } else {
            stringBuilder = new StringBuilder();
            stringBuilder.append(c);
            c = "NTS";
        }
        stringBuilder.append(c);
        return stringBuilder.toString();
    }

    HashMap<String, ActivityState> d(int i, int i2) {
        return (HashMap) this.a.get(b(i, e(i2)));
    }

    private static String c(int i) {
        return i != 1 ? i != 2 ? i != 3 ? "NR" : "SI" : "ST" : "STP";
    }

    public static boolean e(int i) {
        if (!(i == 16973839 || i == 16973835 || i == 16973840)) {
            if (i != 16973841) {
                return false;
            }
        }
        return true;
    }
}