package com.qihoo360.mobilesafe.svcmanager;

import android.content.Context;
import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.loader2.PluginUtils;
import com.qihoo360.mobilesafe.core.BuildConfig;
import java.io.FileDescriptor;

class ServiceWrapper implements IBinder, DeathRecipient {
    private static final boolean d;
    private static final String e;
    private final Context a;
    private IBinder b;
    private final String c;

    private ServiceWrapper(Context context, String str, IBinder iBinder) {
        this.a = context.getApplicationContext();
        this.b = iBinder;
        this.c = str;
        try {
            iBinder.linkToDeath(this, 0);
        } catch (RemoteException e) {
            if (d) {
                Log.d(e, "linkToDeath ex", e);
            }
        }
    }

    private IBinder b() throws RemoteException {
        IBinder iBinder = this.b;
        if (iBinder != null) {
            return iBinder;
        }
        void a = PluginUtils.a(this.a);
        if (a != null) {
            iBinder = a.getService(this.c);
            if (iBinder != null) {
                this.b = iBinder;
                return iBinder;
            }
            throw new RemoteException();
        }
        Log.e(e, "sw.grb: s is n");
        throw new RemoteException();
    }

    public static IBinder a(Context context, String str, IBinder iBinder) {
        String interfaceDescriptor;
        try {
            interfaceDescriptor = iBinder.getInterfaceDescriptor();
        } catch (RemoteException e) {
            if (d) {
                Log.d(e, "getInterfaceDescriptor()", e);
            }
            interfaceDescriptor = null;
        }
        return iBinder.queryLocalInterface(interfaceDescriptor) != null ? iBinder : new ServiceWrapper(context, str, iBinder);
    }

    public void binderDied() {
        if (d) {
            String str = e;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ServiceWrapper [binderDied]: ");
            stringBuilder.append(this.c);
            Log.d(str, stringBuilder.toString());
        }
        this.b = null;
    }

    public boolean isBinderAlive() {
        try {
            return b().isBinderAlive();
        } catch (RemoteException e) {
            if (d) {
                Log.d(e, "isBinderAlive()", e);
            }
            return false;
        }
    }

    public boolean pingBinder() {
        try {
            return b().pingBinder();
        } catch (RemoteException e) {
            if (d) {
                Log.d(e, "getRemoteBinder()", e);
            }
            return false;
        }
    }

    public IInterface queryLocalInterface(String str) {
        try {
            return b().queryLocalInterface(str);
        } catch (RemoteException e) {
            if (d) {
                Log.d(e, "queryLocalInterface()", e);
            }
            return null;
        }
    }

    static {
        boolean z = BuildConfig.a;
        d = z;
        e = z ? "ServiceWrapper" : ServiceWrapper.class.getSimpleName();
    }

    public void linkToDeath(DeathRecipient deathRecipient, int i) throws RemoteException {
        if (d) {
            throw new UniqueKeyTreeMap("ServiceWrapper does NOT support Death Recipient!");
        }
    }

    public void dump(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
        b().dump(fileDescriptor, strArr);
    }

    public String getInterfaceDescriptor() throws RemoteException {
        return b().getInterfaceDescriptor();
    }

    public boolean transact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
        return b().transact(i, parcel, parcel2, i2);
    }

    public void dumpAsync(FileDescriptor fileDescriptor, String[] strArr) throws RemoteException {
    }

    public boolean unlinkToDeath(DeathRecipient deathRecipient, int i) {
        return false;
    }
}