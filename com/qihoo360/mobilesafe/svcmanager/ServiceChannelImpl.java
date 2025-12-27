package com.qihoo360.mobilesafe.svcmanager;

import android.database.MatrixCursor;
import android.os.Binder;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.mobilesafe.svcmanager.IServiceChannel.Stub;
import com.qihoo360.replugin.IBinderGetter;
import java.util.concurrent.ConcurrentHashMap;

class ServiceChannelImpl {
    private static final boolean a;
    private static final String b;
    private static ConcurrentHashMap<String, IBinder> c = new ConcurrentHashMap();
    private static ConcurrentHashMap<String, IBinderGetter> d = new ConcurrentHashMap();
    static Stub e;
    static MatrixCursor f;

    static {
        boolean z = BuildConfig.a;
        a = z;
        b = z ? "ServiceChannelImpl" : ServiceChannelImpl.class.getSimpleName();
        AnonymousClass1 anonymousClass1 = new Stub() {
            public IBinder getService(String str) throws RemoteException {
                String b;
                StringBuilder stringBuilder;
                if (ServiceChannelImpl.a) {
                    b = ServiceChannelImpl.b;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("[getService] --> serviceName = ");
                    stringBuilder.append(str);
                    Log.d(b, stringBuilder.toString());
                }
                if (TextUtils.isEmpty(str)) {
                    throw new IllegalArgumentException();
                }
                IBinder iBinder = (IBinder) ServiceChannelImpl.c.get(str);
                if (iBinder == null) {
                    return c(str);
                }
                if (iBinder.isBinderAlive()) {
                    if (iBinder.pingBinder()) {
                        return iBinder;
                    }
                }
                if (ServiceChannelImpl.a) {
                    b = ServiceChannelImpl.b;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("[getService] --> service died:");
                    stringBuilder.append(str);
                    Log.d(b, stringBuilder.toString());
                }
                ServiceChannelImpl.c.remove(str);
                return null;
            }

            private IBinder c(String str) {
                IBinderGetter iBinderGetter = (IBinderGetter) ServiceChannelImpl.d.get(str);
                if (iBinderGetter == null) {
                    return null;
                }
                try {
                    IBinder iBinder = iBinderGetter.get();
                    addService(str, iBinder);
                    return iBinder;
                } catch (DeadObjectException e) {
                    if (ServiceChannelImpl.a) {
                        e.printStackTrace();
                    }
                    ServiceChannelImpl.d.remove(str);
                    return null;
                } catch (RemoteException e2) {
                    if (ServiceChannelImpl.a) {
                        e2.printStackTrace();
                    }
                    return null;
                }
            }

            public void addService(String str, IBinder iBinder) throws RemoteException {
                ServiceChannelImpl.c.put(str, iBinder);
            }

            public void addServiceDelayed(String str, IBinderGetter iBinderGetter) throws RemoteException {
                ServiceChannelImpl.d.put(str, iBinderGetter);
            }

            public IBinder getPluginService(String str, String str2, IBinder iBinder) throws RemoteException {
                return PluginServiceManager.b(str, str2, Binder.getCallingPid(), iBinder);
            }

            public void onPluginServiceRefReleased(String str, String str2) throws RemoteException {
                PluginServiceManager.d(str, str2, Binder.getCallingPid());
            }

            public void removeService(String str) throws RemoteException {
                ServiceChannelImpl.c.remove(str);
            }
        };
        e = anonymousClass1;
        f = ServiceChannelCursor.b(anonymousClass1);
    }

    ServiceChannelImpl() {
    }
}