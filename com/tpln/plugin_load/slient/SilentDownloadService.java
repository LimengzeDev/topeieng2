package com.tpln.plugin_load.slient;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.utils.L;
import com.tpln.core.utils.net.NetChangeWatcher;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.ExperimentalCoroutinesApi;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u0012\u0010\u0012\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\"\u0010\u0018\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\rH\u0016J\u0011\u0010\u001b\u001a\u00020\u0011H@ø\u0001\u0000¢\u0006\u0002\u0010\u001cR\u0012\u0010\u0004\u001a\u00020\u0005X\u0005¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX.¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"}, d2 = {"Lcom/tpln/plugin_load/slient/SilentDownloadService;", "Landroid/app/Service;", "Lkotlinx/coroutines/CoroutineScope;", "()V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "isNetChange", "", "mNetChangeWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "pluginSize", "", "viewModel", "Lcom/tpln/plugin_load/slient/PluginViewModel;", "loadPluginList", "", "onBind", "Landroid/os/IBinder;", "intent", "Landroid/content/Intent;", "onCreate", "onDestroy", "onStartCommand", "flags", "startId", "waitingToStop", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SilentDownloadService.kt */
public final class SilentDownloadService extends Service implements CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0 = CoroutineScopeKt.b();
    private boolean isNetChange;
    @Nullable
    private NetChangeWatcher mNetChangeWatcher;
    private int pluginSize;
    private PluginViewModel viewModel;

    /* JADX WARNING: Removed duplicated region for block: B:14:0x003c  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x005a  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @Nullable
    @ExperimentalCoroutinesApi
    public final Object waitingToStop(@NotNull Continuation<? super Unit> continuation) {
        SilentDownloadService$waitingToStop$1 silentDownloadService$waitingToStop$1;
        Object obj;
        Object d;
        int i;
        SilentDownloadService silentDownloadService;
        PluginManager pluginManager;
        if (continuation instanceof SilentDownloadService$waitingToStop$1) {
            silentDownloadService$waitingToStop$1 = (SilentDownloadService$waitingToStop$1) continuation;
            int i2 = silentDownloadService$waitingToStop$1.label;
            if ((i2 & IPluginManager.PROCESS_AUTO) != 0) {
                silentDownloadService$waitingToStop$1.label = i2 - IPluginManager.PROCESS_AUTO;
                obj = silentDownloadService$waitingToStop$1.result;
                d = IntrinsicsKt.d();
                i = silentDownloadService$waitingToStop$1.label;
                if (i != 0) {
                    ResultKt.b(obj);
                    silentDownloadService$waitingToStop$1.L$0 = this;
                    silentDownloadService$waitingToStop$1.label = 1;
                    if (DelayKt.a(10000, silentDownloadService$waitingToStop$1) == d) {
                        return d;
                    }
                    silentDownloadService = this;
                } else if (i == 1) {
                    silentDownloadService = (SilentDownloadService) silentDownloadService$waitingToStop$1.L$0;
                    ResultKt.b(obj);
                } else if (i == 2) {
                    ResultKt.b(obj);
                    return Unit.a;
                } else {
                    throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
                }
                L.d("DownloadService,每10s检查是否有下载任务");
                pluginManager = PluginManager.INSTANCE;
                if (!pluginManager.isDownloadFinish()) {
                    if (pluginManager.getDownLoadedSize() < silentDownloadService.pluginSize) {
                        silentDownloadService$waitingToStop$1.L$0 = null;
                        silentDownloadService$waitingToStop$1.label = 2;
                        if (silentDownloadService.waitingToStop(silentDownloadService$waitingToStop$1) == d) {
                            return d;
                        }
                        return Unit.a;
                    }
                }
                silentDownloadService.stopSelf();
                return Unit.a;
            }
        }
        silentDownloadService$waitingToStop$1 = new SilentDownloadService$waitingToStop$1(this, continuation);
        obj = silentDownloadService$waitingToStop$1.result;
        d = IntrinsicsKt.d();
        i = silentDownloadService$waitingToStop$1.label;
        if (i != 0) {
        }
        L.d("DownloadService,每10s检查是否有下载任务");
        pluginManager = PluginManager.INSTANCE;
        if (pluginManager.isDownloadFinish()) {
        }
        silentDownloadService.stopSelf();
        return Unit.a;
    }

    public void onDestroy() {
        super.onDestroy();
        try {
            NetChangeWatcher netChangeWatcher = this.mNetChangeWatcher;
            if (netChangeWatcher != null) {
                netChangeWatcher.stopWatcher();
            }
            PluginViewModel pluginViewModel = this.viewModel;
            if (pluginViewModel != null) {
                pluginViewModel.cancel();
                PluginManager.INSTANCE.clearAll();
                CoroutineScopeKt.d(this, null, 1, null);
                L.d("DownloadService服务关闭");
                return;
            }
            Intrinsics.x("viewModel");
            throw null;
        } catch (Exception e) {
            L.e("DownloadService服务关闭异常");
            e.printStackTrace();
        }
    }

    public boolean onCreate() {
        super.onCreate();
        L.d("DownloadService,启动服务");
        this.viewModel = new PluginViewModel(null, 1, null);
        if (this.mNetChangeWatcher == null) {
            this.mNetChangeWatcher = new NetChangeWatcher();
        }
        try {
            NetChangeWatcher netChangeWatcher = this.mNetChangeWatcher;
            if (netChangeWatcher == null) {
                return;
            }
            netChangeWatcher.watcher(new SilentDownloadService$onCreate$1(this));
            return;
        } catch (Exception e) {
            e.printStackTrace();
            return;
        }
    }

    public int onStartCommand(@Nullable Intent intent, int i, int i2) {
        L.d("DownloadService,准备增加");
        loadPluginList();
        return super.onStartCommand(intent, i, i2);
    }

    private final void loadPluginList() {
    }

    @NotNull
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    @Nullable
    public IBinder onBind(@NotNull Intent intent) {
        ReflectUtils.g(intent, "intent");
        return null;
    }
}