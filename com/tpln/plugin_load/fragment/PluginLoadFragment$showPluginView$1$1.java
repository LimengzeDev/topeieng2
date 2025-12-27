package com.tpln.plugin_load.fragment;

import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.replugin.RePlugin;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.BugReportUtilsKt;
import com.tpln.plugin_load.R;
import java.lang.ref.SoftReference;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import me.jessyan.autosize.AutoSizeCompat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
@DebugMetadata(c = "com.tpln.plugin_load.fragment.PluginLoadFragment$showPluginView$1$1", f = "PluginLoadFragment.kt", i = {0, 0, 1, 1, 2, 2, 2, 2, 3}, l = {303, 321, 331, 334, 369}, m = "invokeSuspend", n = {"$this$launch", "classPath", "classPath", "params", "classPath", "params", "pluginContext", "classLoader", "classPath"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1", "L$2", "L$3", "L$0"})
/* compiled from: PluginLoadFragment.kt */
final class PluginLoadFragment$showPluginView$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PluginLoadFragment this$0;

    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H@"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {1, 6, 0}, xi = 48)
    @DebugMetadata(c = "com.tpln.plugin_load.fragment.PluginLoadFragment$showPluginView$1$1$3", f = "PluginLoadFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    /* compiled from: PluginLoadFragment.kt */
    /* renamed from: com.tpln.plugin_load.fragment.PluginLoadFragment$showPluginView$1$1$3 */
    static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;
        final /* synthetic */ PluginLoadFragment this$0;

        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            IntrinsicsKt.d();
            if (this.label == 0) {
                ResultKt.b(obj);
                final PluginLoadFragment pluginLoadFragment = this.this$0;
                pluginLoadFragment.showError(R.string.load_error, new Function0<Unit>() {
                    public final Object invoke() {
                        pluginLoadFragment.showPluginView();
                        return;
                    }
                });
                return Unit.a;
            }
            throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
        }

        AnonymousClass3(PluginLoadFragment pluginLoadFragment, Continuation<? super AnonymousClass3> continuation) {
            this.this$0 = pluginLoadFragment;
            super(2, continuation);
        }

        @NotNull
        public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, continuation) {
                int label;

                /* JADX WARNING: Removed duplicated region for block: B:41:0x008a  */
                /* Code decompiled incorrectly, please refer to instructions dump. */
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    IntrinsicsKt.d();
                    if (this.label == 0) {
                        ResultKt.b(obj);
                        FragmentActivity activity = r5.getActivity();
                        Object obj2 = 1;
                        obj = (activity == null || !activity.isFinishing()) ? null : 1;
                        if (obj != null) {
                            return Unit.a;
                        }
                        LinearLayout access$getLoadingView$p = r5.loadingView;
                        if (access$getLoadingView$p != null) {
                            access$getLoadingView$p.setVisibility(0);
                        }
                        ImageView access$getLoad_iv$p = r5.load_iv;
                        if (access$getLoad_iv$p != null) {
                            access$getLoad_iv$p.setVisibility(8);
                        }
                        TextView access$getLoadingTv$p = r5.loadingTv;
                        if (access$getLoadingTv$p != null) {
                            access$getLoadingTv$p.setText(Cursor.getString(R.string.dialog_loading_tips));
                        }
                        PluginLoadFragment pluginLoadFragment = r5;
                        if (pluginLoadFragment.checkLottieView(pluginLoadFragment.getView())) {
                            SoftReference access$getLottieBaseLoading$p = r5.lottieBaseLoading;
                            access$getLoadingView$p = access$getLottieBaseLoading$p != null ? (LottieAnimationView) access$getLottieBaseLoading$p.get() : null;
                            if (access$getLoadingView$p != null) {
                                access$getLoadingView$p.setVisibility(0);
                            }
                            access$getLottieBaseLoading$p = r5.lottieBaseLoading;
                            if (access$getLottieBaseLoading$p != null) {
                                LottieAnimationView lottieAnimationView = (LottieAnimationView) access$getLottieBaseLoading$p.get();
                                if (!(lottieAnimationView == null || lottieAnimationView.isAnimating())) {
                                    if (obj2 != null) {
                                        access$getLottieBaseLoading$p = r5.lottieBaseLoading;
                                        if (access$getLottieBaseLoading$p != null) {
                                            lottieAnimationView = (LottieAnimationView) access$getLottieBaseLoading$p.get();
                                            if (lottieAnimationView != null) {
                                                lottieAnimationView.q();
                                            }
                                        }
                                    }
                                }
                            }
                            obj2 = null;
                            if (obj2 != null) {
                            }
                        }
                        return Unit.a;
                    }
                    throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
                }

                @NotNull
                public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return /* anonymous class already generated */;
                }

                @Nullable
                public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                    return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                }
            };
        }

        @Nullable
        public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
            return ((AnonymousClass3) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:71:0x0162 A:{RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:71:0x0162 A:{RETURN} */
    /* JADX WARNING: Removed duplicated region for block: B:59:0x0105  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00fd  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineScope coroutineScope;
        String string;
        HashMap hashMap;
        String str;
        Object obj2;
        Context context;
        Exception e;
        String str2;
        Object d = IntrinsicsKt.d();
        int i = this.label;
        PluginLoadFragment pluginLoadFragment;
        Context context2;
        HashMap hashMap2;
        ClassLoader classLoader;
        ClassLoader classLoader2;
        Context context3;
        HashMap hashMap3;
        MainCoroutineDispatcher c;
        final String str3;
        AnonymousClass2 anonymousClass2;
        if (i == 0) {
            ResultKt.b(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            Bundle arguments = this.this$0.getArguments();
            string = arguments != null ? arguments.getString(PluginLoadFragment.CLASSPATH) : null;
            if (this.this$0.isFinish) {
                if (CoroutineScopeKt.f(coroutineScope)) {
                    boolean z = false;
                    this.this$0.isFinish = false;
                    if (!(this.this$0.isDetached() || this.this$0.packageName == null)) {
                        FragmentActivity activity = this.this$0.getActivity();
                        if (activity != null && activity.isFinishing()) {
                            z = true;
                        }
                        if (!z) {
                            MainCoroutineDispatcher c2 = Dispatchers.c();
                            final PluginLoadFragment pluginLoadFragment2 = this.this$0;
                            AnonymousClass1 anonymousClass1 = /* anonymous class already generated */;
                            this.L$0 = coroutineScope;
                            this.L$1 = string;
                            this.label = 1;
                            if (BuildersKt.g(c2, anonymousClass1, this) == d) {
                                return d;
                            }
                        }
                    }
                    this.this$0.isFinish = true;
                    return Unit.a;
                }
            }
            return Unit.a;
        } else if (i == 1) {
            string = (String) this.L$1;
            coroutineScope = (CoroutineScope) this.L$0;
            ResultKt.b(obj);
        } else if (i == 2) {
            hashMap = (HashMap) this.L$1;
            String str4 = (String) this.L$0;
            try {
                ResultKt.b(obj);
                str = str4;
                obj2 = obj;
                context = (Context) obj2;
                if (context != null) {
                    this.this$0.isFinish = true;
                    return Unit.a;
                }
                ClassLoader fetchClassLoader = RePlugin.fetchClassLoader(this.this$0.packageName);
                if (!this.this$0.isLoaded) {
                    this.this$0.isLoaded = true;
                    if (AppManagerKt.isInternationChannel()) {
                        pluginLoadFragment = this.this$0;
                        String access$getPackageName$p = pluginLoadFragment.packageName;
                        this.L$0 = str;
                        this.L$1 = hashMap;
                        this.L$2 = context;
                        this.L$3 = fetchClassLoader;
                        this.label = 3;
                        if (pluginLoadFragment.updatePlugin(access$getPackageName$p, this) == d) {
                            return d;
                        }
                        context2 = context;
                        hashMap2 = hashMap;
                        classLoader = fetchClassLoader;
                        classLoader2 = classLoader;
                        context3 = context2;
                        hashMap3 = hashMap2;
                        c = Dispatchers.c();
                        pluginLoadFragment = this.this$0;
                        str3 = str;
                        anonymousClass2 = new Function2<CoroutineScope, Continuation<? super Unit>, Object>(null) {
                            int label;

                            @Nullable
                            public final Object invokeSuspend(@NotNull Object obj) {
                                IntrinsicsKt.d();
                                if (this.label == 0) {
                                    ResultKt.b(obj);
                                    if (pluginLoadFragment.isDetached()) {
                                        return Unit.a;
                                    }
                                    Constructor declaredConstructor;
                                    pluginLoadFragment.clazz = classLoader2.loadClass(str3);
                                    Class access$getClazz$p = pluginLoadFragment.clazz;
                                    Object obj2 = null;
                                    if (access$getClazz$p != null) {
                                        declaredConstructor = access$getClazz$p.getDeclaredConstructor(new Class[]{Context.class, Context.class, HashMap.class});
                                    } else {
                                        declaredConstructor = null;
                                    }
                                    AutoSizeCompat.autoConvertDensityBaseOnWidth(context3.getResources(), 600.0f);
                                    PluginLoadFragment pluginLoadFragment = pluginLoadFragment;
                                    if (declaredConstructor != null) {
                                        obj2 = declaredConstructor.newInstance(new Object[]{context3, pluginLoadFragment.requireContext(), hashMap3});
                                    }
                                    Objects.requireNonNull(obj2, "null cannot be cast to non-null type android.view.View");
                                    pluginLoadFragment.mPluginView = (View) obj2;
                                    LayoutParams processRecord = new ProcessRecord(-1, -1);
                                    View view = pluginLoadFragment.getView();
                                    if (view != null) {
                                        PluginLoadFragment pluginLoadFragment2 = pluginLoadFragment;
                                        ViewGroup viewGroup = (ViewGroup) view;
                                        viewGroup.removeAllViews();
                                        viewGroup.addView(pluginLoadFragment2.mPluginView, processRecord);
                                        viewGroup.addView(pluginLoadFragment2.loadingView);
                                        LinearLayout access$getLoadingView$p = pluginLoadFragment2.loadingView;
                                        if (access$getLoadingView$p != null) {
                                            access$getLoadingView$p.setVisibility(8);
                                        }
                                    }
                                    pluginLoadFragment.isFinish = true;
                                    return Unit.a;
                                }
                                throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
                            }

                            @NotNull
                            public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                                return /* anonymous class already generated */;
                            }

                            @Nullable
                            public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
                                return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
                            }
                        };
                        this.L$0 = str;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 4;
                        if (BuildersKt.g(c, anonymousClass2, this) == d) {
                        }
                        return Unit.a;
                    }
                }
                hashMap3 = hashMap;
                context3 = context;
                classLoader2 = fetchClassLoader;
                c = Dispatchers.c();
                pluginLoadFragment = this.this$0;
                str3 = str;
                anonymousClass2 = /* anonymous class already generated */;
                this.L$0 = str;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 4;
                if (BuildersKt.g(c, anonymousClass2, this) == d) {
                }
                return Unit.a;
            } catch (Exception e2) {
                e = e2;
                str2 = str4;
                e.printStackTrace();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("插件打开失败！包名---");
                stringBuilder.append(this.this$0.packageName);
                stringBuilder.append("类名---");
                stringBuilder.append(str2);
                BugReportUtilsKt.reportException$default("CLI002", stringBuilder.toString(), null, new UniqueKeyTreeMap(e.getMessage()), 4, null);
                this.this$0.isFinish = true;
                this.this$0.clazz = null;
                this.this$0.mPluginView = null;
                c = Dispatchers.c();
                final PluginLoadFragment pluginLoadFragment3 = this.this$0;
                AnonymousClass3 anonymousClass12 = /* anonymous class already generated */;
                this.L$0 = null;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 5;
                if (BuildersKt.g(c, anonymousClass12, this) == d) {
                    return d;
                }
                return Unit.a;
            }
        } else if (i != 3) {
            if (i == 4) {
                str2 = (String) this.L$0;
                try {
                    ResultKt.b(obj);
                } catch (Exception e3) {
                    e = e3;
                }
            } else if (i == 5) {
                ResultKt.b(obj);
            } else {
                throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
            }
            return Unit.a;
        } else {
            classLoader = (ClassLoader) this.L$3;
            context2 = (Context) this.L$2;
            hashMap2 = (HashMap) this.L$1;
            str = (String) this.L$0;
            try {
                ResultKt.b(obj);
                classLoader2 = classLoader;
                context3 = context2;
                hashMap3 = hashMap2;
                c = Dispatchers.c();
                pluginLoadFragment = this.this$0;
                str3 = str;
                anonymousClass2 = /* anonymous class already generated */;
                this.L$0 = str;
                this.L$1 = null;
                this.L$2 = null;
                this.L$3 = null;
                this.label = 4;
                if (BuildersKt.g(c, anonymousClass2, this) == d) {
                    return d;
                }
            } catch (Exception e4) {
                e = e4;
                str2 = str;
            }
            return Unit.a;
        }
        CoroutineScope coroutineScope2 = coroutineScope;
        str = string;
        hashMap = new HashMap();
        final PluginLoadFragment pluginLoadFragment4 = this.this$0;
        Deferred b = BuildersKt.b(coroutineScope2, null, null, /* anonymous class already generated */, 3, null);
        this.L$0 = str;
        this.L$1 = hashMap;
        this.label = 2;
        obj2 = b.await(this);
        if (obj2 == d) {
            return d;
        }
        context = (Context) obj2;
        if (context != null) {
        }
    }

    PluginLoadFragment$showPluginView$1$1(PluginLoadFragment pluginLoadFragment, Continuation<? super PluginLoadFragment$showPluginView$1$1> continuation) {
        this.this$0 = pluginLoadFragment;
        super(2, continuation);
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        final PluginLoadFragment pluginLoadFragment = this.this$0;
        PluginLoadFragment$showPluginView$1$1 anonymousClass1 = /* anonymous class already generated */;
        anonymousClass1.L$0 = obj;
        return anonymousClass1;
    }

    @Nullable
    public final Object invoke(@NotNull CoroutineScope coroutineScope, @Nullable Continuation<? super Unit> continuation) {
        return ((PluginLoadFragment$showPluginView$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.a);
    }
}