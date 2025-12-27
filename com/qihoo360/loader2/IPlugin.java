package com.qihoo360.loader2;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;

public interface IPlugin extends IInterface {

    public static abstract class Stub extends Binder implements IPlugin {

        private static class Proxy implements IPlugin {
            public static IPlugin b;
            private IBinder a;

            public IBinder query(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.loader2.IPlugin");
                    obtain.writeString(str);
                    IBinder readStrongBinder;
                    if (this.a.transact(1, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readStrongBinder = obtain2.readStrongBinder();
                        obtain2.recycle();
                        obtain.recycle();
                        return readStrongBinder;
                    }
                    readStrongBinder = Stub.b().query(str);
                    return readStrongBinder;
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

        public static IPlugin a(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.loader2.IPlugin");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IPlugin)) ? new BinderParcelable(iBinder) : (IPlugin) queryLocalInterface;
        }

        public static IPlugin b() {
            return Proxy.b;
        }
    }

    IBinder query(String str) throws RemoteException;
}