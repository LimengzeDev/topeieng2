package com.qihoo360.replugin.component.service.server;

import android.content.ComponentName;
import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Messenger;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.loader2.IPlugin;
import com.qihoo360.loader2.mgr.IServiceConnection;

public interface IPluginServiceServer extends IInterface {

    public static abstract class Stub extends Binder implements IPluginServiceServer {

        private static class Proxy implements IPluginServiceServer {
            public static IPluginServiceServer b;
            private IBinder a;

            public int bindService(Intent intent, IServiceConnection iServiceConnection, int i, Messenger messenger) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.component.service.server.IPluginServiceServer");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iServiceConnection != null ? iServiceConnection.asBinder() : null);
                    obtain.writeInt(i);
                    if (messenger != null) {
                        obtain.writeInt(1);
                        messenger.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    int readInt;
                    if (this.a.transact(3, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                        obtain2.recycle();
                        obtain.recycle();
                        return readInt;
                    }
                    readInt = Stub.b().bindService(intent, iServiceConnection, i, messenger);
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public ComponentName startService(Intent intent, Messenger messenger) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.component.service.server.IPluginServiceServer");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (messenger != null) {
                        obtain.writeInt(1);
                        messenger.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    ComponentName componentName;
                    if (this.a.transact(1, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        componentName = obtain2.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(obtain2) : null;
                        obtain2.recycle();
                        obtain.recycle();
                        return componentName;
                    }
                    componentName = Stub.b().startService(intent, messenger);
                    return componentName;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int stopService(Intent intent, Messenger messenger) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.component.service.server.IPluginServiceServer");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (messenger != null) {
                        obtain.writeInt(1);
                        messenger.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    int readInt;
                    if (this.a.transact(2, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                        obtain2.recycle();
                        obtain.recycle();
                        return readInt;
                    }
                    readInt = Stub.b().stopService(intent, messenger);
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean unbindService(IServiceConnection iServiceConnection) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.component.service.server.IPluginServiceServer");
                    obtain.writeStrongBinder(iServiceConnection != null ? iServiceConnection.asBinder() : null);
                    boolean z = false;
                    if (this.a.transact(4, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() != 0) {
                            z = true;
                        }
                        obtain2.recycle();
                        obtain.recycle();
                        return z;
                    }
                    boolean unbindService = Stub.b().unbindService(iServiceConnection);
                    return unbindService;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String dump() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.component.service.server.IPluginServiceServer");
                    String readString;
                    if (this.a.transact(5, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    }
                    readString = Stub.b().dump();
                    return readString;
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
            Messenger messenger = null;
            String str = "com.qihoo360.replugin.component.service.server.IPluginServiceServer";
            Intent intent;
            if (i == 1) {
                parcel.enforceInterface(str);
                intent = parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null;
                if (parcel.readInt() != 0) {
                    messenger = (Messenger) Messenger.CREATOR.createFromParcel(parcel);
                }
                ComponentName startService = startService(intent, messenger);
                parcel2.writeNoException();
                if (startService != null) {
                    parcel2.writeInt(1);
                    startService.writeToParcel(parcel2, 1);
                } else {
                    parcel2.writeInt(0);
                }
                return true;
            } else if (i == 2) {
                parcel.enforceInterface(str);
                intent = parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null;
                if (parcel.readInt() != 0) {
                    messenger = (Messenger) Messenger.CREATOR.createFromParcel(parcel);
                }
                i = stopService(intent, messenger);
                parcel2.writeNoException();
                parcel2.writeInt(i);
                return true;
            } else if (i == 3) {
                parcel.enforceInterface(str);
                intent = parcel.readInt() != 0 ? (Intent) Intent.CREATOR.createFromParcel(parcel) : null;
                IPlugin a = com.qihoo360.loader2.IPlugin.Stub.a(parcel.readStrongBinder());
                int readInt = parcel.readInt();
                if (parcel.readInt() != 0) {
                    messenger = (Messenger) Messenger.CREATOR.createFromParcel(parcel);
                }
                i = bindService(intent, a, readInt, messenger);
                parcel2.writeNoException();
                parcel2.writeInt(i);
                return true;
            } else if (i == 4) {
                parcel.enforceInterface(str);
                boolean unbindService = unbindService(com.qihoo360.loader2.IPlugin.Stub.a(parcel.readStrongBinder()));
                parcel2.writeNoException();
                parcel2.writeInt(unbindService);
                return true;
            } else if (i == 5) {
                parcel.enforceInterface(str);
                String dump = dump();
                parcel2.writeNoException();
                parcel2.writeString(dump);
                return true;
            } else if (i != 1598968902) {
                return super.onTransact(i, parcel, parcel2, i2);
            } else {
                parcel2.writeString(str);
                return true;
            }
        }

        public static IPlugin a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.replugin.component.service.server.IPluginServiceServer");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IPluginServiceServer)) ? new BinderParcelable(iBinder) : (IPluginServiceServer) queryLocalInterface;
        }

        public Stub() {
            attachInterface(this, "com.qihoo360.replugin.component.service.server.IPluginServiceServer");
        }

        public static IPluginServiceServer b() {
            return Proxy.b;
        }

        public IBinder asBinder() {
            return this;
        }
    }

    int bindService(Intent intent, IServiceConnection iServiceConnection, int i, Messenger messenger) throws RemoteException;

    String dump() throws RemoteException;

    ComponentName startService(Intent intent, Messenger messenger) throws RemoteException;

    int stopService(Intent intent, Messenger messenger) throws RemoteException;

    boolean unbindService(IServiceConnection iServiceConnection) throws RemoteException;
}