package com.qihoo360.replugin.packages;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.qihoo360.i.IPluginManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class PluginRunningList implements Parcelable, Iterable<String>, Cloneable {
    public static final Creator<PluginRunningList> CREATOR = new Creator<PluginRunningList>() {
        /* renamed from: a */
        public PluginRunningList createFromParcel(Parcel parcel) {
            return new PluginRunningList(parcel, null);
        }

        /* renamed from: b */
        public PluginRunningList[] newArray(int i) {
            return new PluginRunningList[i];
        }
    };
    private final ArrayList<String> a;
    String b;
    int c;

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PRunningL{ ");
        if (this.c == IPluginManager.PROCESS_AUTO) {
            stringBuilder.append("<UNKNOWN_PID>");
        } else {
            stringBuilder.append('<');
            stringBuilder.append(this.b);
            stringBuilder.append(':');
            stringBuilder.append(this.c);
            stringBuilder.append("> ");
        }
        stringBuilder.append(this.a);
        stringBuilder.append(" }");
        return stringBuilder.toString();
    }

    private PluginRunningList(Parcel parcel) {
        this.c = IPluginManager.PROCESS_AUTO;
        this.b = parcel.readString();
        this.c = parcel.readInt();
        this.a = (ArrayList) parcel.readSerializable();
    }

    PluginRunningList(PluginRunningList pluginRunningList) {
        this.c = IPluginManager.PROCESS_AUTO;
        this.b = pluginRunningList.b;
        this.c = pluginRunningList.c;
        this.a = new ArrayList(pluginRunningList.b());
    }

    public boolean equals(Object obj) {
        boolean z = true;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            if (getClass() == obj.getClass()) {
                PluginRunningList pluginRunningList = (PluginRunningList) obj;
                if (this.c != pluginRunningList.c || !this.a.equals(pluginRunningList.a)) {
                    return false;
                }
                String str = this.b;
                String str2 = pluginRunningList.b;
                if (str != null) {
                    z = str.equals(str2);
                } else if (str2 != null) {
                    z = false;
                }
                return z;
            }
        }
        return false;
    }

    int a(String str) {
        synchronized (this) {
            if (!d(str)) {
                this.a.add(str);
            }
        }
        return;
    }

    PluginRunningList() {
        this.c = IPluginManager.PROCESS_AUTO;
        this.a = new ArrayList();
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.b;
        return ((hashCode + (str != null ? str.hashCode() : 0)) * 31) + this.c;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.b);
        parcel.writeInt(this.c);
        parcel.writeSerializable(this.a);
    }

    void e(String str, int i) {
        this.b = str;
        this.c = i;
    }

    /* synthetic */ PluginRunningList(Parcel parcel, AnonymousClass1 anonymousClass1) {
        super(parcel);
    }

    List<String> b() {
        return this.a;
    }

    boolean c() {
        return this.a.isEmpty() ^ 1;
    }

    protected Object clone() throws CloneNotSupportedException {
        return new PluginRunningList(this);
    }

    boolean d(String str) {
        return this.a.contains(str);
    }

    public Iterator<String> iterator() {
        return this.a.iterator();
    }

    public int describeContents() {
        return 0;
    }
}