package com.tpln.plugin_load.slient;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.loader2.PluginContext;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.MD5Utils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadV0Listener;
import com.tpln.plugin_load.ConfigsKt;
import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.plugin_load.utils.PluginConstants;
import com.tpln.plugin_load.utils.PluginDownloadListener;
import com.tpln.view.dialog.BaseLoadingDialog;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.IntRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\b\n\n\u0002\u0010\u0011\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0014H\u0002J\u001a\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010\u001c\u001a\u0004\u0018\u00010\u0004H\u0002J\u0018\u0010\u001d\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H\u0002J\b\u0010\u001f\u001a\u00020 H\u0002J\u0006\u0010!\u001a\u00020\u0018J\u0006\u0010\"\u001a\u00020\u0018J<\u0010#\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J.\u0010+\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010(\u001a\u00020 2\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010'\u001a\u00020 H\u0002J\u0006\u0010,\u001a\u00020-J\n\u0010.\u001a\u0004\u0018\u00010\u0007H\u0002J<\u0010/\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001e\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020 2\b\u0010)\u001a\u0004\u0018\u00010*H\u0002J\u000e\u00100\u001a\u00020\u00182\u0006\u00101\u001a\u00020\u000bJ\u0006\u00102\u001a\u00020 J\u0018\u00103\u001a\u00020 2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u00104\u001a\u00020\u0004H\u0002J\u000e\u00105\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u0004J!\u00106\u001a\u00020\u00182\u0006\u00107\u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u0004H@ø\u0001\u0000¢\u0006\u0002\u00108J\"\u00109\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020 H\u0002J*\u0010:\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010;\u001a\u00020-2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020 H\u0002J\"\u0010<\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00042\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020 H\u0002J*\u0010=\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u00042\u0006\u0010>\u001a\u00020-2\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010'\u001a\u00020 H\u0002J$\u0010?\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\n\b\u0002\u0010)\u001a\u0004\u0018\u00010*2\b\b\u0002\u0010'\u001a\u00020 J\b\u0010@\u001a\u00020\u0018H\u0002J\u0010\u0010A\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0006\u0010B\u001a\u00020\u0018J\u0010\u0010C\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\u0010\u0010D\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u0004H\u0002J\b\u0010E\u001a\u00020\u0018H\u0002J\u0014\u0010F\u001a\u00020\u00182\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00140HJ\u000e\u0010I\u001a\u00020\u00182\u0006\u0010J\u001a\u00020\u0007J\u001a\u0010K\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010;\u001a\u00020-H\u0002J\u001a\u0010L\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010;\u001a\u00020-H\u0002J\n\u0010M\u001a\u0004\u0018\u00010&H\u0002J\u0014\u0010N\u001a\u00020\u00182\f\u0010G\u001a\b\u0012\u0004\u0012\u00020\u00140HJ#\u0010O\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00142\b\u0010)\u001a\u0004\u0018\u00010*H@ø\u0001\u0000¢\u0006\u0002\u0010PJ3\u0010Q\u001a\u00020\u00182\b\u0010%\u001a\u0004\u0018\u00010&2\u0006\u0010;\u001a\u00020-2\u0012\u0010R\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040S\"\u00020\u0004H\u0002¢\u0006\u0002\u0010TR\u000e\u0010\u0003\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u0016\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\tX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8FX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0016X\u0004¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006U"}, d2 = {"Lcom/tpln/plugin_load/slient/PluginManager;", "", "()V", "TAG", "", "downloadListenerRef", "Ljava/lang/ref/WeakReference;", "Lcom/tpln/plugin_load/utils/PluginDownloadListener;", "downloadedPlugins", "Ljava/util/concurrent/ConcurrentHashMap;", "mContext", "Landroid/content/Context;", "pluginDownLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "getPluginDownLoadUtils", "()Lcom/tpln/core/utils/download/DownLoadUtils;", "pluginDownLoadUtils$delegate", "Lkotlin/Lazy;", "pluginList", "Ljava/util/concurrent/CopyOnWriteArrayList;", "Lcom/tpln/plugin_load/bean/PluginBean;", "taskMap", "Ljava/util/WeakHashMap;", "addPlugin", "", "plugin", "addTask", "packageName", "taskId", "addToDownloadPluginList", "filePath", "checkAlive", "", "clearAll", "clearDownloadedPlugin", "createDownloadListener", "Lcom/tpln/core/utils/download/OnDownLoadV0Listener;", "dialog", "Lcom/tpln/view/dialog/BaseLoadingDialog;", "isShowDialog", "isUserInitiated", "bundle", "Landroid/os/Bundle;", "downloadPlugin", "getDownLoadedSize", "", "getDownloadListener", "handleDownloadCompletion", "initContext", "context", "isDownloadFinish", "isFileValid", "checkCode", "isPluginDownLoaded", "loadPluginInSDCard", "pluginPackage", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onDownloadCompleted", "onDownloadFailed", "resId", "onDownloadPreload", "onDownloadProgress", "progress", "onPluginClick", "pauseAllOtherTasks", "removeDownloadPlugin", "removeListeners", "removePlugin", "removeTask", "resumePausedTasks", "setPluginList", "plugins", "", "setUpDownloadListener", "listener", "showErrorDialog", "showLoadingDialog", "showLoadingDialogIfNeeded", "startBackgroundDownloads", "startPluginActivity", "(Lcom/tpln/plugin_load/bean/PluginBean;Landroid/os/Bundle;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDialogText", "formatArgs", "", "(Lcom/tpln/view/dialog/BaseLoadingDialog;I[Ljava/lang/String;)V", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginManager.kt */
public final class PluginManager {
    @NotNull
    public static final PluginManager INSTANCE = new PluginManager();
    @NotNull
    private static final String TAG = "DownLoadUtils_TAG";
    @Nullable
    private static WeakReference<PluginDownloadListener> downloadListenerRef;
    @NotNull
    private static final ConcurrentHashMap<String, String> downloadedPlugins = new ConcurrentHashMap();
    @Nullable
    private static WeakReference<Context> mContext;
    @NotNull
    private static final Lazy pluginDownLoadUtils$delegate = LazyKt.b(PluginManager$pluginDownLoadUtils$2.INSTANCE);
    @NotNull
    private static final CopyOnWriteArrayList<PluginBean> pluginList = new CopyOnWriteArrayList();
    @NotNull
    private static final WeakHashMap<String, String> taskMap = new WeakHashMap();

    public final void onPluginClick(@NotNull PluginBean pluginBean, @Nullable Bundle bundle, boolean z) {
        String str;
        ReflectUtils.g(pluginBean, IPluginManager.KEY_PLUGIN);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(ConfigsKt.getDownloadPluginDir());
        stringBuilder.append(pluginBean.getVersionCode());
        stringBuilder.append('/');
        stringBuilder.append(pluginBean.getPackageName());
        stringBuilder.append(".apk");
        String stringBuilder2 = stringBuilder.toString();
        if (new UniqueKeyTreeMap(stringBuilder2).exists()) {
            if (isFileValid(stringBuilder2, pluginBean.getCheckCode())) {
                handleDownloadCompletion(pluginBean, stringBuilder2, null, z, true, bundle);
                return;
            }
            new UniqueKeyTreeMap(stringBuilder2).delete();
        }
        addPlugin(pluginBean);
        pauseAllOtherTasks();
        WeakHashMap weakHashMap = taskMap;
        String str2 = " url=";
        if (weakHashMap.containsKey(pluginBean.getPackageName())) {
            String str3 = (String) weakHashMap.get(pluginBean.getPackageName());
            if (str3 != null) {
                String str4 = TAG;
                StringBuilder stringBuilder3 = new StringBuilder();
                stringBuilder3.append("下载,onPluginClick,recoverTask，package=");
                stringBuilder3.append(pluginBean.getPackageName());
                stringBuilder3.append(str2);
                stringBuilder3.append(pluginBean.getDownloadLink());
                Log.d(str4, stringBuilder3.toString());
                if (!INSTANCE.getPluginDownLoadUtils().recoverTask(str3)) {
                    str = (String) weakHashMap.remove(pluginBean.getPackageName());
                } else {
                    return;
                }
            }
        }
        str = TAG;
        StringBuilder stringBuilder4 = new StringBuilder();
        stringBuilder4.append("下载,onPluginClick，package=");
        stringBuilder4.append(pluginBean.getPackageName());
        stringBuilder4.append(str2);
        stringBuilder4.append(pluginBean.getDownloadLink());
        Log.d(str, stringBuilder4.toString());
        removeDownloadPlugin(pluginBean.getPackageName());
        downloadPlugin(pluginBean, true, bundle, z);
    }

    public final void startBackgroundDownloads(@NotNull List<PluginBean> list) {
        ReflectUtils.g(list, "plugins");
        for (PluginBean pluginBean : list) {
            PluginManager pluginManager = INSTANCE;
            if (pluginManager.isPluginDownLoaded(pluginBean.getPackageName())) {
                LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_NEED_RELOAD_FRAGMENT, pluginBean.getPackageName());
            } else if (RePlugin.getPluginVersion(pluginBean.getPackageName()) < pluginBean.getVersionCode()) {
                String str = TAG;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("下载,Background，package=");
                stringBuilder.append(pluginBean.getPackageName());
                stringBuilder.append(" url=");
                stringBuilder.append(pluginBean.getDownloadLink());
                Log.d(str, stringBuilder.toString());
                downloadPlugin$default(pluginManager, pluginBean, false, null, false, 4, null);
            } else {
                pluginList.remove(pluginBean);
            }
        }
    }

    private final void addPlugin(PluginBean pluginBean) {
        CopyOnWriteArrayList<PluginBean> copyOnWriteArrayList = pluginList;
        synchronized (copyOnWriteArrayList) {
            Object obj = 1;
            if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
                for (PluginBean packageName : copyOnWriteArrayList) {
                    if (Intrinsics.b(packageName.getPackageName(), pluginBean.getPackageName())) {
                        obj = null;
                        break;
                    }
                }
            }
            if (obj != null) {
                pluginList.add(pluginBean);
            }
            Unit unit = Unit.a;
        }
    }

    private final void removeDownloadPlugin(String str) {
        ConcurrentHashMap concurrentHashMap = downloadedPlugins;
        synchronized (concurrentHashMap) {
            String str2 = (String) concurrentHashMap.get(str);
            if (str2 != null && new UniqueKeyTreeMap(str2).exists()) {
                ThreadManager.Companion.getINSTANCE().setExecutors(new UniqueKeyTreeMap(str2));
            }
            str = (String) concurrentHashMap.remove(str);
        }
    }

    private final void showLoadingDialog(BaseLoadingDialog baseLoadingDialog, int i) {
        try {
            String str = TAG;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("handleDownloadCompletion,before,当前package=");
            stringBuilder.append(baseLoadingDialog);
            stringBuilder.append(",mcontext=");
            WeakReference weakReference = mContext;
            PluginContext pluginContext = null;
            stringBuilder.append(weakReference != null ? (Context) weakReference.get() : null);
            Log.d(str, stringBuilder.toString());
            WeakReference weakReference2 = mContext;
            if (weakReference2 != null) {
                Context context = (Context) weakReference2.get();
                if (context != null) {
                    if (INSTANCE.checkAlive()) {
                        pluginContext = context;
                    }
                    if (pluginContext != null) {
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("handleDownloadCompletion,dismiss,当前package=");
                        stringBuilder.append(baseLoadingDialog);
                        Log.d(str, stringBuilder.toString());
                        if (baseLoadingDialog != null) {
                            String string = pluginContext.getResources().getString(i);
                            Intrinsics.f(string, "it.resources.getString(resId)");
                            baseLoadingDialog.show(string, true);
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private final void addTask(String str, String str2) {
        synchronized (getPluginDownLoadUtils()) {
            if (str2 != null) {
                taskMap.put(str, str2);
                Unit unit = Unit.a;
            }
        }
    }

    private final void addToDownloadPluginList(String str, String str2) {
        ConcurrentHashMap concurrentHashMap = downloadedPlugins;
        synchronized (concurrentHashMap) {
            concurrentHashMap.put(str, str2);
            Unit unit = Unit.a;
        }
    }

    private final void pauseAllOtherTasks() {
        synchronized (getPluginDownLoadUtils()) {
            INSTANCE.getPluginDownLoadUtils().pauseAll();
            Unit unit = Unit.a;
        }
    }

    private final void resumePausedTasks() {
        synchronized (getPluginDownLoadUtils()) {
            INSTANCE.getPluginDownLoadUtils().recoverAllTasks();
            Unit unit = Unit.a;
        }
    }

    private final void onDownloadFailed(String str, int i, BaseLoadingDialog baseLoadingDialog, boolean z) {
        removeDownloadPlugin(str);
        removeTask(str);
        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new PluginManager$onDownloadFailed$1(z, str, baseLoadingDialog, i, null), 3, null);
    }

    private final void removePlugin(String str) {
        CopyOnWriteArrayList copyOnWriteArrayList = pluginList;
        synchronized (copyOnWriteArrayList) {
            CollectionsKt.E(copyOnWriteArrayList, new UniqueKeyTreeMap(str));
        }
    }

    private final void removeTask(String str) {
        synchronized (getPluginDownLoadUtils()) {
            str = (String) taskMap.remove(str);
        }
    }

    private final void updateDialogText(BaseLoadingDialog baseLoadingDialog, int i, String... strArr) {
        WeakReference weakReference = mContext;
        if (weakReference != null) {
            PluginContext pluginContext = (Context) weakReference.get();
            if (pluginContext != null) {
                if (!INSTANCE.checkAlive()) {
                    pluginContext = null;
                }
                if (pluginContext != null) {
                    String str = TAG;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("updateDialogText,当前formatArgs=");
                    stringBuilder.append(pluginContext.getResources().getString(i, Arrays.copyOf(strArr, strArr.length)));
                    Log.d(str, stringBuilder.toString());
                    if (baseLoadingDialog != null) {
                        baseLoadingDialog.updateText(pluginContext.getResources().getString(i, Arrays.copyOf(strArr, strArr.length)));
                    }
                }
            }
        }
    }

    private final OnDownLoadV0Listener createDownloadListener(PluginBean pluginBean, String str, BaseLoadingDialog baseLoadingDialog, boolean z, boolean z2, Bundle bundle) {
        return new PluginManager$createDownloadListener$1(pluginBean, new IntRef(), baseLoadingDialog, z, str, z2, bundle);
    }

    private final PluginDownloadListener getDownloadListener() {
        WeakReference weakReference = downloadListenerRef;
        if (weakReference != null) {
            PluginDownloadListener pluginDownloadListener = (PluginDownloadListener) weakReference.get();
            if (pluginDownloadListener != null) {
                return pluginDownloadListener;
            }
        }
        LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_ADD_DOWNLOAD_LISTENER, "");
        return null;
    }

    private final boolean isFileValid(String str, String str2) {
        str = MD5Utils.fileGetMD5(new UniqueKeyTreeMap(str));
        Intrinsics.f(str, "fileGetMD5(File(filePath))");
        return TextUtils.equals(str, str2);
    }

    private final void showErrorDialog(BaseLoadingDialog baseLoadingDialog, int i) {
        WeakReference weakReference = mContext;
        if (weakReference != null) {
            PluginContext pluginContext = (Context) weakReference.get();
            if (pluginContext != null) {
                if (!INSTANCE.checkAlive()) {
                    pluginContext = null;
                }
                if (pluginContext != null && baseLoadingDialog != null) {
                    String string = pluginContext.getResources().getString(i);
                    Intrinsics.f(string, "it.resources.getString(resId)");
                    baseLoadingDialog.show(string, true);
                }
            }
        }
    }

    public final void clearAll() {
        pluginList.clear();
        clearDownloadedPlugin();
    }

    public final void initContext(@NotNull Context context) {
        ReflectUtils.g(context, "context");
        WeakReference weakReference = mContext;
        if (weakReference != null) {
            weakReference.clear();
        }
        mContext = new WeakReference(context);
    }

    public final void setPluginList(@NotNull List<PluginBean> list) {
        ReflectUtils.g(list, "plugins");
        CopyOnWriteArrayList copyOnWriteArrayList = pluginList;
        copyOnWriteArrayList.clear();
        copyOnWriteArrayList.addAll(list);
    }

    public final void setUpDownloadListener(@NotNull PluginDownloadListener pluginDownloadListener) {
        ReflectUtils.g(pluginDownloadListener, "listener");
        WeakReference weakReference = downloadListenerRef;
        if (weakReference != null) {
            weakReference.clear();
        }
        downloadListenerRef = new WeakReference(pluginDownloadListener);
    }

    private PluginManager() {
    }

    private final boolean checkAlive() {
        WeakReference weakReference = mContext;
        if (weakReference == null) {
            return false;
        }
        Context context = (Context) weakReference.get();
        if (context == null || !(context instanceof Activity)) {
            return false;
        }
        Activity activity = (Activity) context;
        return (activity.isFinishing() || activity.isDestroyed()) ? false : true;
    }

    private final void downloadPlugin(PluginBean pluginBean, boolean z, Bundle bundle, boolean z2) {
        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new PluginManager$downloadPlugin$1(pluginBean, z2, z, bundle, null), 3, null);
    }

    static /* synthetic */ void downloadPlugin$default(PluginManager pluginManager, PluginBean pluginBean, boolean z, Bundle bundle, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            bundle = null;
        }
        if ((i & 8) != 0) {
            z2 = true;
        }
        pluginManager.downloadPlugin(pluginBean, z, bundle, z2);
    }

    private final void handleDownloadCompletion(PluginBean pluginBean, String str, BaseLoadingDialog baseLoadingDialog, boolean z, boolean z2, Bundle bundle) {
        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.b()), null, null, new PluginManager$handleDownloadCompletion$1(str, pluginBean, baseLoadingDialog, z, z2, bundle, null), 3, null);
    }

    private final void onDownloadCompleted(String str, BaseLoadingDialog baseLoadingDialog, boolean z) {
        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new PluginManager$onDownloadCompleted$1(str, z, baseLoadingDialog, null), 3, null);
    }

    private final void onDownloadPreload(String str, BaseLoadingDialog baseLoadingDialog, boolean z) {
        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new PluginManager$onDownloadPreload$1(z, str, baseLoadingDialog, null), 3, null);
    }

    private final void onDownloadProgress(String str, int i, BaseLoadingDialog baseLoadingDialog, boolean z) {
        BuildersKt.d(CoroutineScopeKt.a(Dispatchers.c()), null, null, new PluginManager$onDownloadProgress$1(z, i, str, baseLoadingDialog, null), 3, null);
    }

    public static /* synthetic */ void onPluginClick$default(PluginManager pluginManager, PluginBean pluginBean, Bundle bundle, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        if ((i & 4) != 0) {
            z = false;
        }
        pluginManager.onPluginClick(pluginBean, bundle, z);
    }

    /* renamed from: removeDownloadPlugin$lambda-8$lambda-7$lambda-6 */
    private static final void m18removeDownloadPlugin$lambda-8$lambda-7$lambda-6(String str) {
        ReflectUtils.g(str, "$it");
        new UniqueKeyTreeMap(str).delete();
    }

    private final BaseLoadingDialog showLoadingDialogIfNeeded() {
        WeakReference weakReference = mContext;
        Context context = weakReference != null ? (Context) weakReference.get() : null;
        Activity activity = context instanceof Activity ? (Activity) context : null;
        return activity != null ? new BaseLoadingDialog(activity) : null;
    }

    private final Object startPluginActivity(PluginBean pluginBean, Bundle bundle, Continuation<? super Unit> continuation) {
        Object g = BuildersKt.g(Dispatchers.b(), new PluginManager$startPluginActivity$2(pluginBean, bundle, null), continuation);
        return g == IntrinsicsKt.d() ? g : Unit.a;
    }

    public final void clearDownloadedPlugin() {
        downloadedPlugins.clear();
    }

    public final int getDownLoadedSize() {
        return downloadedPlugins.size();
    }

    @NotNull
    public final DownLoadUtils getPluginDownLoadUtils() {
        return (DownLoadUtils) pluginDownLoadUtils$delegate.getValue();
    }

    public final boolean isDownloadFinish() {
        return pluginList.isEmpty();
    }

    public final boolean isPluginDownLoaded(@NotNull String str) {
        ReflectUtils.g(str, IPluginManager.KEY_PLUGIN);
        return downloadedPlugins.containsKey(str);
    }

    @Nullable
    public final Object loadPluginInSDCard(@NotNull String str, @NotNull String str2, @NotNull Continuation<? super Unit> continuation) {
        Object g = BuildersKt.g(Dispatchers.c(), new PluginManager$loadPluginInSDCard$2(str, str2, null), continuation);
        return g == IntrinsicsKt.d() ? g : Unit.a;
    }

    public final void removeListeners() {
        WeakReference weakReference = downloadListenerRef;
        if (weakReference != null) {
            weakReference.clear();
        }
    }
}