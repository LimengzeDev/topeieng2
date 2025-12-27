package com.qihoo360.loader2;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.LayoutInflater.Factory;
import android.view.View;
import android.view.ViewStub;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.i.Factory2;
import com.qihoo360.loader.utils2.FilePermissionUtils;
import com.qihoo360.replugin.ContextInjector;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.service.PluginServiceClient;
import com.qihoo360.replugin.component.utils.PluginClientHelper.ShouldCallSystem;
import com.qihoo360.replugin.ext.parser.ApkParser;
import com.qihoo360.replugin.helper.LogDebug;
import com.qihoo360.replugin.helper.LogRelease;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.lang.reflect.Constructor;

public class PluginContext extends ContextThemeWrapper {
    private final ClassLoader a;
    private final Resources b;
    private final String c;
    private final Loader d;
    private final Object e = new Object();
    private File f;
    private File g;
    private LayoutInflater h;
    private ContextInjector i;
    Factory j = new Factory() {
        public View onCreateView(String str, Context context, AttributeSet attributeSet) {
            return PluginContext.this.c(str, context, attributeSet);
        }
    };

    /* JADX WARNING: Removed duplicated region for block: B:34:0x009b A:{SYNTHETIC, Splitter: B:34:0x009b} */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0069  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final View c(String str, Context context, AttributeSet attributeSet) {
        String str2 = " name=";
        String str3 = "ws001";
        StringBuilder stringBuilder;
        if (this.d.o.contains(str)) {
            if (LogDebug.a && RePlugin.getConfig().i()) {
                stringBuilder = new StringBuilder();
                stringBuilder.append("layout.cache: ignore plugin=");
                stringBuilder.append(this.c);
                stringBuilder.append(str2);
                stringBuilder.append(str);
                PluginServiceManager.a(str3, stringBuilder.toString());
            }
            return null;
        }
        StringBuilder stringBuilder2;
        Constructor constructor = (Constructor) this.d.p.get(str);
        String str4 = ": Error inflating mobilesafe class ";
        if (constructor == null) {
            Object obj;
            Class loadClass;
            try {
                loadClass = this.a.loadClass(str);
                if (loadClass != null) {
                    try {
                        if (loadClass != ViewStub.class) {
                            if (loadClass.getClassLoader() == this.a) {
                                obj = 1;
                                if (obj != null) {
                                    if (LogDebug.a && RePlugin.getConfig().i()) {
                                        stringBuilder = new StringBuilder();
                                        stringBuilder.append("layout.cache: new ignore plugin=");
                                        stringBuilder.append(this.c);
                                        stringBuilder.append(str2);
                                        stringBuilder.append(str);
                                        PluginServiceManager.a(str3, stringBuilder.toString());
                                    }
                                    this.d.o.add(str);
                                    return null;
                                }
                                try {
                                    constructor = loadClass.getConstructor(new Class[]{Context.class, AttributeSet.class});
                                    if (LogDebug.a) {
                                        stringBuilder2 = new StringBuilder();
                                        stringBuilder2.append("layout.cache: new constructor. plugin=");
                                        stringBuilder2.append(this.c);
                                        stringBuilder2.append(str2);
                                        stringBuilder2.append(str);
                                        PluginServiceManager.a(str3, stringBuilder2.toString());
                                    }
                                    this.d.p.put(str, constructor);
                                } catch (Exception e) {
                                    stringBuilder2 = new StringBuilder();
                                    stringBuilder2.append(attributeSet.getPositionDescription());
                                    stringBuilder2.append(str4);
                                    stringBuilder2.append(str);
                                    throw new InflateException(stringBuilder2.toString(), e);
                                }
                            }
                        }
                    } catch (ClassNotFoundException unused) {
                    }
                }
            } catch (ClassNotFoundException unused2) {
                loadClass = null;
            }
            obj = null;
            if (obj != null) {
            }
        }
        try {
            View view = (View) constructor.newInstance(new Object[]{context, attributeSet});
            if (LogDebug.a && RePlugin.getConfig().i()) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("layout.cache: create view ok. plugin=");
                stringBuilder3.append(this.c);
                stringBuilder3.append(str2);
                stringBuilder3.append(str);
                PluginServiceManager.a(str3, stringBuilder3.toString());
            }
            return view;
        } catch (Exception e2) {
            stringBuilder2 = new StringBuilder();
            stringBuilder2.append(attributeSet.getPositionDescription());
            stringBuilder2.append(str4);
            stringBuilder2.append(str);
            throw new InflateException(stringBuilder2.toString(), e2);
        }
    }

    /* JADX WARNING: Missing block: B:21:0x005f, code:
            return r4.g;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public File getCacheDir() {
        synchronized (this.e) {
            if (this.g == null) {
                this.g = new File(b(), "cache");
            }
            if (!this.g.exists()) {
                if (this.g.mkdirs()) {
                    FilePermissionUtils.b(this.g.getPath(), 505, -1, -1);
                } else if (this.g.exists()) {
                    File file = this.g;
                    return file;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to create cache directory ");
                    stringBuilder.append(this.g.getAbsolutePath());
                    LogRelease.b("ws001", stringBuilder.toString());
                    return null;
                }
            }
        }
    }

    public File getFilesDir() {
        synchronized (this.e) {
            File file;
            if (this.f == null) {
                this.f = new File(b(), "files");
            }
            if (!this.f.exists()) {
                if (this.f.mkdirs()) {
                    FilePermissionUtils.b(this.f.getPath(), 505, -1, -1);
                } else if (this.f.exists()) {
                    file = this.f;
                    return file;
                } else {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Unable to create files directory ");
                    stringBuilder.append(this.f.getPath());
                    LogRelease.b("ws001", stringBuilder.toString());
                    return null;
                }
            }
            file = this.f;
            return file;
        }
    }

    private final File b() {
        File file = new File(getBaseContext().getFilesDir(), "plugins_v3_data");
        String str = "can't create dir: ";
        String str2 = "ws001";
        if (!file.exists()) {
            if (file.mkdir()) {
                e(file.getPath(), 0, 505);
            } else {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(file.getAbsolutePath());
                LogRelease.b(str2, stringBuilder.toString());
                return null;
            }
        }
        File d = d(file, this.c);
        if (!d.exists()) {
            if (d.mkdir()) {
                e(d.getPath(), 0, 505);
            } else {
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append(str);
                stringBuilder2.append(d.getAbsolutePath());
                LogRelease.b(str2, stringBuilder2.toString());
                return null;
            }
        }
        return d;
    }

    public PluginContext(Context context, int i, ClassLoader classLoader, Resources resources, String str, Loader loader) {
        super(context, i);
        this.a = classLoader;
        this.b = resources;
        this.c = str;
        this.d = loader;
        this.i = RePlugin.getConfig().b().createContextInjector();
    }

    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return super.getSystemService(str);
        }
        if (this.h == null) {
            LayoutInflater cloneInContext = ((LayoutInflater) super.getSystemService(str)).cloneInContext(this);
            this.h = cloneInContext;
            cloneInContext.setFactory(this.j);
            this.h = this.h.cloneInContext(this);
        }
        return this.h;
    }

    public FileOutputStream openFileOutput(String str, int i) throws FileNotFoundException {
        boolean z = (32768 & i) != 0;
        File d = d(getFilesDir(), str);
        FileOutputStream fileOutputStream;
        try {
            fileOutputStream = new FileOutputStream(d, z);
            e(d.getPath(), i, 0);
            return fileOutputStream;
        } catch (FileNotFoundException unused) {
            File parentFile = d.getParentFile();
            parentFile.mkdir();
            FilePermissionUtils.b(parentFile.getPath(), 504, -1, -1);
            fileOutputStream = new FileOutputStream(d, z);
            e(d.getPath(), i, 0);
            return fileOutputStream;
        }
    }

    public void startActivity(Intent intent) {
        if (!Factory2.startActivity((Context) this, intent)) {
            ContextInjector contextInjector = this.i;
            if (contextInjector != null) {
                contextInjector.startActivityBefore(intent);
            }
            super.startActivity(intent);
            contextInjector = this.i;
            if (contextInjector != null) {
                contextInjector.startActivityAfter(intent);
            }
        }
    }

    public void startActivity(Intent intent, Bundle bundle) {
        if (!Factory2.startActivity((Context) this, intent)) {
            ContextInjector contextInjector = this.i;
            if (contextInjector != null) {
                contextInjector.startActivityBefore(intent, bundle);
            }
            super.startActivity(intent, bundle);
            contextInjector = this.i;
            if (contextInjector != null) {
                contextInjector.startActivityAfter(intent, bundle);
            }
        }
    }

    public File getDir(String str, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("app_");
        stringBuilder.append(str);
        File d = d(b(), stringBuilder.toString());
        if (!d.exists()) {
            d.mkdir();
            e(d.getPath(), i, 505);
        }
        return d;
    }

    public boolean bindService(Intent intent, ServiceConnection serviceConnection, int i) {
        if (this.d.d.a.getFrameworkVersion() <= 2) {
            return super.bindService(intent, serviceConnection, i);
        }
        try {
            intent = PluginServiceClient.bindService(this, intent, serviceConnection, i, true);
            return intent;
        } catch (ShouldCallSystem unused) {
            return super.bindService(intent, serviceConnection, i);
        }
    }

    public Context getApplicationContext() {
        if (this.d.d.a.getFrameworkVersion() <= 2) {
            return super.getApplicationContext();
        }
        return this.d.d.k == null ? this : this.d.d.k.f();
    }

    public boolean stopService(Intent intent) {
        if (this.d.d.a.getFrameworkVersion() <= 2) {
            return super.stopService(intent);
        }
        try {
            intent = PluginServiceClient.stopService(this, intent, true);
            return intent;
        } catch (ShouldCallSystem unused) {
            return super.stopService(intent);
        }
    }

    public void unbindService(ServiceConnection serviceConnection) {
        if (this.d.d.a.getFrameworkVersion() <= 2) {
            super.unbindService(serviceConnection);
            return;
        }
        try {
            super.unbindService(serviceConnection);
        } catch (Throwable unused) {
        }
        PluginServiceClient.unbindService(this, serviceConnection, false);
    }

    private final File d(File file, String str) {
        if (str.indexOf(File.separatorChar) < 0) {
            return new File(file, str);
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("File ");
        stringBuilder.append(str);
        stringBuilder.append(" contains a path separator");
        throw new UniqueKeyTreeMap(stringBuilder.toString());
    }

    private final void e(String str, int i, int i2) {
        i2 |= 432;
        if (LogDebug.a) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("File ");
            stringBuilder.append(str);
            stringBuilder.append(": mode=0x");
            stringBuilder.append(Integer.toHexString(i));
            stringBuilder.append(", perms=0x");
            stringBuilder.append(Integer.toHexString(i2));
            PluginServiceManager.a("ws001", stringBuilder.toString());
        }
        FilePermissionUtils.b(str, i2, -1, -1);
    }

    public ApplicationInfo getApplicationInfo() {
        return this.d.d.a.getFrameworkVersion() <= 2 ? super.getApplicationInfo() : this.d.i.getApplication();
    }

    public AssetManager getAssets() {
        Resources resources = this.b;
        return resources != null ? resources.getAssets() : super.getAssets();
    }

    public String getPackageCodePath() {
        return this.d.d.a.getFrameworkVersion() <= 2 ? super.getPackageCodePath() : this.d.c;
    }

    public boolean deleteFile(String str) {
        return d(getFilesDir(), str).delete();
    }

    public ClassLoader getClassLoader() {
        ClassLoader classLoader = this.a;
        return classLoader != null ? classLoader : super.getClassLoader();
    }

    public Resources getResources() {
        Resources resources = this.b;
        return resources != null ? resources : super.getResources();
    }

    public SharedPreferences getSharedPreferences(String str, int i) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("plugin_");
        stringBuilder.append(str);
        return super.getSharedPreferences(stringBuilder.toString(), i);
    }

    public FileInputStream openFileInput(String str) throws FileNotFoundException {
        return new ApkParser(d(getFilesDir(), str));
    }

    public File getFileStreamPath(String str) {
        return d(getFilesDir(), str);
    }

    public String getPackageName() {
        return super.getPackageName();
    }

    /*  JADX ERROR: NullPointerException in pass: BlockSplitter
        java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
        	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public android.content.ComponentName startService(android.content.Intent r3) {
        /*
        r2 = this;
        r0 = r2.i;
        if (r0 == 0) goto L_0x0007;
    L_0x0004:
        r0.startServiceBefore(r3);
    L_0x0007:
        r0 = r2.d;
        r0 = r0.d;
        r0 = r0.a;
        r0 = r0.getFrameworkVersion();
        r1 = 2;
        if (r0 > r1) goto L_0x0019;
    L_0x0014:
        r3 = super.startService(r3);
        return r3;
    L_0x0019:
        r0 = 1;
        r0 = com.qihoo360.replugin.component.service.PluginServiceClient.startService(r2, r3, r0);	 Catch:{ ShouldCallSystem -> 0x0028 }
        r1 = r2.i;
        if (r1 == 0) goto L_0x0025;
    L_0x0022:
        r1.startServiceAfter(r3);
    L_0x0025:
        return r0;
        r0 = move-exception;
        goto L_0x0036;
    L_0x0028:
        r0 = super.startService(r3);	 Catch:{ all -> 0x0026 }
        r1 = r2.i;
        if (r1 == 0) goto L_0x0035;
    L_0x0030:
        r1 = r2.i;
        r1.startServiceAfter(r3);
    L_0x0035:
        return r0;
    L_0x0036:
        r1 = r2.i;
        if (r1 == 0) goto L_0x003d;
    L_0x003a:
        r1.startServiceAfter(r3);
    L_0x003d:
        throw r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qihoo360.loader2.PluginContext.startService(android.content.Intent):android.content.ComponentName");
    }
}