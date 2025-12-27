package com.qihoo360.replugin.component.service;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.utils.basic.ArrayMap;
import com.qihoo360.replugin.utils.basic.SimpleArrayMap;

public class PluginServiceDispatcherManager {
    private static final byte[] c = new byte[0];
    private ArrayMap<Context, ArrayMap<ServiceConnection, ServiceDispatcher>> a = new ArrayMap();
    private ArrayMap<Context, ArrayMap<ServiceConnection, ServiceDispatcher>> b = new ArrayMap();

    /* JADX WARNING: Missing block: B:17:0x0053, code:
            return r2;
     */
    /* JADX WARNING: Missing block: B:26:0x0092, code:
            return null;
     */
    /* JADX WARNING: Missing block: B:32:0x00bc, code:
            return null;
     */
    /* JADX WARNING: Missing block: B:37:0x00df, code:
            return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ServiceDispatcher a(Context context, ServiceConnection serviceConnection) {
        synchronized (c) {
            IllegalArgumentException uniqueKeyTreeMap;
            ArrayMap arrayMap = (ArrayMap) this.a.get(context);
            if (arrayMap != null) {
                ServiceDispatcher serviceDispatcher = (ServiceDispatcher) arrayMap.get(serviceConnection);
                if (serviceDispatcher != null) {
                    arrayMap.remove(serviceConnection);
                    serviceDispatcher.e();
                    if (arrayMap.size() == 0) {
                        this.a.remove(context);
                    }
                    if ((serviceDispatcher.f() & 2) != 0) {
                        SimpleArrayMap simpleArrayMap = (ArrayMap) this.b.get(context);
                        if (simpleArrayMap == null) {
                            simpleArrayMap = new ArrayMap();
                            this.b.put(context, simpleArrayMap);
                        }
                        uniqueKeyTreeMap = new UniqueKeyTreeMap("Originally unbound here:");
                        uniqueKeyTreeMap.fillInStackTrace();
                        serviceDispatcher.j(uniqueKeyTreeMap);
                        simpleArrayMap.put(serviceConnection, serviceDispatcher);
                    }
                }
            }
            arrayMap = (ArrayMap) this.b.get(context);
            if (arrayMap != null) {
                ServiceDispatcher serviceDispatcher2 = (ServiceDispatcher) arrayMap.get(serviceConnection);
                if (serviceDispatcher2 != null) {
                    RuntimeException i = serviceDispatcher2.i();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unbinding Service ");
                    stringBuilder.append(serviceConnection);
                    stringBuilder.append(" that was already unbound");
                    IllegalArgumentException illegalArgumentException = new IllegalArgumentException(stringBuilder.toString(), i);
                    if (LogDebug.a) {
                        Log.e("PSDM", "forgetServiceDispatcher(): Unbind Error!", illegalArgumentException);
                    }
                }
            }
            StringBuilder stringBuilder2;
            if (context == null) {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Unbinding Service ");
                stringBuilder2.append(serviceConnection);
                stringBuilder2.append(" from Context that is no longer in use");
                IllegalStateException uniqueKeyTreeMap2 = new UniqueKeyTreeMap(stringBuilder2.toString());
                if (LogDebug.a) {
                    Log.e("PSDM", "forgetServiceDispatcher(): Unbind Error!", uniqueKeyTreeMap2);
                }
            } else {
                stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Service not registered: ");
                stringBuilder2.append(serviceConnection);
                uniqueKeyTreeMap = new UniqueKeyTreeMap(stringBuilder2.toString());
                if (LogDebug.a) {
                    Log.e("PSDM", "forgetServiceDispatcher(): Unbind Error!", uniqueKeyTreeMap);
                }
            }
        }
    }

    public ServiceDispatcher b(ServiceConnection serviceConnection, Context context, Handler handler, int i, int i2) {
        ServiceDispatcher serviceDispatcher;
        synchronized (c) {
            serviceDispatcher = null;
            SimpleArrayMap simpleArrayMap = (ArrayMap) this.a.get(context);
            if (simpleArrayMap != null) {
                serviceDispatcher = (ServiceDispatcher) simpleArrayMap.get(serviceConnection);
            }
            if (serviceDispatcher == null) {
                ServiceDispatcher serviceDispatcher2 = new ServiceDispatcher(serviceConnection, context, handler, i, i2);
                if (simpleArrayMap == null) {
                    simpleArrayMap = new ArrayMap();
                    this.a.put(context, simpleArrayMap);
                }
                simpleArrayMap.put(serviceConnection, serviceDispatcher2);
            } else {
                serviceDispatcher.k(context, handler);
            }
        }
        return serviceDispatcher;
    }
}