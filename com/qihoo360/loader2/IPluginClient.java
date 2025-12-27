package com.qihoo360.loader2;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.replugin.component.service.server.IPluginServiceServer;

public interface IPluginClient extends IInterface {

    public static abstract class Stub extends Binder implements IPluginClient {

        private static class Proxy implements IPluginClient {
            public static IPluginClient b;
            private IBinder a;

            public String allocActivityContainer(String str, int i, String str2, Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(1, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        str = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return str;
                    }
                    str = Stub.b().allocActivityContainer(str, i, str2, intent);
                    return str;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void onReceive(String str, String str2, Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(8, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().onReceive(str, str2, intent);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public IBinder queryBinder(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    IBinder readStrongBinder;
                    if (this.a.transact(2, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readStrongBinder = obtain2.readStrongBinder();
                        obtain2.recycle();
                        obtain.recycle();
                        return readStrongBinder;
                    }
                    readStrongBinder = Stub.b().queryBinder(str, str2);
                    return readStrongBinder;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void sendIntentSync(Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(5, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().sendIntentSync(intent);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String dumpActivities() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    String readString;
                    if (this.a.transact(10, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    }
                    readString = Stub.b().dumpActivities();
                    return readString;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String dumpServices() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    String readString;
                    if (this.a.transact(9, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    }
                    readString = Stub.b().dumpServices();
                    return readString;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public IPluginServiceServer fetchServiceServer() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    if (this.a.transact(7, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        IPlugin a = com.qihoo360.loader2.IPlugin.Stub.a(obtain2.readStrongBinder());
                        obtain2.recycle();
                        obtain.recycle();
                        return a;
                    }
                    IPluginServiceServer fetchServiceServer = Stub.b().fetchServiceServer();
                    return fetchServiceServer;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int sumActivities() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    int readInt;
                    if (this.a.transact(6, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                        obtain2.recycle();
                        obtain.recycle();
                        return readInt;
                    }
                    readInt = Stub.b().sumActivities();
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void releaseBinder() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    if (this.a.transact(3, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().releaseBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void sendIntent(Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginClient");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(4, obtain, null, 1) || Stub.b() == null) {
                        obtain.recycle();
                    } else {
                        Stub.b().sendIntent(intent);
                    }
                } finally {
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
            String str = "com.qihoo360.loader2.IPluginClient";
            if (i != 1598968902) {
                Intent intent = null;
                String readString;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        i2 = parcel.readInt();
                        str = parcel.readString();
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        readString = allocActivityContainer(readString, i2, str, intent);
                        parcel2.writeNoException();
                        parcel2.writeString(readString);
                        return true;
                    case 2:
                        parcel.enforceInterface(str);
                        IBinder queryBinder = queryBinder(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeStrongBinder(queryBinder);
                        return true;
                    case 3:
                        parcel.enforceInterface(str);
                        releaseBinder();
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        sendIntent(intent);
                        return true;
                    case 5:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        sendIntentSync(intent);
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(str);
                        i = sumActivities();
                        parcel2.writeNoException();
                        parcel2.writeInt(i);
                        return true;
                    case 7:
                        IBinder asBinder;
                        parcel.enforceInterface(str);
                        IPluginServiceServer fetchServiceServer = fetchServiceServer();
                        parcel2.writeNoException();
                        if (fetchServiceServer != null) {
                            asBinder = fetchServiceServer.asBinder();
                        }
                        parcel2.writeStrongBinder(asBinder);
                        return true;
                    case 8:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        String readString2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        onReceive(readString, readString2, intent);
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(str);
                        readString = dumpServices();
                        parcel2.writeNoException();
                        parcel2.writeString(readString);
                        return true;
                    case 10:
                        parcel.enforceInterface(str);
                        readString = dumpActivities();
                        parcel2.writeNoException();
                        parcel2.writeString(readString);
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
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.loader2.IPluginClient");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IPluginClient)) ? new BinderParcelable(iBinder) : (IPluginClient) queryLocalInterface;
        }

        public Stub() {
            attachInterface(this, "com.qihoo360.loader2.IPluginClient");
        }

        public static IPluginClient b() {
            return Proxy.b;
        }

        public IBinder asBinder() {
            return this;
        }
    }

    String allocActivityContainer(String str, int i, String str2, Intent intent) throws RemoteException;

    String dumpActivities() throws RemoteException;

    String dumpServices() throws RemoteException;

    IPluginServiceServer fetchServiceServer() throws RemoteException;

    void onReceive(String str, String str2, Intent intent) throws RemoteException;

    IBinder queryBinder(String str, String str2) throws RemoteException;

    void releaseBinder() throws RemoteException;

    void sendIntent(Intent intent) throws RemoteException;

    void sendIntentSync(Intent intent) throws RemoteException;

    int sumActivities() throws RemoteException;
}