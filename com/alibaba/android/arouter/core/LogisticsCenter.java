package com.alibaba.android.arouter.core;

import android.content.Context;
import android.net.Uri;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.exception.HandlerException;
import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.facade.enums.TypeKind;
import com.alibaba.android.arouter.facade.model.RouteMeta;
import com.alibaba.android.arouter.facade.template.IInterceptorGroup;
import com.alibaba.android.arouter.facade.template.ILogger;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.alibaba.android.arouter.facade.template.IProviderGroup;
import com.alibaba.android.arouter.facade.template.IRouteGroup;
import com.alibaba.android.arouter.facade.template.IRouteRoot;
import com.alibaba.android.arouter.launcher.ARouter;
import com.alibaba.android.arouter.utils.ClassUtils;
import com.alibaba.android.arouter.utils.Consts;
import com.alibaba.android.arouter.utils.MapUtils;
import com.alibaba.android.arouter.utils.PackageUtils;
import com.alibaba.android.arouter.utils.TextUtils;
import java.util.HashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.ThreadPoolExecutor;

public class LogisticsCenter {
    static ThreadPoolExecutor executor;
    private static Context mContext;
    private static boolean registerByPlugin;

    /* renamed from: com.alibaba.android.arouter.core.LogisticsCenter$1 */
    static /* synthetic */ class AnonymousClass1 {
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
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.PROVIDER;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x0012 }
            r2 = 1;	 Catch:{ NoSuchFieldError -> 0x0012 }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x0012 }
        L_0x0012:
            r0 = $SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType;	 Catch:{ NoSuchFieldError -> 0x001d }
            r1 = com.alibaba.android.arouter.facade.enums.RouteType.FRAGMENT;	 Catch:{ NoSuchFieldError -> 0x001d }
            r1 = r1.ordinal();	 Catch:{ NoSuchFieldError -> 0x001d }
            r2 = 2;	 Catch:{ NoSuchFieldError -> 0x001d }
            r0[r1] = r2;	 Catch:{ NoSuchFieldError -> 0x001d }
            return;
            */
            throw new UnsupportedOperationException("Method not decompiled: com.alibaba.android.arouter.core.LogisticsCenter.1.<clinit>():void");
        }
    }

    public static synchronized void completion(Postcard postcard) {
        StringBuilder stringBuilder;
        synchronized (LogisticsCenter.class) {
            if (postcard != null) {
                RouteMeta routeMeta = (RouteMeta) Warehouse.routes.get(postcard.getPath());
                Class cls;
                if (routeMeta == null) {
                    cls = (Class) Warehouse.groupsIndex.get(postcard.getGroup());
                    if (cls != null) {
                        try {
                            if (ARouter.debuggable()) {
                                ARouter.logger.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] starts loading, trigger by [%s]", new Object[]{postcard.getGroup(), postcard.getPath()}));
                            }
                            ((IRouteGroup) cls.getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.routes);
                            Warehouse.groupsIndex.remove(postcard.getGroup());
                            if (ARouter.debuggable()) {
                                ARouter.logger.debug("ARouter::", String.format(Locale.getDefault(), "The group [%s] has already been loaded, trigger by [%s]", new Object[]{postcard.getGroup(), postcard.getPath()}));
                            }
                            completion(postcard);
                        } catch (Exception e) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("ARouter::Fatal exception when loading group meta. [");
                            stringBuilder.append(e.getMessage());
                            stringBuilder.append("]");
                            throw new UniqueKeyTreeMap(stringBuilder.toString());
                        }
                    }
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("ARouter::There is no route match the path [");
                    stringBuilder.append(postcard.getPath());
                    stringBuilder.append("], in group [");
                    stringBuilder.append(postcard.getGroup());
                    stringBuilder.append("]");
                    throw new UniqueKeyTreeMap(stringBuilder.toString());
                }
                postcard.setDestination(routeMeta.getDestination());
                postcard.setType(routeMeta.getType());
                postcard.setPriority(routeMeta.getPriority());
                postcard.setExtra(routeMeta.getExtra());
                Uri uri = postcard.getUri();
                if (uri != null) {
                    Map splitQueryParameters = TextUtils.splitQueryParameters(uri);
                    Map paramsType = routeMeta.getParamsType();
                    if (MapUtils.isNotEmpty(paramsType)) {
                        for (Entry entry : paramsType.entrySet()) {
                            setValue(postcard, (Integer) entry.getValue(), (String) entry.getKey(), (String) splitQueryParameters.get(entry.getKey()));
                        }
                        postcard.getExtras().putStringArray(ARouter.AUTO_INJECT, (String[]) paramsType.keySet().toArray(new String[0]));
                    }
                    postcard.withString(ARouter.RAW_URI, uri.toString());
                }
                int i = AnonymousClass1.$SwitchMap$com$alibaba$android$arouter$facade$enums$RouteType[routeMeta.getType().ordinal()];
                if (i == 1) {
                    cls = routeMeta.getDestination();
                    IProvider iProvider = (IProvider) Warehouse.providers.get(cls);
                    if (iProvider == null) {
                        try {
                            iProvider = (IProvider) cls.getConstructor(new Class[0]).newInstance(new Object[0]);
                            iProvider.init(mContext);
                            Warehouse.providers.put(cls, iProvider);
                        } catch (Exception e2) {
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Init provider failed! ");
                            stringBuilder.append(e2.getMessage());
                            throw new UniqueKeyTreeMap(stringBuilder.toString());
                        }
                    }
                    postcard.setProvider(iProvider);
                    postcard.greenChannel();
                } else if (i == 2) {
                    postcard.greenChannel();
                }
            } else {
                throw new UniqueKeyTreeMap("ARouter::No postcard!");
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x00b4 A:{Catch:{ Exception -> 0x018f }} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static synchronized void init(Context context, ThreadPoolExecutor threadPoolExecutor) throws HandlerException {
        synchronized (LogisticsCenter.class) {
            mContext = context;
            executor = threadPoolExecutor;
            try {
                long currentTimeMillis = System.currentTimeMillis();
                loadRouterMap();
                if (registerByPlugin) {
                    ARouter.logger.info("ARouter::", "Load router map by arouter-auto-register plugin.");
                } else {
                    Set hashSet;
                    StringBuilder stringBuilder;
                    if (!ARouter.debuggable()) {
                        if (!PackageUtils.isNewVersion(context)) {
                            ARouter.logger.info("ARouter::", "Load router map from cache.");
                            hashSet = new HashSet(context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0).getStringSet(Consts.AROUTER_SP_KEY_MAP, new HashSet()));
                            stringBuilder = new StringBuilder();
                            stringBuilder.append("Find router map finished, map size = ");
                            stringBuilder.append(hashSet.size());
                            stringBuilder.append(", cost ");
                            stringBuilder.append(System.currentTimeMillis() - currentTimeMillis);
                            stringBuilder.append(" ms.");
                            ARouter.logger.info("ARouter::", stringBuilder.toString());
                            currentTimeMillis = System.currentTimeMillis();
                            for (String str : hashSet) {
                                if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Root")) {
                                    ((IRouteRoot) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.groupsIndex);
                                } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Interceptors")) {
                                    ((IInterceptorGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.interceptorsIndex);
                                } else if (str.startsWith("com.alibaba.android.arouter.routes.ARouter$$Providers")) {
                                    ((IProviderGroup) Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0])).loadInto(Warehouse.providersIndex);
                                }
                            }
                        }
                    }
                    ARouter.logger.info("ARouter::", "Run with debug mode or new install, rebuild router map.");
                    hashSet = ClassUtils.getFileNameByPackageName(mContext, Consts.ROUTE_ROOT_PAKCAGE);
                    if (!hashSet.isEmpty()) {
                        context.getSharedPreferences(Consts.AROUTER_SP_CACHE_KEY, 0).edit().putStringSet(Consts.AROUTER_SP_KEY_MAP, hashSet).apply();
                    }
                    PackageUtils.updateVersion(context);
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Find router map finished, map size = ");
                    stringBuilder.append(hashSet.size());
                    stringBuilder.append(", cost ");
                    stringBuilder.append(System.currentTimeMillis() - currentTimeMillis);
                    stringBuilder.append(" ms.");
                    ARouter.logger.info("ARouter::", stringBuilder.toString());
                    currentTimeMillis = System.currentTimeMillis();
                    for (String str2 : hashSet) {
                    }
                }
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Load root element finished, cost ");
                stringBuilder2.append(System.currentTimeMillis() - currentTimeMillis);
                stringBuilder2.append(" ms.");
                ARouter.logger.info("ARouter::", stringBuilder2.toString());
                if (Warehouse.groupsIndex.size() == 0) {
                    ARouter.logger.error("ARouter::", "No mapping files were found, check your configuration please!");
                }
                if (ARouter.debuggable()) {
                    ARouter.logger.debug("ARouter::", String.format(Locale.getDefault(), "LogisticsCenter has already been loaded, GroupIndex[%d], InterceptorIndex[%d], ProviderIndex[%d]", new Object[]{Integer.valueOf(Warehouse.groupsIndex.size()), Integer.valueOf(Warehouse.interceptorsIndex.size()), Integer.valueOf(Warehouse.providersIndex.size())}));
                }
            } catch (Exception e) {
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("ARouter::ARouter init logistics center exception! [");
                stringBuilder3.append(e.getMessage());
                stringBuilder3.append("]");
                throw new UniqueKeyTreeMap(stringBuilder3.toString());
            }
        }
    }

    private static void setValue(Postcard postcard, Integer num, String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(str2)) {
                if (num != null) {
                    try {
                        if (num.intValue() == TypeKind.BOOLEAN.ordinal()) {
                            postcard.withBoolean(str, Boolean.parseBoolean(str2));
                            return;
                        } else if (num.intValue() == TypeKind.BYTE.ordinal()) {
                            postcard.withByte(str, Byte.valueOf(str2).byteValue());
                            return;
                        } else if (num.intValue() == TypeKind.SHORT.ordinal()) {
                            postcard.withShort(str, Short.valueOf(str2).shortValue());
                            return;
                        } else if (num.intValue() == TypeKind.INT.ordinal()) {
                            postcard.withInt(str, Integer.valueOf(str2).intValue());
                            return;
                        } else if (num.intValue() == TypeKind.LONG.ordinal()) {
                            postcard.withLong(str, Long.valueOf(str2).longValue());
                            return;
                        } else if (num.intValue() == TypeKind.FLOAT.ordinal()) {
                            postcard.withFloat(str, Float.valueOf(str2).floatValue());
                            return;
                        } else if (num.intValue() == TypeKind.DOUBLE.ordinal()) {
                            postcard.withDouble(str, Double.valueOf(str2).doubleValue());
                            return;
                        } else if (num.intValue() == TypeKind.STRING.ordinal()) {
                            postcard.withString(str, str2);
                            return;
                        } else if (num.intValue() != TypeKind.PARCELABLE.ordinal()) {
                            if (num.intValue() == TypeKind.OBJECT.ordinal()) {
                                postcard.withString(str, str2);
                                return;
                            } else {
                                postcard.withString(str, str2);
                                return;
                            }
                        } else {
                            return;
                        }
                    } catch (Throwable th) {
                        ILogger iLogger = ARouter.logger;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("LogisticsCenter setValue failed! ");
                        stringBuilder.append(th.getMessage());
                        iLogger.warning("ARouter::", stringBuilder.toString());
                        return;
                    }
                }
                postcard.withString(str, str2);
            }
        }
    }

    private static void register(String str) {
        String str2 = "ARouter::";
        if (!TextUtils.isEmpty(str)) {
            ILogger iLogger;
            StringBuilder stringBuilder;
            try {
                Object newInstance = Class.forName(str).getConstructor(new Class[0]).newInstance(new Object[0]);
                if (newInstance instanceof IRouteRoot) {
                    registerRouteRoot((IRouteRoot) newInstance);
                } else if (newInstance instanceof IProviderGroup) {
                    registerProvider((IProviderGroup) newInstance);
                } else if (newInstance instanceof IInterceptorGroup) {
                    registerInterceptor((IInterceptorGroup) newInstance);
                } else {
                    iLogger = ARouter.logger;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("register failed, class name: ");
                    stringBuilder.append(str);
                    stringBuilder.append(" should implements one of IRouteRoot/IProviderGroup/IInterceptorGroup.");
                    iLogger.info(str2, stringBuilder.toString());
                }
            } catch (Exception unused) {
                iLogger = ARouter.logger;
                stringBuilder = new StringBuilder();
                stringBuilder.append("register class error:");
                stringBuilder.append(str);
                iLogger.error(str2, stringBuilder.toString());
            }
        }
    }

    public static Postcard buildProvider(String str) {
        RouteMeta routeMeta = (RouteMeta) Warehouse.providersIndex.get(str);
        return routeMeta == null ? null : new Postcard(routeMeta.getPath(), routeMeta.getGroup());
    }

    private static void loadRouterMap() {
        registerByPlugin = false;
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$habitclock");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$deepread");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$enbook");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$usPower");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$evaluation");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$enSprint");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$exam");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$realexam");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$etplistening");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$xsengine");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$passbook");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$orx");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$dailystory");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$goldcoin");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$etp");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$webview");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$grindingears");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$crossprocess");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$question");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$authentication");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$classwork");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$mailbox");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$MonitorCrashLib");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$core");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$arouterapi");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$dub");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$audiovisual");
        register("com.alibaba.android.arouter.routes.ARouter$$Root$$refactor");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$habitclock");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$deepread");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$enbook");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$usPower");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$evaluation");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$enSprint");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$exam");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$realexam");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$etplistening");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$xsengine");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$passbook");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$orx");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$dailystory");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$goldcoin");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$etp");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$webview");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$grindingears");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$crossprocess");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$question");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$authentication");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$classwork");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$mailbox");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$MonitorCrashLib");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$core");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$arouterapi");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$dub");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$audiovisual");
        register("com.alibaba.android.arouter.routes.ARouter$$Providers$$refactor");
    }

    private static void markRegisteredByPlugin() {
        if (!registerByPlugin) {
            registerByPlugin = true;
        }
    }

    private static void registerInterceptor(IInterceptorGroup iInterceptorGroup) {
        markRegisteredByPlugin();
        if (iInterceptorGroup != null) {
            iInterceptorGroup.loadInto(Warehouse.interceptorsIndex);
        }
    }

    private static void registerProvider(IProviderGroup iProviderGroup) {
        markRegisteredByPlugin();
        if (iProviderGroup != null) {
            iProviderGroup.loadInto(Warehouse.providersIndex);
        }
    }

    private static void registerRouteRoot(IRouteRoot iRouteRoot) {
        markRegisteredByPlugin();
        if (iRouteRoot != null) {
            iRouteRoot.loadInto(Warehouse.groupsIndex);
        }
    }

    public static void suspend() {
        Warehouse.clear();
    }
}