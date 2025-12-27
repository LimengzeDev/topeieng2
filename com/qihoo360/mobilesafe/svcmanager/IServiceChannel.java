package com.qihoo360.mobilesafe.svcmanager;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.loader2.IPlugin;
import com.qihoo360.replugin.IBinderGetter;

public interface IServiceChannel extends IInterface {

    public static abstract class Stub extends Binder implements IServiceChannel {

        private static class Proxy implements IServiceChannel {
            public static IServiceChannel b;
            private IBinder a;

            public IBinder getPluginService(String str, String str2, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeStrongBinder(iBinder);
                    IBinder readStrongBinder;
                    if (this.a.transact(5, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readStrongBinder = obtain2.readStrongBinder();
                        obtain2.recycle();
                        obtain.recycle();
                        return readStrongBinder;
                    }
                    readStrongBinder = Stub.b().getPluginService(str, str2, iBinder);
                    return readStrongBinder;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void addService(String str, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iBinder);
                    if (this.a.transact(2, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().addService(str, iBinder);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void addServiceDelayed(String str, IBinderGetter iBinderGetter) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iBinderGetter != null ? iBinderGetter.asBinder() : null);
                    if (this.a.transact(3, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().addServiceDelayed(str, iBinderGetter);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public IBinder getService(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
                    obtain.writeString(str);
                    IBinder readStrongBinder;
                    if (this.a.transact(1, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readStrongBinder = obtain2.readStrongBinder();
                        obtain2.recycle();
                        obtain.recycle();
                        return readStrongBinder;
                    }
                    readStrongBinder = Stub.b().getService(str);
                    return readStrongBinder;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void onPluginServiceRefReleased(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.a.transact(6, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().onPluginServiceRefReleased(str, str2);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void removeService(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
                    obtain.writeString(str);
                    if (this.a.transact(4, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().removeService(str);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            Proxy(IBinder iBinder) {
                this.a = iBinder;
            }

            public IBinder asBinder() {
                return this.a;
            }
        }

        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            String str = "com.qihoo360.mobilesafe.svcmanager.IServiceChannel";
            if (i != 1598968902) {
                IBinder service;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(str);
                        service = getService(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeStrongBinder(service);
                        return true;
                    case 2:
                        parcel.enforceInterface(str);
                        addService(parcel.readString(), parcel.readStrongBinder());
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface(str);
                        addServiceDelayed(parcel.readString(), com.qihoo360.loader2.IPlugin.Stub.a(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(str);
                        removeService(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface(str);
                        service = getPluginService(parcel.readString(), parcel.readString(), parcel.readStrongBinder());
                        parcel2.writeNoException();
                        parcel2.writeStrongBinder(service);
                        return true;
                    case 6:
                        parcel.enforceInterface(str);
                        onPluginServiceRefReleased(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString(str);
            return true;
        }

        public static IPlugin a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IServiceChannel)) ? new BinderParcelable(iBinder) : (IServiceChannel) queryLocalInterface;
        }

        public Stub() {
            attachInterface(this, "com.qihoo360.mobilesafe.svcmanager.IServiceChannel");
        }

        public static IServiceChannel b() {
            return Proxy.b;
        }

        public IBinder asBinder() {
            return this;
        }
    }

    void addService(String str, IBinder iBinder) throws RemoteException;

    void addServiceDelayed(String str, IBinderGetter iBinderGetter) throws RemoteException;

    IBinder getPluginService(String str, String str2, IBinder iBinder) throws RemoteException;

    IBinder getService(String str) throws RemoteException;

    void onPluginServiceRefReleased(String str, String str2) throws RemoteException;

    void removeService(String str) throws RemoteException;
}