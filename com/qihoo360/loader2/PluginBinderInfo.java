package com.qihoo360.loader2;

import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;

public final class PluginBinderInfo implements Parcelable {
    public static final Creator<PluginBinderInfo> CREATOR = new Creator<PluginBinderInfo>() {
        /* renamed from: a */
        public PluginBinderInfo createFromParcel(Parcel parcel) {
            return new BinderParcelable(parcel);
        }

        /* renamed from: b */
        public PluginBinderInfo[] newArray(int i) {
            return new PluginBinderInfo[i];
        }
    };
    public int a;
    public int b;
    public int c;

    PluginBinderInfo() {
        this.a = 0;
        this.b = -1;
        this.c = -1;
    }

    public PluginBinderInfo(int i) {
        this.a = i;
        this.b = -1;
        this.c = -1;
    }

    final void a(Parcel parcel) {
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    PluginBinderInfo(Parcel parcel) {
        a(parcel);
    }

    public int describeContents() {
        return 0;
    }
}