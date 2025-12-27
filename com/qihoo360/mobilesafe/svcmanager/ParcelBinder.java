package com.qihoo360.mobilesafe.svcmanager;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Parcelable.Creator;

class ParcelBinder implements Parcelable {
    public static final Creator<ParcelBinder> CREATOR = new Creator<ParcelBinder>() {
        /* renamed from: a */
        public ParcelBinder createFromParcel(Parcel parcel) {
            return new ParcelBinder(parcel, null);
        }

        /* renamed from: b */
        public ParcelBinder[] newArray(int i) {
            return new ParcelBinder[i];
        }
    };
    private final IBinder a;

    public ParcelBinder(IBinder iBinder) {
        this.a = iBinder;
    }

    private ParcelBinder(Parcel parcel) {
        this.a = parcel.readStrongBinder();
    }

    /* synthetic */ ParcelBinder(Parcel parcel, AnonymousClass1 anonymousClass1) {
        super(parcel);
    }

    public IBinder a() {
        return this.a;
    }

    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeStrongBinder(this.a);
    }

    public int describeContents() {
        return 0;
    }
}