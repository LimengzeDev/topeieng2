package com.qihoo360.loader2.mgr;

import android.content.ComponentName;
import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.loader2.IPlugin;

public interface IServiceConnection extends IInterface {

    public static abstract class Stub extends Binder implements IServiceConnection {

        private static class Proxy implements IServiceConnection {
            public static IServiceConnection b;
            private IBinder a;

            public void connected(ComponentName componentName, IBinder iBinder) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.mgr.IServiceConnection");
                    if (componentName != null) {
                        obtain.writeInt(1);
                        componentName.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    obtain.writeStrongBinder(iBinder);
                    if (this.a.transact(1, obtain, null, 1) || Stub.b() == null) {
                        obtain.recycle();
                    } else {
                        Stub.b().connected(componentName, iBinder);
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
            String str = "com.qihoo360.loader2.mgr.IServiceConnection";
            if (i == 1) {
                parcel.enforceInterface(str);
                connected(parcel.readInt() != 0 ? (ComponentName) ComponentName.CREATOR.createFromParcel(parcel) : null, parcel.readStrongBinder());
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
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.loader2.mgr.IServiceConnection");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IServiceConnection)) ? new BinderParcelable(iBinder) : (IServiceConnection) queryLocalInterface;
        }

        public Stub() {
            attachInterface(this, "com.qihoo360.loader2.mgr.IServiceConnection");
        }

        public static IServiceConnection b() {
            return Proxy.b;
        }

        public IBinder asBinder() {
            return this;
        }
    }

    void connected(ComponentName componentName, IBinder iBinder) throws RemoteException;
}