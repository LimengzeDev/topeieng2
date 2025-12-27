package com.alibaba.android.arouter.launcher;

import android.app.Activity;
import android.app.Application;
import android.app.Fragment;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.widget.Toast;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.core.InstrumentationHook;
import com.alibaba.android.arouter.core.LogisticsCenter;
import com.alibaba.android.arouter.exception.NoRouteFoundException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.callback.InterceptorCallback;
import com.alibaba.android.arouter.facade.callback.NavigationCallback;
import com.alibaba.android.arouter.facade.service.AutowiredService;
import com.alibaba.android.arouter.facade.service.DegradeService;
import com.alibaba.android.arouter.facade.service.InterceptorService;
import com.alibaba.android.arouter.facade.service.PathReplaceService;
import com.alibaba.android.arouter.facade.service.PretreatmentService;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.thread.DefaultPoolExecutor;
import com.alibaba.android.arouter.utils.TextUtils;
import com.qihoo360.i.Factory2;
import com.xs.utils.LocalLog;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.concurrent.ThreadPoolExecutor;

final class _ARouter {
    private static volatile boolean autoInject = false;
    private static volatile boolean debuggable = false;
    private static volatile ThreadPoolExecutor executor = DefaultPoolExecutor.getInstance();
    private static volatile boolean hasInit = false;
    private static volatile _ARouter instance = null;
    private static InterceptorService interceptorService;
    static ILogger logger = new UniqueKeyTreeMap("ARouter::");
    private static Context mContext;
    private static Handler mHandler;
    private static volatile boolean monitorMode = false;

    /* renamed from: com.alibaba.android.arouter.launcher._ARouter$4 */
    static /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;

