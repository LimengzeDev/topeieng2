package com.alibaba.android.arouter.launcher;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.ISyringe;
import java.util.concurrent.ThreadPoolExecutor;

public final class ARouter {
    public static final String AUTO_INJECT = "wmHzgD4lOj5o4241";
    public static final String RAW_URI = "NTeRQWvye18AkPd6G";
    private static volatile boolean hasInit;
    private static volatile ARouter instance;
    public static ILogger logger;

    public static ARouter getInstance() {
        if (hasInit) {
            if (instance == null) {
                synchronized (ARouter.class) {
                    if (instance == null) {
                        instance = new ARouter();
                    }
                }
            }
            return instance;
        }
        throw new UniqueKeyTreeMap("ARouter::Init::Invoke init(context) first!");
    }

    public static void init(Application application) {
        if (!hasInit) {
            ILogger iLogger = _ARouter.logger;
            logger = iLogger;
            String str = "ARouter::";
            iLogger.info(str, "ARouter init start.");
            hasInit = init(application);
            if (hasInit) {
                _ARouter.afterInit();
            }
            _ARouter.logger.info(str, "ARouter init over.");
        }
    }

    public synchronized void destroy() {
        _ARouter.destroy();
        hasInit = false;
    }

    @Deprecated
    public static synchronized void enableAutoInject() {
        synchronized (ARouter.class) {
            _ARouter.enableAutoInject();
        }
    }

    public static synchronized void monitorMode() {
        synchronized (ARouter.class) {
            _ARouter.monitorMode();
        }
    }

    public static synchronized void openDebug() {
        synchronized (ARouter.class) {
            openDebug();
        }
    }

    public static synchronized void openLog() {
        synchronized (ARouter.class) {
            openLog();
        }
    }

    public static synchronized void printStackTrace() {
        synchronized (ARouter.class) {
            _ARouter.printStackTrace();
        }
    }

    public static synchronized void setExecutor(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (ARouter.class) {
            setExecutor(threadPoolExecutor);
        }
    }

    private ARouter() {
    }

    @Deprecated
    public static void attachBaseContext() {
        _ARouter.attachBaseContext();
    }

    @Deprecated
    public static boolean canAutoInject() {
        return canAutoInject();
    }

    public static boolean debuggable() {
        return debuggable();
    }

    public static boolean isMonitorMode() {
        return _ARouter.isMonitorMode();
    }

    public static void setLogger(ILogger iLogger) {
        setLogger(iLogger);
    }

    public Postcard build(Uri uri) {
        return _ARouter.getInstance().build(uri);
    }

    public Postcard build(String str) {
        return _ARouter.getInstance().build(str);
    }

    @Deprecated
    public Postcard build(String str, String str2) {
        return _ARouter.getInstance().build(str, str2);
    }

    public void inject(Object obj) {
        ISyringe.inject(obj);
    }

    public Object navigation(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        return _ARouter.getInstance().navigation(context, postcard, i, navigationCallback);
    }

    public <T> T navigation(Class<? extends T> cls) {
        return _ARouter.getInstance().navigation(cls);
    }
}