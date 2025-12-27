package com.qihoo360.replugin.component.service.server;

import com.qihoo360.replugin.utils.basic.ArraySet;

class ProcessBindRecord {
    final ServiceRecord a;
    final IntentBindRecord b;
    final ProcessRecord c;
    final ArraySet<ConnectionBindRecord> d = new ArraySet();

    ProcessBindRecord(ServiceRecord serviceRecord, IntentBindRecord intentBindRecord, ProcessRecord processRecord) {
        this.a = serviceRecord;
        this.b = intentBindRecord;
        this.c = processRecord;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ProcessBindRecord{");
        stringBuilder.append(Integer.toHexString(System.identityHashCode(this)));
        stringBuilder.append(" ");
        stringBuilder.append(this.a.k);
        stringBuilder.append(":");
        stringBuilder.append(this.c.a);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }
}