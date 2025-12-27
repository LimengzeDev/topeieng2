package com.qihoo360.loader2.sp;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

public interface IPref extends IInterface {

    public static abstract class Stub extends Binder implements IPref {
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str = "com.qihoo360.loader2.sp.IPref";
            if (i == 1) {
                parcel.enforceInterface(str);
                String str2 = get(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                parcel2.writeString(str2);
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(str);
                set(parcel.readString(), parcel.readString(), parcel.readString());
                parcel2.writeNoException();
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(str);
                Bundle all = getAll(parcel.readString());
                parcel2.writeNoException();
                if (all != null) {
                    parcel2.writeInt(1);
                    all.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(str);
                return true;
            }
        }

        public Stub() {
            attachInterface(this, "com.qihoo360.loader2.sp.IPref");
        }

        public IBinder asBinder() {
            return this;
        }
    }

    String get(String str, String str2, String str3) throws RemoteException;

    Bundle getAll(String str) throws RemoteException;

    void set(String str, String str2, String str3) throws RemoteException;
}