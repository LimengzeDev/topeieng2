package com.qihoo360.loader2;

import android.content.Intent;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.replugin.component.service.server.IPluginServiceServer;
import com.qihoo360.replugin.model.PluginInfo;
import com.qihoo360.replugin.packages.IPluginManagerServer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface IPluginHost extends IInterface {

    public static abstract class Stub extends Binder implements IPluginHost {

        private static class Proxy implements IPluginHost {
            public static IPluginHost b;
            private IBinder a;

            public IPluginClient startPluginProcess(String str, int i, PluginBinderInfo pluginBinderInfo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    if (pluginBinderInfo != null) {
                        obtain.writeInt(1);
                        pluginBinderInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(4, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        IPlugin a = com.qihoo360.loader2.IPlugin.Stub.a(obtain2.readStrongBinder());
                        if (obtain2.readInt() != 0) {
                            pluginBinderInfo.a(obtain2);
                        }
                        obtain2.recycle();
                        obtain.recycle();
                        return a;
                    }
                    IPluginClient startPluginProcess = Stub.b().startPluginProcess(str, i, pluginBinderInfo);
                    return startPluginProcess;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String attachPluginProcess(String str, int i, IBinder iBinder, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeStrongBinder(iBinder);
                    obtain.writeString(str2);
                    if (this.a.transact(5, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        str = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return str;
                    }
                    str = Stub.b().attachPluginProcess(str, i, iBinder, str2);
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
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(15, obtain, obtain2, 0) || Stub.b() == null) {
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

            public List queryPluginsReceiverList(Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(27, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        ArrayList readArrayList = obtain2.readArrayList(getClass().getClassLoader());
                        obtain2.recycle();
                        obtain.recycle();
                        return readArrayList;
                    }
                    List queryPluginsReceiverList = Stub.b().queryPluginsReceiverList(intent);
                    return queryPluginsReceiverList;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean pluginUninstalled(PluginInfo pluginInfo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    boolean z = true;
                    if (pluginInfo != null) {
                        obtain.writeInt(1);
                        pluginInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(19, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() == 0) {
                            z = false;
                        }
                        obtain2.recycle();
                        obtain.recycle();
                        return z;
                    }
                    boolean pluginUninstalled = Stub.b().pluginUninstalled(pluginInfo);
                    return pluginUninstalled;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void regActivity(int i, String str, String str2, String str3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (this.a.transact(7, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().regActivity(i, str, str2, str3);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void regPluginBinder(PluginBinderInfo pluginBinderInfo, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (pluginBinderInfo != null) {
                        obtain.writeInt(1);
                        pluginBinderInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.a.transact(11, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().regPluginBinder(pluginBinderInfo, iBinder);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void sendIntent2PluginSync(String str, Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(24, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().sendIntent2PluginSync(str, intent);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void sendIntent2ProcessSync(String str, Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(23, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().sendIntent2ProcessSync(str, intent);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void unregActivity(int i, String str, String str2, String str3) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    if (this.a.transact(8, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().unregActivity(i, str, str2, str3);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void unregPluginBinder(PluginBinderInfo pluginBinderInfo, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (pluginBinderInfo != null) {
                        obtain.writeInt(1);
                        pluginBinderInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.a.transact(12, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().unregPluginBinder(pluginBinderInfo, iBinder);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public PluginInfo pluginDownloaded(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    PluginInfo pluginInfo;
                    if (this.a.transact(18, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        pluginInfo = obtain2.readInt() != 0 ? (PluginInfo) PluginInfo.CREATOR.createFromParcel(obtain2) : null;
                        obtain2.recycle();
                        obtain.recycle();
                        return pluginInfo;
                    }
                    pluginInfo = Stub.b().pluginDownloaded(str);
                    return pluginInfo;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public IBinder queryPluginBinder(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    IBinder readStrongBinder;
                    if (this.a.transact(26, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readStrongBinder = obtain2.readStrongBinder();
                        obtain2.recycle();
                        obtain.recycle();
                        return readStrongBinder;
                    }
                    readStrongBinder = Stub.b().queryPluginBinder(str, str2);
                    return readStrongBinder;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void regService(int i, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.a.transact(9, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().regService(i, str, str2);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void unregService(int i, String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeInt(i);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    if (this.a.transact(10, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().unregService(i, str, str2);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void updatePluginInfo(PluginInfo pluginInfo) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (pluginInfo != null) {
                        obtain.writeInt(1);
                        pluginInfo.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(17, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().updatePluginInfo(pluginInfo);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public IBinder fetchBinder(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    IBinder readStrongBinder;
                    if (this.a.transact(2, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readStrongBinder = obtain2.readStrongBinder();
                        obtain2.recycle();
                        obtain.recycle();
                        return readStrongBinder;
                    }
                    readStrongBinder = Stub.b().fetchBinder(str);
                    return readStrongBinder;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int getPidByProcessName(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    int readInt;
                    if (this.a.transact(31, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                        obtain2.recycle();
                        obtain.recycle();
                        return readInt;
                    }
                    readInt = Stub.b().getPidByProcessName(str);
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String getProcessNameByPid(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeInt(i);
                    String readString;
                    if (this.a.transact(32, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readString = obtain2.readString();
                        obtain2.recycle();
                        obtain.recycle();
                        return readString;
                    }
                    readString = Stub.b().getProcessNameByPid(i);
                    return readString;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int getTaskAffinityGroupIndex(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    int readInt;
                    if (this.a.transact(30, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readInt = obtain2.readInt();
                        obtain2.recycle();
                        obtain.recycle();
                        return readInt;
                    }
                    readInt = Stub.b().getTaskAffinityGroupIndex(str);
                    return readInt;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void installBinder(String str, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    obtain.writeStrongBinder(iBinder);
                    if (this.a.transact(1, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().installBinder(str, iBinder);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean isProcessAlive(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    boolean z = false;
                    if (this.a.transact(25, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() != 0) {
                            z = true;
                        }
                        obtain2.recycle();
                        obtain.recycle();
                        return z;
                    }
                    boolean isProcessAlive = Stub.b().isProcessAlive(str);
                    return isProcessAlive;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public boolean pluginExtracted(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    boolean z = false;
                    if (this.a.transact(20, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        if (obtain2.readInt() != 0) {
                            z = true;
                        }
                        obtain2.recycle();
                        obtain.recycle();
                        return z;
                    }
                    boolean pluginExtracted = Stub.b().pluginExtracted(str);
                    return pluginExtracted;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void regReceiver(String str, Map map) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    obtain.writeMap(map);
                    if (this.a.transact(13, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().regReceiver(str, map);
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public int sumBinders(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeInt(i);
                    if (this.a.transact(16, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        i = obtain2.readInt();
                        obtain2.recycle();
                        obtain.recycle();
                        return i;
                    }
                    i = Stub.b().sumBinders(i);
                    return i;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public String dump() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    String readString;
                    if (this.a.transact(33, obtain, obtain2, 0) || Stub.b() == null) {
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

            public IPluginManagerServer fetchManagerServer() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (this.a.transact(29, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        IPlugin a = com.qihoo360.loader2.IPlugin.Stub.a(obtain2.readStrongBinder());
                        obtain2.recycle();
                        obtain.recycle();
                        return a;
                    }
                    IPluginManagerServer fetchManagerServer = Stub.b().fetchManagerServer();
                    return fetchManagerServer;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public long fetchPersistentCookie() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    long readLong;
                    if (this.a.transact(3, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readLong = obtain2.readLong();
                        obtain2.recycle();
                        obtain.recycle();
                        return readLong;
                    }
                    readLong = Stub.b().fetchPersistentCookie();
                    return readLong;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public IPluginServiceServer fetchServiceServer() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (this.a.transact(28, obtain, obtain2, 0) || Stub.b() == null) {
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

            public List<PluginInfo> listPlugins() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (this.a.transact(6, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        ArrayList createTypedArrayList = obtain2.createTypedArrayList(PluginInfo.CREATOR);
                        obtain2.recycle();
                        obtain.recycle();
                        return createTypedArrayList;
                    }
                    List<PluginInfo> listPlugins = Stub.b().listPlugins();
                    return listPlugins;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void unregReceiver() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    if (this.a.transact(14, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        obtain2.recycle();
                        obtain.recycle();
                        return;
                    }
                    Stub.b().unregReceiver();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            public void sendIntent2Plugin(String str, Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(22, obtain, null, 1) || Stub.b() == null) {
                        obtain.recycle();
                    } else {
                        Stub.b().sendIntent2Plugin(str, intent);
                    }
                } finally {
                    obtain.recycle();
                }
            }

            public void sendIntent2Process(String str, Intent intent) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPluginHost");
                    obtain.writeString(str);
                    if (intent != null) {
                        obtain.writeInt(1);
                        intent.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    if (this.a.transact(21, obtain, null, 1) || Stub.b() == null) {
                        obtain.recycle();
                    } else {
                        Stub.b().sendIntent2Process(str, intent);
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
            String str = "com.qihoo360.loader2.IPluginHost";
            if (i != 1598968902) {
                IBinder iBinder = null;
                IBinder fetchBinder;
                String readString;
                List listPlugins;
                PluginBinderInfo pluginBinderInfo;
                Intent intent;
                PluginInfo pluginInfo;
                boolean pluginUninstalled;
                switch (i) {
                    case 1:
                        parcel.enforceInterface(str);
                        installBinder(parcel.readString(), parcel.readStrongBinder());
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface(str);
                        fetchBinder = fetchBinder(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeStrongBinder(fetchBinder);
                        return true;
                    case 3:
                        parcel.enforceInterface(str);
                        long fetchPersistentCookie = fetchPersistentCookie();
                        parcel2.writeNoException();
                        parcel2.writeLong(fetchPersistentCookie);
                        return true;
                    case 4:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        i2 = parcel.readInt();
                        PluginBinderInfo pluginBinderInfo2 = parcel.readInt() != 0 ? (PluginBinderInfo) PluginBinderInfo.CREATOR.createFromParcel(parcel) : null;
                        IPluginClient startPluginProcess = startPluginProcess(readString, i2, pluginBinderInfo2);
                        parcel2.writeNoException();
                        if (startPluginProcess != null) {
                            iBinder = startPluginProcess.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        if (pluginBinderInfo2 != null) {
                            parcel2.writeInt(1);
                            pluginBinderInfo2.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 5:
                        parcel.enforceInterface(str);
                        readString = attachPluginProcess(parcel.readString(), parcel.readInt(), parcel.readStrongBinder(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeString(readString);
                        return true;
                    case 6:
                        parcel.enforceInterface(str);
                        listPlugins = listPlugins();
                        parcel2.writeNoException();
                        parcel2.writeTypedList(listPlugins);
                        return true;
                    case 7:
                        parcel.enforceInterface(str);
                        regActivity(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 8:
                        parcel.enforceInterface(str);
                        unregActivity(parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 9:
                        parcel.enforceInterface(str);
                        regService(parcel.readInt(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 10:
                        parcel.enforceInterface(str);
                        unregService(parcel.readInt(), parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 11:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            pluginBinderInfo = (PluginBinderInfo) PluginBinderInfo.CREATOR.createFromParcel(parcel);
                        }
                        regPluginBinder(pluginBinderInfo, parcel.readStrongBinder());
                        parcel2.writeNoException();
                        return true;
                    case 12:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            pluginBinderInfo = (PluginBinderInfo) PluginBinderInfo.CREATOR.createFromParcel(parcel);
                        }
                        unregPluginBinder(pluginBinderInfo, parcel.readStrongBinder());
                        parcel2.writeNoException();
                        return true;
                    case 13:
                        parcel.enforceInterface(str);
                        regReceiver(parcel.readString(), parcel.readHashMap(getClass().getClassLoader()));
                        parcel2.writeNoException();
                        return true;
                    case 14:
                        parcel.enforceInterface(str);
                        unregReceiver();
                        parcel2.writeNoException();
                        return true;
                    case 15:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        String readString2 = parcel.readString();
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        onReceive(readString, readString2, intent);
                        parcel2.writeNoException();
                        return true;
                    case 16:
                        parcel.enforceInterface(str);
                        i = sumBinders(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeInt(i);
                        return true;
                    case 17:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            pluginInfo = (PluginInfo) PluginInfo.CREATOR.createFromParcel(parcel);
                        }
                        updatePluginInfo(pluginInfo);
                        parcel2.writeNoException();
                        return true;
                    case 18:
                        parcel.enforceInterface(str);
                        PluginInfo pluginDownloaded = pluginDownloaded(parcel.readString());
                        parcel2.writeNoException();
                        if (pluginDownloaded != null) {
                            parcel2.writeInt(1);
                            pluginDownloaded.writeToParcel(parcel2, 1);
                        } else {
                            parcel2.writeInt(0);
                        }
                        return true;
                    case 19:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            pluginInfo = (PluginInfo) PluginInfo.CREATOR.createFromParcel(parcel);
                        }
                        pluginUninstalled = pluginUninstalled(pluginInfo);
                        parcel2.writeNoException();
                        parcel2.writeInt(pluginUninstalled);
                        return true;
                    case 20:
                        parcel.enforceInterface(str);
                        pluginUninstalled = pluginExtracted(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(pluginUninstalled);
                        return true;
                    case 21:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        sendIntent2Process(readString, intent);
                        return true;
                    case 22:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        sendIntent2Plugin(readString, intent);
                        return true;
                    case 23:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        sendIntent2ProcessSync(readString, intent);
                        parcel2.writeNoException();
                        return true;
                    case 24:
                        parcel.enforceInterface(str);
                        readString = parcel.readString();
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        sendIntent2PluginSync(readString, intent);
                        parcel2.writeNoException();
                        return true;
                    case 25:
                        parcel.enforceInterface(str);
                        pluginUninstalled = isProcessAlive(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(pluginUninstalled);
                        return true;
                    case 26:
                        parcel.enforceInterface(str);
                        fetchBinder = queryPluginBinder(parcel.readString(), parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeStrongBinder(fetchBinder);
                        return true;
                    case 27:
                        parcel.enforceInterface(str);
                        if (parcel.readInt() != 0) {
                            intent = (Intent) Intent.CREATOR.createFromParcel(parcel);
                        }
                        listPlugins = queryPluginsReceiverList(intent);
                        parcel2.writeNoException();
                        parcel2.writeList(listPlugins);
                        return true;
                    case 28:
                        parcel.enforceInterface(str);
                        IPluginServiceServer fetchServiceServer = fetchServiceServer();
                        parcel2.writeNoException();
                        if (fetchServiceServer != null) {
                            iBinder = fetchServiceServer.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 29:
                        parcel.enforceInterface(str);
                        IPluginManagerServer fetchManagerServer = fetchManagerServer();
                        parcel2.writeNoException();
                        if (fetchManagerServer != null) {
                            iBinder = fetchManagerServer.asBinder();
                        }
                        parcel2.writeStrongBinder(iBinder);
                        return true;
                    case 30:
                        parcel.enforceInterface(str);
                        i = getTaskAffinityGroupIndex(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(i);
                        return true;
                    case 31:
                        parcel.enforceInterface(str);
                        i = getPidByProcessName(parcel.readString());
                        parcel2.writeNoException();
                        parcel2.writeInt(i);
                        return true;
                    case 32:
                        parcel.enforceInterface(str);
                        readString = getProcessNameByPid(parcel.readInt());
                        parcel2.writeNoException();
                        parcel2.writeString(readString);
                        return true;
                    case 33:
                        parcel.enforceInterface(str);
                        readString = dump();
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
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.loader2.IPluginHost");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IPluginHost)) ? new BinderParcelable(iBinder) : (IPluginHost) queryLocalInterface;
        }

        public Stub() {
            attachInterface(this, "com.qihoo360.loader2.IPluginHost");
        }

        public static IPluginHost b() {
            return Proxy.b;
        }

        public IBinder asBinder() {
            return this;
        }
    }

    String attachPluginProcess(String str, int i, IBinder iBinder, String str2) throws RemoteException;

    String dump() throws RemoteException;

    IBinder fetchBinder(String str) throws RemoteException;

    IPluginManagerServer fetchManagerServer() throws RemoteException;

    long fetchPersistentCookie() throws RemoteException;

    IPluginServiceServer fetchServiceServer() throws RemoteException;

    int getPidByProcessName(String str) throws RemoteException;

    String getProcessNameByPid(int i) throws RemoteException;

    int getTaskAffinityGroupIndex(String str) throws RemoteException;

    void installBinder(String str, IBinder iBinder) throws RemoteException;

    boolean isProcessAlive(String str) throws RemoteException;

    List<PluginInfo> listPlugins() throws RemoteException;

    void onReceive(String str, String str2, Intent intent) throws RemoteException;

    PluginInfo pluginDownloaded(String str) throws RemoteException;

    boolean pluginExtracted(String str) throws RemoteException;

    boolean pluginUninstalled(PluginInfo pluginInfo) throws RemoteException;

    IBinder queryPluginBinder(String str, String str2) throws RemoteException;

    List queryPluginsReceiverList(Intent intent) throws RemoteException;

    void regActivity(int i, String str, String str2, String str3) throws RemoteException;

    void regPluginBinder(PluginBinderInfo pluginBinderInfo, IBinder iBinder) throws RemoteException;

    void regReceiver(String str, Map map) throws RemoteException;

    void regService(int i, String str, String str2) throws RemoteException;

    void sendIntent2Plugin(String str, Intent intent) throws RemoteException;

    void sendIntent2PluginSync(String str, Intent intent) throws RemoteException;

    void sendIntent2Process(String str, Intent intent) throws RemoteException;

    void sendIntent2ProcessSync(String str, Intent intent) throws RemoteException;

    IPluginClient startPluginProcess(String str, int i, PluginBinderInfo pluginBinderInfo) throws RemoteException;

    int sumBinders(int i) throws RemoteException;

    void unregActivity(int i, String str, String str2, String str3) throws RemoteException;

    void unregPluginBinder(PluginBinderInfo pluginBinderInfo, IBinder iBinder) throws RemoteException;

    void unregReceiver() throws RemoteException;

    void unregService(int i, String str, String str2) throws RemoteException;

    void updatePluginInfo(PluginInfo pluginInfo) throws RemoteException;
}