        /*  JADX ERROR: NullPointerException in pass: BlockSplitter
            java.lang.NullPointerException: Attempt to invoke virtual method 'boolean jadx.core.dex.attributes.AttrNode.contains(jadx.core.dex.attributes.AType)' on a null object reference
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.connectExceptionHandlers(Unknown Source:64)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.setupConnections(Unknown Source:58)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.splitBasicBlocks(Unknown Source:22)
            	at jadx.core.dex.visitors.blocksmaker.BlockSplitter.visit(Unknown Source:13)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
            	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:51)
            	at jadx.core.ProcessClass.process(Unknown Source:54)
            	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
            	at jadx.core.ProcessClass.process(Unknown Source:68)
            	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
            	at jadx.api.JavaClass.decompile(Unknown Source:19)
            */
        static {
            /*
            r0 = com.alibaba.android.arouter.facade.enums.RouteType.values();
            r0 = r0.length;
            r0 = new int[r0];
            $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType = r0;
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.ACTIVITY;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0012 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0012 }
        L_0x0012:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x001d }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.PROVIDER;	 Catch:{ NoSuchFieldError -> 0x001d }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001d }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001d }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001d }
        L_0x001d:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0028 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.BOARDCAST;	 Catch:{ NoSuchFieldError -> 0x0028 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0028 }
            r2 = 3;	 Catch:{ NoSuchFieldError -> 0x0028 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0028 }
        L_0x0028:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0033 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.CONTENT_PROVIDER;	 Catch:{ NoSuchFieldError -> 0x0033 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0033 }
            r2 = 4;	 Catch:{ NoSuchFieldError -> 0x0033 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0033 }
        L_0x0033:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x003e }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.FRAGMENT;	 Catch:{ NoSuchFieldError -> 0x003e }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x003e }
            r2 = 5;	 Catch:{ NoSuchFieldError -> 0x003e }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x003e }
        L_0x003e:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0049 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.METHOD;	 Catch:{ NoSuchFieldError -> 0x0049 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0049 }
            r2 = 6;	 Catch:{ NoSuchFieldError -> 0x0049 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0049 }
        L_0x0049:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x0054 }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.SERVICE;	 Catch:{ NoSuchFieldError -> 0x0054 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0054 }
            r2 = 7;	 Catch:{ NoSuchFieldError -> 0x0054 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0054 }
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.launcher._ARouter.4.<clinit>():void");
        }
    }

    private Object _navigation(Context context, Postcard postcard, int i, NavigationCallback navigationCallback) {
        if (context == null) {
            context = mContext;
        }
        final Context context2 = context;
        int i2 = AnonymousClass4.$SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType[postcard.getType().ordinal()];
        if (i2 == 1) {
            final Intent intent = new Intent(context2, postcard.getDestination());
            intent.putExtras(postcard.getExtras());
            i2 = postcard.getFlags();
            if (-1 != i2) {
                intent.setFlags(i2);
            } else if (!(context2 instanceof Activity)) {
                intent.setFlags(268435456);
            }
            String action = postcard.getAction();
            if (!TextUtils.isEmpty(action)) {
                intent.setAction(action);
            }
            final int i3 = i;
            final Postcard postcard2 = postcard;
            final NavigationCallback navigationCallback2 = navigationCallback;
            runInMainThread(new Runnable() {
                public void run() {
                    _ARouter.this.startActivity(i3, context2, intent, postcard2, navigationCallback2);
                }
            });
            return null;
        } else if (i2 == 2) {
            return postcard.getProvider();
        } else {
            if (i2 != 3 && i2 != 4 && i2 != 5) {
                return null;
            }
            try {
                Object newInstance = postcard.getDestination().getConstructor(new Class[0]).newInstance(new Object[0]);
                if (newInstance instanceof Fragment) {
                    ((Fragment) newInstance).setArguments(postcard.getExtras());
                } else if (newInstance instanceof androidx.fragment.app.Fragment) {
                    ((androidx.fragment.app.Fragment) newInstance).setArguments(postcard.getExtras());
                }
                return newInstance;
            } catch (Exception e) {
                ILogger iLogger = logger;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Fetch fragment instance error, ");
                stringBuilder.append(TextUtils.formatStackTrace(e.getStackTrace()));
                iLogger.error("ARouter::", stringBuilder.toString());
            }
        }
    }

    protected Object navigation(Context context, final Postcard postcard, int i, NavigationCallback navigationCallback) {
        PretreatmentService pretreatmentService = (PretreatmentService) ARouter.getInstance().navigation(PretreatmentService.class);
        if (pretreatmentService != null && !pretreatmentService.onPretreatment(context, postcard)) {
            return null;
        }
        try {
            LogisticsCenter.completion(postcard);
            if (navigationCallback != null) {
                navigationCallback.onFound(postcard);
            }
            if (postcard.isGreenChannel()) {
                return _navigation(context, postcard, i, navigationCallback);
            }
            final Context context2 = context;
            final int i2 = i;
            final NavigationCallback navigationCallback2 = navigationCallback;
            final Postcard postcard2 = postcard;
            interceptorService.doInterceptions(postcard, new InterceptorCallback() {
                public void onInterrupt(Throwable th) {
                    NavigationCallback navigationCallback = navigationCallback2;
                    if (navigationCallback != null) {
                        navigationCallback.onInterrupt(postcard2);
                    }
                    ILogger iLogger = _ARouter.logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Navigation failed, termination by interceptor : ");
                    stringBuilder.append(th.getMessage());
                    iLogger.info("ARouter::", stringBuilder.toString());
                }

                public void onContinue(Postcard postcard) {
                    _ARouter.this._navigation(context2, postcard, i2, navigationCallback2);
                }
            });
            return null;
        } catch (NoRouteFoundException e) {
            logger.warning("ARouter::", e.getMessage());
            if (ARouter.debuggable()) {
                runInMainThread(new Runnable() {
                    public void run() {
                        Context access$000 = _ARouter.mContext;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("There's no route matched!\n Path = [");
                        stringBuilder.append(postcard.getPath());
                        stringBuilder.append("]\n Group = [");
                        stringBuilder.append(postcard.getGroup());
                        stringBuilder.append("]");
                        Toast.makeText(access$000, stringBuilder.toString(), 1).show();
                    }
                });
            }
            if (navigationCallback != null) {
                navigationCallback.onLost(postcard);
            } else {
                DegradeService degradeService = (DegradeService) ARouter.getInstance().navigation(DegradeService.class);
                if (degradeService != null) {
                    degradeService.onLost(context, postcard);
                }
            }
            return null;
        }
    }

    @Deprecated
    static void attachBaseContext() {
        String str = "ARouter::";
        LocalLog.i(str, "ARouter start attachBaseContext");
        try {
            Class cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", new Class[0]);
            declaredMethod.setAccessible(true);
            Object invoke = declaredMethod.invoke(null, new Object[0]);
            Field declaredField = cls.getDeclaredField("mInstrumentation");
            declaredField.setAccessible(true);
            declaredField.set(invoke, new InstrumentationHook());
            LocalLog.i(str, "ARouter hook instrumentation success!");
        } catch (Exception e) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ARouter hook instrumentation failed! [");
            stringBuilder.append(e.getMessage());
            stringBuilder.append("]");
            Log.e(str, stringBuilder.toString());
        }
    }

    protected static _ARouter getInstance() {
        if (hasInit) {
            if (instance == null) {
                synchronized (_ARouter.class) {
                    if (instance == null) {
                        instance = new _ARouter();
                    }
                }
            }
            return instance;
        }
        throw new UniqueKeyTreeMap("ARouterCore::Init::Invoke init(context) first!");
    }

    private void startActivity(int i, Context context, Intent intent, Postcard postcard, NavigationCallback navigationCallback) {
        if (i < 0) {
            ContextCompat.startActivity(context, intent, postcard.getOptionsBundle());
        } else if (context instanceof Activity) {
            Factory2.startActivityForResult((Activity) context, intent, i, postcard.getOptionsBundle());
        } else {
            logger.warning("ARouter::", "Must use [navigation(activity, ...)] to support [startActivityForResult]");
        }
        if (!(-1 == postcard.getEnterAnim() || -1 == postcard.getExitAnim() || !(context instanceof Activity))) {
            ((Activity) context).overridePendingTransition(postcard.getEnterAnim(), postcard.getExitAnim());
        }
        if (navigationCallback != null) {
            navigationCallback.onArrival(postcard);
        }
    }

    static synchronized void destroy() {
        synchronized (_ARouter.class) {
            if (ARouter.debuggable()) {
                hasInit = false;
                LogisticsCenter.suspend();
                logger.info("ARouter::", "ARouter destroy success!");
            } else {
                logger.error("ARouter::", "Destroy can be used in debug mode only!");
            }
        }
    }

    private String extractGroup(String str) {
        if (!TextUtils.isEmpty(str)) {
            String str2 = "/";
            if (str.startsWith(str2)) {
                try {
                    str = str.substring(1, str.indexOf(str2, 1));
                    if (!TextUtils.isEmpty(str)) {
                        return str;
                    }
                    throw new UniqueKeyTreeMap("ARouter::Extract the default group failed! There's nothing between 2 '/'!");
                } catch (Exception e) {
                    ILogger iLogger = logger;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("Failed to extract default group! ");
                    stringBuilder.append(e.getMessage());
                    iLogger.warning("ARouter::", stringBuilder.toString());
                    return null;
                }
            }
        }
        throw new UniqueKeyTreeMap("ARouter::Extract the default group failed, the path must be start with '/' and contain more than 2 '/'!");
    }

    protected static synchronized void init(Application application) {
        synchronized (_ARouter.class) {
            mContext = application;
            LogisticsCenter.init(application, executor);
            logger.info("ARouter::", "ARouter init success!");
            hasInit = true;
            mHandler = new Handler(Looper.getMainLooper());
        }
    }

    protected Postcard build(Uri uri) {
        if (uri == null || TextUtils.isEmpty(uri.toString())) {
            throw new UniqueKeyTreeMap("ARouter::Parameter invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) ARouter.getInstance().navigation(PathReplaceService.class);
        if (pathReplaceService != null) {
            uri = pathReplaceService.forUri(uri);
        }
        return new Postcard(uri.getPath(), extractGroup(uri.getPath()), uri, null);
    }

    protected Postcard build(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new UniqueKeyTreeMap("ARouter::Parameter is invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) ARouter.getInstance().navigation(PathReplaceService.class);
        if (pathReplaceService != null) {
            str = pathReplaceService.forString(str);
        }
        return build(str, extractGroup(str));
    }

    protected Postcard build(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            throw new UniqueKeyTreeMap("ARouter::Parameter is invalid!");
        }
        PathReplaceService pathReplaceService = (PathReplaceService) ARouter.getInstance().navigation(PathReplaceService.class);
        if (pathReplaceService != null) {
            str = pathReplaceService.forString(str);
        }
        return new Postcard(str, str2);
    }

    protected <T> T navigation(Class<? extends T> cls) {
        try {
            Postcard buildProvider = LogisticsCenter.buildProvider(cls.getName());
            if (buildProvider == null) {
                buildProvider = LogisticsCenter.buildProvider(cls.getSimpleName());
            }
            if (buildProvider == null) {
                return null;
            }
            LogisticsCenter.completion(buildProvider);
            return buildProvider.getProvider();
        } catch (NoRouteFoundException e) {
            logger.warning("ARouter::", e.getMessage());
            return null;
        }
    }

    static synchronized void monitorMode() {
        synchronized (_ARouter.class) {
            monitorMode = true;
            logger.info("ARouter::", "ARouter monitorMode on");
        }
    }

    static synchronized void openDebug() {
        synchronized (_ARouter.class) {
            debuggable = true;
            logger.info("ARouter::", "ARouter openDebug");
        }
    }

    static synchronized void openLog() {
        synchronized (_ARouter.class) {
            logger.showLog(true);
            logger.info("ARouter::", "ARouter openLog");
        }
    }

    static synchronized void printStackTrace() {
        synchronized (_ARouter.class) {
            logger.showStackTrace(true);
            logger.info("ARouter::", "ARouter printStackTrace");
        }
    }

    private void runInMainThread(Runnable runnable) {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            mHandler.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Deprecated
    static synchronized void enableAutoInject() {
        synchronized (_ARouter.class) {
            autoInject = true;
        }
    }

    static void inject(Object obj) {
        AutowiredService autowiredService = (AutowiredService) ARouter.getInstance().build("/arouter/service/autowired").navigation();
        if (autowiredService != null) {
            autowiredService.autowire(obj);
        }
    }

    static synchronized void setExecutor(ThreadPoolExecutor threadPoolExecutor) {
        synchronized (_ARouter.class) {
            executor = threadPoolExecutor;
        }
    }

    private _ARouter() {
    }

    static void afterInit() {
        interceptorService = (InterceptorService) ARouter.getInstance().build("/arouter/service/interceptor").navigation();
    }

    @Deprecated
    static boolean canAutoInject() {
        return autoInject;
    }

    static boolean debuggable() {
        return debuggable;
    }

    static boolean isMonitorMode() {
        return monitorMode;
    }

    static void setLogger(ILogger iLogger) {
        if (iLogger != null) {
            logger = iLogger;
        }
    }
}