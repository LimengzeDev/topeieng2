package com.qihoo360.mobilesafe.svcmanager;

import android.os.IBinder;
import android.os.IBinder.DeathRecipient;
import android.os.RemoteException;
import android.util.Log;
import com.alibaba.android.arouter.thread.CancelableCountDownLatch;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.loader2.MP;
import com.qihoo360.loader2.MP.PluginBinder;
import com.qihoo360.mobilesafe.core.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.locks.ReentrantLock;

class PluginServiceRecord extends ReentrantLock {
    private static final boolean e;
    private static final String f;
    private static final long serialVersionUID = 1964598149985081920L;
    final String a;
    final String b;
    PluginBinder c;
    ArrayList<ProcessRecord> d = new CancelableCountDownLatch(4);

    class ProcessRecord implements DeathRecipient {
        final int a;
        private int b;

        private ProcessRecord(int i, IBinder iBinder) {
            this.a = i;
            try {
                iBinder.linkToDeath(this, 0);
            } catch (RemoteException unused) {
                if (PluginServiceRecord.e) {
                    Log.d(PluginServiceRecord.f, "Error when linkToDeath: ");
                }
            }
            this.b = 1;
        }

        private int d() {
            int i = this.b - 1;
            this.b = i;
            return i;
        }

        private int e() {
            int i = this.b + 1;
            this.b = i;
            return i;
        }

        public void binderDied() {
            PluginServiceRecord pluginServiceRecord = PluginServiceRecord.this;
            PluginServiceManager.c(pluginServiceRecord.a, pluginServiceRecord.b, this.a);
        }
    }

    int e(int i) {
        lock();
        try {
            ProcessRecord f = f(i);
            if (f != null && f.d() <= 0) {
                this.d.remove(f);
            }
            if (e) {
                String str = f;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("[decrementProcessRef] remaining ref count: ");
                stringBuilder.append(h());
                Log.d(str, stringBuilder.toString());
            }
            i = h();
            unlock();
            return i;
        } catch (Exception e) {
            if (e) {
                Log.d(f, "Error decrement reference: ", e);
            }
            unlock();
            return -1;
        } catch (Throwable th) {
            unlock();
            throw th;
        }
    }

    IBinder g(int i, IBinder iBinder) {
        lock();
        try {
            if (this.c == null) {
                this.c = MP.a(this.a, IPluginManager.PROCESS_AUTO, this.b);
            }
            if (this.c == null) {
                unlock();
                return null;
            }
            d(i, iBinder);
            IBinder iBinder2 = this.c.d;
            unlock();
            return iBinder2;
        } catch (Exception e) {
            if (e) {
                Log.d(f, "Error getting plugin service: ", e);
            }
            unlock();
            return null;
        } catch (Throwable th) {
            unlock();
            throw th;
        }
    }

    int j(int i) {
        lock();
        try {
            ProcessRecord f = f(i);
            if (f != null) {
                this.d.remove(f);
            }
            i = h();
            unlock();
            return i;
        } catch (Exception e) {
            if (e) {
                Log.d(f, "Error decrement reference: ", e);
            }
            unlock();
            return -1;
        } catch (Throwable th) {
            unlock();
            throw th;
        }
    }

    private void d(int i, IBinder iBinder) {
        ProcessRecord f = f(i);
        if (f != null) {
            f.e();
        } else {
            this.d.add(new ProcessRecord(i, iBinder));
        }
        if (e) {
            String str = f;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("[addNewRecordInternal] remaining ref count: ");
            stringBuilder.append(h());
            Log.d(str, stringBuilder.toString());
        }
    }

    PluginServiceRecord(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    static {
        boolean z = BuildConfig.a;
        e = z;
        f = z ? "PluginServiceRecord" : PluginServiceRecord.class.getSimpleName();
    }

    private ProcessRecord f(int i) {
        Iterator it = this.d.iterator();
        while (it.hasNext()) {
            ProcessRecord processRecord = (ProcessRecord) it.next();
            if (processRecord.a == i) {
                return processRecord;
            }
        }
        return null;
    }

    private int h() {
        Iterator it = this.d.iterator();
        int i = 0;
        while (it.hasNext()) {
            i += ((ProcessRecord) it.next()).b;
        }
        return i;
    }

    boolean i() {
        PluginBinder pluginBinder = this.c;
        if (pluginBinder != null) {
            IBinder iBinder = pluginBinder.d;
            if (iBinder != null && iBinder.isBinderAlive() && this.c.d.pingBinder()) {
                return true;
            }
        }
        return false;
    }
}