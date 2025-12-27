package com.qihoo360.mobilesafe.svcmanager;

import android.content.Context;
import android.os.IBinder;
import android.util.Log;
import com.qihoo360.mobilesafe.core.BuildConfig;
import java.lang.ref.PhantomReference;
import java.lang.ref.ReferenceQueue;
import java.util.ArrayList;

class PluginServiceReferenceManager {
    private static final boolean a;
    private static final String b;
    private static Context c = null;
    private static ArrayList<ServicePhantomRef> d = new ArrayList();
    private static ReferenceQueue<IBinder> e = new ReferenceQueue();
    private static Thread f = null;

    private static class ServicePhantomRef extends PhantomReference<IBinder> {
        final String a;
        final String b;

        public ServicePhantomRef(String str, String str2, IBinder iBinder, ReferenceQueue<? super IBinder> referenceQueue) {
            super(iBinder, referenceQueue);
            this.a = str;
            this.b = str2;
        }
    }

    static synchronized void g(Context context, String str, String str2, IBinder iBinder) {
        synchronized (PluginServiceReferenceManager.class) {
            c = context.getApplicationContext();
            synchronized (d) {
                d.add(new ServicePhantomRef(str, str2, iBinder, e));
            }
            if (f == null) {
                h();
            }
        }
    }

    static {
        boolean z = BuildConfig.a;
        a = z;
        b = z ? "PluginServiceReferenceManager" : PluginServiceReferenceManager.class.getSimpleName();
    }

    private static synchronized void h() {
        synchronized (PluginServiceReferenceManager.class) {
            f = new Thread() {
                public void run() {
                    Object obj = null;
                    while (obj == null) {
                        synchronized (PluginServiceReferenceManager.d) {
                            int size = PluginServiceReferenceManager.d.size();
                            if (size > 0) {
                                for (ServicePhantomRef servicePhantomRef = (ServicePhantomRef) PluginServiceReferenceManager.e.poll(); servicePhantomRef != null; servicePhantomRef = (ServicePhantomRef) PluginServiceReferenceManager.e.poll()) {
                                    if (PluginServiceReferenceManager.a) {
                                        String d = PluginServiceReferenceManager.b;
                                        StringBuilder stringBuilder = new StringBuilder();
                                        stringBuilder.append("Plugin service ref released: ");
                                        stringBuilder.append(servicePhantomRef.b);
                                        Log.d(d, stringBuilder.toString());
                                    }
                                    PluginServiceReferenceManager.d.remove(servicePhantomRef);
                                    size--;
                                    QihooServiceManager.c(PluginServiceReferenceManager.c, servicePhantomRef.a, servicePhantomRef.b);
                                }
                            }
                            if (size <= 0) {
                                PluginServiceReferenceManager.f = null;
                                obj = 1;
                            }
                        }
                        if (obj == null) {
                            try {
                                Thread.sleep(5000);
                            } catch (InterruptedException e) {
                                if (PluginServiceReferenceManager.a) {
                                    Log.d(PluginServiceReferenceManager.b, "Thread sleeping interrupted: ", e);
                                }
                            }
                        }
                    }
                    if (PluginServiceReferenceManager.a) {
                        Log.d(PluginServiceReferenceManager.b, "sMonitorThread quits... ");
                    }
                }
            };
            if (a) {
                Log.d(b, "Start monitoring...");
            }
            f.setPriority(5);
            f.start();
        }
    }

    PluginServiceReferenceManager() {
    }
}