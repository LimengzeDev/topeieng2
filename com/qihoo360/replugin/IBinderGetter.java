package com.qihoo360.replugin;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.qihoo360.loader2.BinderCursor.BinderParcelable;
import com.qihoo360.loader2.IPlugin;

public interface IBinderGetter extends IInterface {

    public static abstract class Stub extends Binder implements IBinderGetter {

        private static class Proxy implements IBinderGetter {
            public static IBinderGetter b;
            private IBinder a;

            public IBinder get() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.qihoo360.replugin.IBinderGetter");
                    IBinder readStrongBinder;
                    if (this.a.transact(1, obtain, obtain2, 0) || Stub.b() == null) {
                        obtain2.readException();
                        readStrongBinder = obtain2.readStrongBinder();
                        obtain2.recycle();
                        obtain.recycle();
                        return readStrongBinder;
                    }
                    readStrongBinder = Stub.b().get();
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
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.qihoo360.replugin.IBinderGetter");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof IBinderGetter)) ? new BinderParcelable(iBinder) : (IBinderGetter) queryLocalInterface;
        }

        public static IBinderGetter b() {
            return Proxy.b;
        }
    }

    IBinder get() throws RemoteException;
}