package com.qihoo360.loader2;

import android.content.pm.ActivityInfo;
import android.os.RemoteException;
import com.qihoo360.replugin.helper.HostConfigHelper;
import java.util.HashMap;
import java.util.HashSet;

class TaskAffinityStates {
    private static final int b = HostConfigHelper.l;
    private LaunchModeStates[] a = new LaunchModeStates[b];

    public void b(String str, String str2, HashMap<String, ActivityState> hashMap, HashSet<String> hashSet) {
        for (int i = 0; i < b; i++) {
            LaunchModeStates[] launchModeStatesArr = this.a;
            if (launchModeStatesArr[i] == null) {
                launchModeStatesArr[i] = new LaunchModeStates();
            }
            LaunchModeStates launchModeStates = this.a[i];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            String str3 = "TA";
            stringBuilder.append(str3);
            stringBuilder.append(i);
            HashMap<String, ActivityState> hashMap2 = hashMap;
            HashSet<String> hashSet2 = hashSet;
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 0, true, HostConfigHelper.d);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(i);
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 0, false, HostConfigHelper.h);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(i);
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 1, true, HostConfigHelper.e);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(i);
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 1, false, HostConfigHelper.i);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(i);
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 2, true, HostConfigHelper.f);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(i);
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 2, false, HostConfigHelper.j);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(i);
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 3, true, HostConfigHelper.g);
            stringBuilder = new StringBuilder();
            stringBuilder.append(str);
            stringBuilder.append(str2);
            stringBuilder.append(str3);
            stringBuilder.append(i);
            launchModeStates.a(hashMap2, hashSet2, stringBuilder.toString(), 3, false, HostConfigHelper.k);
        }
    }

    HashMap<String, ActivityState> a(ActivityInfo activityInfo) {
        if (activityInfo != null) {
            int i = 0;
            try {
                i = MP.d(activityInfo.taskAffinity);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
            LaunchModeStates launchModeStates = this.a[i];
            if (launchModeStates != null) {
                return launchModeStates.d(activityInfo.launchMode, activityInfo.theme);
            }
        }
        return null;
    }

    TaskAffinityStates() {
    }
}