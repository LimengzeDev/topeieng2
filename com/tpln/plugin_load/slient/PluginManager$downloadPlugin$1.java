package com.tpln.plugin_load.slient;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.download.DownloadBuilder;
import com.tpln.plugin_load.ConfigsKt;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.plugin_load.utils.PluginConstants;
import com.tpln.view.dialog.BaseLoadingDialog;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginManager$downloadPlugin$1", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginManager.kt */
final class PluginManager$downloadPlugin$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ boolean $isShowDialog;
    final /* synthetic */ boolean $isUserInitiated;
    final /* synthetic */ PluginBean $plugin;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.d();
        if (this.label == 0) {
            ResultKt.b(obj);
            PluginManager pluginManager = PluginManager.INSTANCE;
            if (pluginManager.isPluginDownLoaded(this.$plugin.getPackageName())) {
                LDBus.INSTANCE.sendSpecial(PluginConstants.MSG_PLUGIN_NEED_RELOAD_FRAGMENT, this.$plugin.getPackageName());
                return Unit.a;
            }
            ObjectRef objectRef = new ObjectRef();
            if (this.$isShowDialog && pluginManager.checkAlive()) {
                WeakReference access$getMContext$p = PluginManager.mContext;
                Activity activity = null;
                Context context = access$getMContext$p != null ? (Context) access$getMContext$p.get() : null;
                if (context instanceof Activity) {
                    activity = (Activity) context;
                }
                if (activity != null) {
                    Log.d(PluginManager.TAG, "createDailog");
                    BaseLoadingDialog baseLoadingDialog = new BaseLoadingDialog(activity);
                    objectRef.element = baseLoadingDialog;
                    baseLoadingDialog = baseLoadingDialog;
                    if (baseLoadingDialog != null) {
                        String string = activity.getResources().getString(R.string.dialog_loading_tips);
                        Intrinsics.f(string, "it.resources.getString(R…ring.dialog_loading_tips)");
                        baseLoadingDialog.show(string, false);
                    }
                }
            }
            Log.d(PluginManager.TAG, "继续");
            if (!new UniqueKeyTreeMap(ConfigsKt.getDownloadPluginDir()).exists()) {
                new UniqueKeyTreeMap(ConfigsKt.getDownloadPluginDir()).mkdirs();
            }
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(ConfigsKt.getDownloadPluginDir());
            stringBuilder.append(this.$plugin.getVersionCode());
            stringBuilder.append('/');
            stringBuilder.append(this.$plugin.getPackageName());
            stringBuilder.append(".apk");
            String stringBuilder2 = stringBuilder.toString();
            if (new UniqueKeyTreeMap(stringBuilder2).exists() && pluginManager.isFileValid(stringBuilder2, this.$plugin.getCheckCode())) {
                pluginManager.handleDownloadCompletion(this.$plugin, stringBuilder2, (BaseLoadingDialog) objectRef.element, this.$isShowDialog, this.$isUserInitiated, this.$bundle);
                return Unit.a;
            }
            pluginManager.addToDownloadPluginList(this.$plugin.getPackageName(), stringBuilder2);
            pluginManager.getPluginDownLoadUtils().downloadFiles(new DownloadBuilder(this.$plugin.getDownloadLink(), stringBuilder2, null, pluginManager.createDownloadListener(this.$plugin, stringBuilder2, (BaseLoadingDialog) objectRef.element, this.$isShowDialog, this.$isUserInitiated, this.$bundle), 0, 0, 0, false, null, 372, null));
            return Unit.a;
        }
        throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
    }

    PluginManager$downloadPlugin$1(PluginBean pluginBean, boolean z, boolean z2, Bundle bundle, Continuation<? super PluginManager$downloadPlugin$1> continuation) {
        this.$plugin = pluginBean;
        this.$isShowDialog = z;
        this.$isUserInitiated = z2;
        this.$bundle = bundle;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PluginManager$downloadPlugin$1(this.$plugin, this.$isShowDialog, this.$isUserInitiated, this.$bundle, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginManager$downloadPlugin$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}