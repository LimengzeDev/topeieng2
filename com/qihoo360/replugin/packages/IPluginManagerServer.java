package com.qihoo360.replugin.packages;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.loader2.IPlugin;
import com.qihoo360.replugin.model.PluginInfo;
import java.util.ArrayList;
import java.util.List;

public interface IPluginManagerServer extends IInterface {

    public static abstract class Stub extends Binder implements IPluginManagerServer {

        private static class Proxy implements IPluginManagerServer {
            public static IPluginManagerServer b;
            private IBinder a;

            public boolean uninstall(PluginInfo pluginInfo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    boolean z = true;
                    if (pluginInfo != null) {
                        obtain.writeInt(1);
                        pluginInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(2, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() == 0) {
                            z = false;
                        }
                        obtain2.recycle();
                        obtain.recycle();
                        return z;
                    }
                    boolean uninstall = Stub.b().uninstall(pluginInfo);
                    return uninstall;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void updateUsedNew(String str, String str2, int i, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    obtain.writeInt(z ? 1 : 0);
                    if (this.a.transact(13, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().updateUsedNew(str, str2, i, z);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void addToRunningPlugins(String str, int i, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    if (this.a.transact(9, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().addToRunningPlugins(str, i, str2);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public PluginInfo install(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeString(str);
                    PluginInfo pluginInfo;
                    if (this.a.transact(1, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        pluginInfo = obtain2.readInt() != 0 ? (PluginInfo) PluginInfo.CREATOR.createFromParcel(obtain2) : null;
                        obtain2.recycle();
                        obtain.recycle();
                        return pluginInfo;
                    }
                    pluginInfo = Stub.b().install(str);
                    return pluginInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean isPluginRunning(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    boolean z = false;
                    if (this.a.transact(7, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() != 0) {
                            z = true;
                        }
                        obtain2.recycle();
                        obtain.recycle();
                        return z;
                    }
                    boolean isPluginRunning = Stub.b().isPluginRunning(str, str2);
                    return isPluginRunning;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void syncRunningPlugins(PluginRunningList pluginRunningList) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    if (pluginRunningList != null) {
                        obtain.writeInt(1);
                        pluginRunningList.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(8, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().syncRunningPlugins(pluginRunningList);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void updateTP(String str, int i, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    if (this.a.transact(12, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().updateTP(str, i, str2);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public PluginRunningList getRunningPlugins() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    PluginRunningList pluginRunningList;
                    if (this.a.transact(6, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        pluginRunningList = obtain2.readInt() != 0 ? (PluginRunningList) PluginRunningList.CREATOR.createFromParcel(obtain2) : null;
                        obtain2.recycle();
                        obtain.recycle();
                        return pluginRunningList;
                    }
                    pluginRunningList = Stub.b().getRunningPlugins();
                    return pluginRunningList;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String[] getRunningProcessesByPlugin(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeString(str);
                    String[] createStringArray;
                    if (this.a.transact(10, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        createStringArray = obtain2.createStringArray();
                        obtain2.recycle();
                        obtain.recycle();
                        return createStringArray;
                    }
                    createStringArray = Stub.b().getRunningProcessesByPlugin(str);
                    return createStringArray;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public List<PluginInfo> preInstallBuiltins(List<PluginInfo> list) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeTypedList(list);
                    if (this.a.transact(11, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        ArrayList createTypedArrayList = obtain2.createTypedArrayList(PluginInfo.CREATOR);
                        obtain2.recycle();
                        obtain.recycle();
                        return createTypedArrayList;
                    }
                    list = Stub.b().preInstallBuiltins(list);
                    return list;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void updateUsed(String str, boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    obtain.writeString(str);
                    obtain.writeInt(z ? 1 : 0);
                    if (this.a.transact(5, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().updateUsed(str, z);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public List<PluginInfo> load() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    if (this.a.transact(3, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        ArrayList createTypedArrayList = obtain2.createTypedArrayList(PluginInfo.CREATOR);
                        obtain2.recycle();
                        obtain.recycle();
                        return createTypedArrayList;
                    }
                    List<PluginInfo> load = Stub.b().load();
                    return load;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public List<PluginInfo> updateAll() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.packages.IPluginManagerServer");
                    if (this.a.transact(4, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        ArrayList createTypedArrayList = obtain2.createTypedArrayList(PluginInfo.CREATOR);
                        obtain2.recycle();
                        obtain.recycle();
                        return createTypedArrayList;
                    }
                    List<PluginInfo> updateAll = Stub.b().updateAll();
                    return updateAll;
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
            String str = "com.qihoo360.replugin.packages.IPluginManagerServer";
            if (i != 1598968902) {
                PluginInfo pluginInfo = null;
                boolean z = false;
                boolean uninstall;
                List load;
                String readString;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(str);
                        PluginInfo install = install(parcel.readString());
                        parcel2.writeNoException();
                        if (install != null) {
                            parcel2.writeInt(1);
                            install.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 2:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            pluginInfo = (PluginInfo) PluginInfo.CREATOR.createFromParcel(parcel);
                        }
                        uninstall = uninstall(pluginInfo);
                        parcel2.writeNoException();
                        parcel2.writeInt(uninstall);
                        return true;
                    case 3:
                        parcel.enforceInterface(str);
                        load = load();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(load);
                        return true;
                    case 4:
                        parcel.enforceInterface(str);
                        load = updateAll();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(load);
                        return true;
                    case 5:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        updateUsed(readString, z);
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface(str);
                        PluginRunningList runningPlugins = getRunningPlugins();
                        parcel2.writeNoException();
                        if (runningPlugins != null) {
                            parcel2.writeInt(1);
                            runningPlugins.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 7:
                        parcel.enforceInterface(str);
                        uninstall = isPluginRunning(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(uninstall);
                        return true;
                    case 8:
                        PluginRunningList pluginRunningList;
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            pluginRunningList = (PluginRunningList) PluginRunningList.CREATOR.createFromParcel(parcel);
                        }
                        syncRunningPlugins(pluginRunningList);
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(str);
                        addToRunningPlugins(parcel.readString(), parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        parcel.enforceInterface(str);
                        String[] runningProcessesByPlugin = getRunningProcessesByPlugin(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeStringArray(runningProcessesByPlugin);
                        return true;
                    case 11:
                        parcel.enforceInterface(str);
                        load = preInstallBuiltins(parcel.createTypedArrayList(PluginInfo.CREATOR));
                        parcel2.writeNoException();
                        parcel2.writeTypedList(load);
                        return true;
                    case 12:
                        parcel.enforceInterface(str);
                        updateTP(parcel.readString(), parcel.readInt(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 13:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        String readString2 = parcel.readString();
                        int readInt = parcel.readInt();
                        if (parcel.readInt() != 0) {
                            z = true;
                        }
                        updateUsedNew(readString, readString2, readInt, z);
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
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.replugin.packages.IPluginManagerServer");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IPluginManagerServer)) ? new BinderParcelable(iBinder) : (IPluginManagerServer) queryLocalInterface;
        }

        public Stub() {
            attachInterface(this, "com.qihoo360.replugin.packages.IPluginManagerServer");
        }

        public static IPluginManagerServer b() {
            return Proxy.b;
        }

        public IBinder asBinder() {
            return this;
        }
    }

    void addToRunningPlugins(String str, int i, String str2) throws RemoteException;

    PluginRunningList getRunningPlugins() throws RemoteException;

    String[] getRunningProcessesByPlugin(String str) throws RemoteException;

    PluginInfo install(String str) throws RemoteException;

    boolean isPluginRunning(String str, String str2) throws RemoteException;

    List<PluginInfo> load() throws RemoteException;

    List<PluginInfo> preInstallBuiltins(List<PluginInfo> list) throws RemoteException;

    void syncRunningPlugins(PluginRunningList pluginRunningList) throws RemoteException;

    boolean uninstall(PluginInfo pluginInfo) throws RemoteException;

    List<PluginInfo> updateAll() throws RemoteException;

    void updateTP(String str, int i, String str2) throws RemoteException;

    void updateUsed(String str, boolean z) throws RemoteException;

    void updateUsedNew(String str, String str2, int i, boolean z) throws RemoteException;
}