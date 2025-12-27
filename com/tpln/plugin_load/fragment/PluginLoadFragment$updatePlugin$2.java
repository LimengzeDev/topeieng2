package com.tpln.plugin_load.fragment;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build.VERSION;
import android.os.LocaleList;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.fragment.PluginLoadFragment$updatePlugin$2", f = "PluginLoadFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$updatePlugin$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $appContext;
    int label;

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        IntrinsicsKt.d();
        if (this.label == 0) {
            ResultKt.b(obj);
            Context context = this.$appContext;
            if (context == null) {
                return null;
            }
            context = context.getApplicationContext();
            if (context == null) {
                return null;
            }
            Resources resources = context.getResources();
            if (resources == null) {
                return null;
            }
            Configuration configuration = resources.getConfiguration();
            if (configuration == null) {
                return null;
            }
            Context context2 = this.$appContext;
            Locale currentUserSettingLanguage = LanguageUtilKt.getCurrentUserSettingLanguage();
            if (VERSION.SDK_INT >= 24) {
                configuration.setLocale(currentUserSettingLanguage);
                configuration.setLocales(new LocaleList(new Locale[]{currentUserSettingLanguage}));
                context2.createConfigurationContext(configuration);
            } else {
                configuration.setLocale(currentUserSettingLanguage);
            }
            Resources resources2 = context2.getResources();
            if (resources2 == null) {
                return null;
            }
            Intrinsics.f(resources2, "resources");
            resources2.updateConfiguration(configuration, resources2.getDisplayMetrics());
            return Unit.a;
        }
        throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
    }

    PluginLoadFragment$updatePlugin$2(Context context, Continuation<? super PluginLoadFragment$updatePlugin$2> continuation) {
        this.$appContext = context;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PluginLoadFragment$updatePlugin$2(this.$appContext, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginLoadFragment$updatePlugin$2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}