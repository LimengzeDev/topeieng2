package com.tpln.plugin_load.slient;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.component.ComponentList;
import com.tpln.plugin_load.bean.PluginBean;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.slient.PluginManager$startPluginActivity$2", f = "PluginManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginManager.kt */
final class PluginManager$startPluginActivity$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Bundle $bundle;
    final /* synthetic */ PluginBean $plugin;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.d();
        if (this.label == 0) {
            boolean startActivity;
            ResultKt.b(obj);
            Intent intent = new Intent();
            PluginBean pluginBean = this.$plugin;
            Bundle bundle = this.$bundle;
            String packageName = pluginBean.getPackageName();
            String classPath = pluginBean.getClassPath();
            if ((classPath.length() == 0 ? 1 : null) != null) {
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(pluginBean.getPackageName());
                stringBuilder.append(".DemoActivity");
                classPath = stringBuilder.toString();
            }
            intent.setComponent(new Postcard(packageName, classPath));
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (PluginManager.mContext != null) {
                WeakReference access$getMContext$p = PluginManager.mContext;
                Context context = null;
                if ((access$getMContext$p != null ? (Context) access$getMContext$p.get() : null) != null) {
                    access$getMContext$p = PluginManager.mContext;
                    if (access$getMContext$p != null) {
                        context = (Context) access$getMContext$p.get();
                    }
                    startActivity = RePlugin.startActivity(context, intent);
                    return Boxing.a(startActivity);
                }
            }
            intent.addFlags(268435456);
            startActivity = RePlugin.startActivity(ComponentList.getApplication(), intent);
            return Boxing.a(startActivity);
        }
        throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
    }

    PluginManager$startPluginActivity$2(PluginBean pluginBean, Bundle bundle, Continuation<? super PluginManager$startPluginActivity$2> continuation) {
        this.$plugin = pluginBean;
        this.$bundle = bundle;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PluginManager$startPluginActivity$2(this.$plugin, this.$bundle, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Boolean> continuation) {
        return ((PluginManager$startPluginActivity$2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}