package com.qihoo360.mobilesafe.svcmanager;

import android.content.Context;
import android.net.Uri;
import android.os.Binder;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.alibaba.android.arouter.facade.enums.RouteType;
import com.qihoo360.loader2.IPlugin.Stub;
import com.qihoo360.loader2.PluginUtils;
import com.qihoo360.mobilesafe.core.BuildConfig;
import com.qihoo360.replugin.IBinderGetter;
import com.qihoo360.replugin.base.IPC;
import com.qihoo360.replugin.ext.parser.AbstractApkParser;
import java.lang.ref.SoftReference;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class QihooServiceManager {
    private static final boolean a;
    private static final String b;
    private static Uri c = null;
    private static IServiceChannel d;
    private static Map<String, SoftReference<IBinder>> e = Collections.synchronizedMap(new HashMap());
    private static final IBinder f = new Binder();

    /* JADX WARNING: Removed duplicated region for block: B:50:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0087 A:{Catch:{ all -> 0x007c }} */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x0090 A:{SYNTHETIC, Splitter: B:41:0x0090} */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00a3  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00c0 A:{SYNTHETIC, Splitter: B:53:0x00c0} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    static void a(Context context) {
        Throwable e;
        Throwable th;
        String str = "Error closing cursor: ";
        if (a) {
            String str2 = b;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[getServerChannel] begin = ");
            stringBuilder.append(SystemClock.elapsedRealtime());
            Log.d(str2, stringBuilder.toString());
        }
        IServiceChannel iServiceChannel = d;
        if (iServiceChannel == null || !iServiceChannel.asBinder().isBinderAlive() || !d.asBinder().pingBinder()) {
            if (!IPC.isPersistentProcess()) {
                AbstractApkParser abstractApkParser = null;
                if (context != null) {
                    AbstractApkParser query;
                    void a;
                    try {
                        query = context.getContentResolver().query(b(), null, null, null, null);
                        try {
                            a = Stub.a(ServiceChannelCursor.a(query));
                            d = a;
                            if (query != null) {
                                try {
                                    query.close();
                                } catch (Exception e2) {
                                    if (a) {
                                        Log.e(b, str, e2);
                                    }
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            AbstractApkParser abstractApkParser2 = abstractApkParser;
                            abstractApkParser = query;
                            query = abstractApkParser2;
                            try {
                                if (a) {
                                }
                                if (abstractApkParser != null) {
                                }
                                a = query;
                                if (a) {
                                }
                            } catch (Throwable th2) {
                                abstractApkParser2 = abstractApkParser;
                                th = th2;
                                query = abstractApkParser2;
                                if (query != null) {
                                    try {
                                        query.close();
                                    } catch (Exception e22) {
                                        if (a) {
                                            Log.e(b, str, e22);
                                        }
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            if (query != null) {
                            }
                            throw th;
                        }
                    } catch (Exception e4) {
                        e = e4;
                        query = null;
                        if (a) {
                            Log.e(b, "Error fetching service manager binder object using provider: ", e);
                        }
                        if (abstractApkParser != null) {
                            try {
                                abstractApkParser.close();
                            } catch (Exception e5) {
                                if (a) {
                                    Log.e(b, str, e5);
                                }
                            }
                        }
                        a = query;
                        if (a) {
                        }
                    }
                    if (a) {
                        String str3 = b;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("[getServerChannel] end = ");
                        stringBuilder2.append(SystemClock.elapsedRealtime());
                        Log.d(str3, stringBuilder2.toString());
                    }
                }
            }
        }
    }

    public static IBinder getService(Context context, String str) {
        IBinder iBinder;
        String str2;
        StringBuilder stringBuilder;
        boolean z = a;
        if (z) {
            String str3 = b;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("[getService] begin = ");
            stringBuilder2.append(SystemClock.elapsedRealtime());
            Log.d(str3, stringBuilder2.toString());
        }
        SoftReference softReference = (SoftReference) e.get(str);
        String str4 = "[getService] end = ";
        if (softReference != null) {
            iBinder = (IBinder) softReference.get();
            if (iBinder != null) {
                if (iBinder.isBinderAlive() && iBinder.pingBinder()) {
                    if (z) {
                        str2 = b;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("[getService] Found service from cache: ");
                        stringBuilder3.append(str);
                        Log.d(str2, stringBuilder3.toString());
                        stringBuilder = new StringBuilder();
                        stringBuilder.append(str4);
                        stringBuilder.append(SystemClock.elapsedRealtime());
                        Log.d(str2, stringBuilder.toString());
                    }
                    return iBinder;
                }
                e.remove(str);
            }
        } else {
            iBinder = null;
        }
        void a = PluginUtils.a(context);
        if (a == null) {
            return null;
        }
        try {
            iBinder = a.getService(str);
            if (iBinder != null) {
                if (z) {
                    String str5 = b;
                    StringBuilder stringBuilder4 = new StringBuilder();
                    stringBuilder4.append("[getService] Found service from remote service channel: ");
                    stringBuilder4.append(str);
                    Log.d(str5, stringBuilder4.toString());
                }
                iBinder = ServiceWrapper.a(context, str, iBinder);
                e.put(str, new SoftReference(iBinder));
            }
        } catch (RemoteException e) {
            if (a) {
                Log.e(b, "[getService] Error when getting service from service channel...", e);
            }
        }
        if (a) {
            str2 = b;
            stringBuilder = new StringBuilder();
            stringBuilder.append(str4);
            stringBuilder.append(SystemClock.elapsedRealtime());
            Log.d(str2, stringBuilder.toString());
        }
        return iBinder;
    }

    public static IBinder getPluginService(Context context, String str, String str2) {
        IBinder service = getService(context, str2);
        if (service != null) {
            return service;
        }
        void a = PluginUtils.a(context);
        if (a == null) {
            return null;
        }
        try {
            service = a.getPluginService(str, str2, f);
            PluginServiceReferenceManager.g(context, str, str2, service);
        } catch (RemoteException e) {
            if (a) {
                Log.e(b, "[getPluginService] Error when getting plugin service from service channel...", e);
            }
        }
        return service;
    }

    static {
        boolean z = BuildConfig.a;
        a = z;
        b = z ? "QihooServiceManager" : QihooServiceManager.class.getSimpleName();
    }

    public static boolean addService(Context context, String str, IBinder iBinder) {
        void a = PluginUtils.a(context);
        if (a == null) {
            return false;
        }
        try {
            a.addService(str, iBinder);
        } catch (RemoteException e) {
            if (a) {
                Log.e(b, "Add service failed...", e);
            }
        }
        return true;
    }

    public static boolean addService(Context context, String str, IBinderGetter iBinderGetter) {
        void a = PluginUtils.a(context);
        if (a == null) {
            return false;
        }
        try {
            a.addServiceDelayed(str, iBinderGetter);
        } catch (RemoteException e) {
            if (a) {
                Log.e(b, "Add service failed...", e);
            }
        }
        return true;
    }

    static void c(Context context, String str, String str2) {
        void a = PluginUtils.a(context);
        if (a != null) {
            try {
                a.onPluginServiceRefReleased(str, str2);
            } catch (RemoteException e) {
                if (a) {
                    Log.d(b, "Error releaseing plugin service reference: ", e);
                }
            }
        }
    }

    public static boolean removeService(Context context, String str, IBinder iBinder) {
        void a = PluginUtils.a(context);
        if (a == null) {
            return false;
        }
        try {
            a.removeService(str);
        } catch (RemoteException e) {
            if (a) {
                Log.e(b, "Remove service failed...", e);
            }
        }
        return true;
    }

    static Uri b() {
        if (c == null) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("content://");
            stringBuilder.append(ServiceProvider.b);
            stringBuilder.append("/");
            stringBuilder.append("severchannel");
            c = RouteType.parse(stringBuilder.toString());
        }
        return c;
    }
}