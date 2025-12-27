package com.qihoo360.replugin.component.service.server;

import android.app.Service;
import android.content.ComponentName;
import android.content.Intent;
import android.content.Intent.FilterComparison;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import com.qihoo360.replugin.utils.basic.ArrayMap;
import java.util.ArrayList;

class ServiceRecord {
    final ComponentName a;
    final String b;
    final String c;
    final FilterComparison d;
    final ServiceInfo e;
    Service f;
    ComponentName g;
    boolean h;
    final ArrayMap<FilterComparison, IntentBindRecord> i = new ArrayMap();
    final ArrayMap<IBinder, ArrayList<ConnectionBindRecord>> j = new ArrayMap();
    final String k;

    ServiceRecord(ComponentName componentName, FilterComparison filterComparison, ServiceInfo serviceInfo) {
        this.a = componentName;
        this.b = componentName.getPackageName();
        this.c = componentName.getClassName();
        this.k = componentName.flattenToShortString();
        this.d = filterComparison;
        this.e = serviceInfo;
    }

    public ProcessBindRecord e(Intent intent, ProcessRecord processRecord) {
        FilterComparison pluginIntent = new PluginIntent(intent);
        IntentBindRecord intentBindRecord = (IntentBindRecord) this.i.get(pluginIntent);
        if (intentBindRecord == null) {
            intentBindRecord = new IntentBindRecord(this, pluginIntent);
            this.i.put(pluginIntent, intentBindRecord);
        }
        ProcessBindRecord processBindRecord = (ProcessBindRecord) intentBindRecord.c.get(processRecord);
        if (processBindRecord != null) {
            return processBindRecord;
        }
        processBindRecord = new ProcessBindRecord(this, intentBindRecord, processRecord);
        intentBindRecord.c.put(processRecord, processBindRecord);
        return processBindRecord;
    }

    public boolean d() {
        int size = this.j.size() - 1;
        while (true) {
            int i = 0;
            if (size < 0) {
                return false;
            }
            ArrayList arrayList = (ArrayList) this.j.k(size);
            while (i < arrayList.size()) {
                if ((((ConnectionBindRecord) arrayList.get(i)).c & 1) != 0) {
                    return true;
                }
                i++;
            }
            size--;
        }
    }

    public ComponentName a() {
        return this.g;
    }

    public String b() {
        return this.b;
    }

    public ServiceInfo c() {
        return this.e;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[srv=");
        stringBuilder.append(this.f);
        if (stringBuilder.toString() == null) {
            return "null";
        }
        stringBuilder = new StringBuilder();
        stringBuilder.append(this.f.getClass().getName());
        stringBuilder.append("; startRequested=");
        stringBuilder.append(this.h);
        stringBuilder.append("; bindings=(");
        stringBuilder.append(this.i.size());
        stringBuilder.append(") ");
        stringBuilder.append(this.i);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}