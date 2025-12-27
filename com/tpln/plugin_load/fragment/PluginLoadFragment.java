package com.tpln.plugin_load.fragment;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import com.airbnb.lottie.LottieAnimationView;
import com.alibaba.android.arouter.base.UniqueKeyTreeMap;
import com.qihoo360.i.IPluginManager;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.exts.ImageViewKt;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.LDBus;
import com.tpln.network.entity.Result;
import com.tpln.network.entity.Result.Error;
import com.tpln.network.entity.Result.Success;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.plugin_load.slient.PluginManager;
import com.tpln.plugin_load.slient.PluginViewModel;
import com.tpln.plugin_load.utils.PluginConstants;
import com.tpln.view.theme.ThemeExpandKt;
import java.lang.ref.SoftReference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.MainCoroutineDispatcher;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006*\u0001\u0006\u0018\u0000 @2\u00020\u0001:\u0001@B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0019H\u0002J\u0012\u0010 \u001a\u00020\t2\b\u0010!\u001a\u0004\u0018\u00010\u0015H\u0002J\b\u0010\"\u001a\u00020\u001eH\u0002J\b\u0010#\u001a\u00020\u001eH\u0002J\b\u0010$\u001a\u00020\u001eH\u0002J\u0010\u0010%\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u0015H\u0002J&\u0010&\u001a\u0004\u0018\u00010\u00152\u0006\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\u001eH\u0016J\b\u0010.\u001a\u00020\u001eH\u0016J\b\u0010/\u001a\u00020\u001eH\u0016J\b\u00100\u001a\u00020\u001eH\u0016J\u001a\u00101\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020\u00152\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\u0010\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u000204H\u0002J\"\u00105\u001a\u00020\u001e2\b\b\u0001\u00106\u001a\u0002042\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u000108J\u001c\u00109\u001a\u00020\u001e2\b\b\u0001\u00106\u001a\u0002042\b\b\u0002\u0010:\u001a\u00020;H\u0002J\u0006\u0010<\u001a\u00020\u001eJ\u001b\u0010=\u001a\u00020\u001e2\b\u0010>\u001a\u0004\u0018\u00010\u0019H@ø\u0001\u0000¢\u0006\u0002\u0010?R\u0014\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0004\n\u0002\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u0018\u0010\u0011\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0013\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000\u0002\u0004\n\u0002\b\u0019¨\u0006A"}, d2 = {"Lcom/tpln/plugin_load/fragment/PluginLoadFragment;", "Landroidx/fragment/app/Fragment;", "()V", "clazz", "Ljava/lang/Class;", "downloadListener", "com/tpln/plugin_load/fragment/PluginLoadFragment$downloadListener$1", "Lcom/tpln/plugin_load/fragment/PluginLoadFragment$downloadListener$1;", "isFinish", "", "isLoaded", "load_iv", "Landroid/widget/ImageView;", "loadingTv", "Landroid/widget/TextView;", "loadingView", "Landroid/widget/LinearLayout;", "lottieBaseLoading", "Ljava/lang/ref/SoftReference;", "Lcom/airbnb/lottie/LottieAnimationView;", "mPluginView", "Landroid/view/View;", "mViewModel", "Lcom/tpln/plugin_load/slient/PluginViewModel;", "packageName", "", "pluginBean", "Ljava/lang/ref/WeakReference;", "Lcom/tpln/plugin_load/bean/PluginBean;", "callLifecycleMethod", "", "methodName", "checkLottieView", "view", "hideLoading", "initData", "initObserve", "initView", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "onPause", "onResume", "onStop", "onViewCreated", "showDownloadProgress", "progress", "", "showError", "resId", "click", "Lkotlin/Function0;", "showLoading", "delayTime", "", "showPluginView", "updatePlugin", "packageStr", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PluginLoadFragment.kt */
public final class PluginLoadFragment extends Fragment {
    @NotNull
    public static final String CLASSPATH = "classPath";
    @NotNull
    public static final Companion Companion = new Companion();
    @NotNull
    public static final String FILEPATH = "filePath";
    @NotNull
    public static final String PLUGINPACKAGE = "pluginPackage";
    @NotNull
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    @Nullable
    private Class<?> clazz;
    @NotNull
    private PluginLoadFragment$downloadListener$1 downloadListener = new PluginLoadFragment$downloadListener$1(this);
    private boolean isFinish = true;
    private boolean isLoaded;
    @Nullable
    private ImageView load_iv;
    @Nullable
    private TextView loadingTv;
    @Nullable
    private LinearLayout loadingView;
    @Nullable
    private SoftReference<LottieAnimationView> lottieBaseLoading;
    @Nullable
    private View mPluginView;
    @NotNull
    private final PluginViewModel mViewModel = new PluginViewModel(null, 1, null);
    @Nullable
    private String packageName = "";
    @Nullable
    private WeakReference<PluginBean> pluginBean;

    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u0004H\u0007J$\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\b\b\u0002\u0010\n\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/tpln/plugin_load/fragment/PluginLoadFragment$Companion;", "", "()V", "CLASSPATH", "", "FILEPATH", "PLUGINPACKAGE", "newInstance", "Lcom/tpln/plugin_load/fragment/PluginLoadFragment;", "classPath", "pluginPackage", "filePath", "plugin-load_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PluginLoadFragment.kt */
    public static final class Companion {
        @JvmStatic
        @NotNull
        public final PluginLoadFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3) {
            String str4 = PluginLoadFragment.CLASSPATH;
            ReflectUtils.g(str, str4);
            String str5 = PluginLoadFragment.PLUGINPACKAGE;
            ReflectUtils.g(str2, str5);
            String str6 = PluginLoadFragment.FILEPATH;
            ReflectUtils.g(str3, str6);
            PluginLoadFragment pluginLoadFragment = new PluginLoadFragment();
            Bundle bundle = new Bundle();
            bundle.putString(str4, str);
            bundle.putString(str5, str2);
            bundle.putString(str6, str3);
            pluginLoadFragment.setArguments(bundle);
            return pluginLoadFragment;
        }

        @JvmStatic
        @NotNull
        public final PluginLoadFragment newInstance(@NotNull String str, @NotNull String str2) {
            String str3 = PluginLoadFragment.CLASSPATH;
            ReflectUtils.g(str, str3);
            String str4 = PluginLoadFragment.PLUGINPACKAGE;
            ReflectUtils.g(str2, str4);
            PluginLoadFragment pluginLoadFragment = new PluginLoadFragment();
            Bundle bundle = new Bundle();
            bundle.putString(str3, str);
            bundle.putString(str4, str2);
            pluginLoadFragment.setArguments(bundle);
            return pluginLoadFragment;
        }

        private Companion() {
        }

        public static /* synthetic */ PluginLoadFragment newInstance$default(Companion companion, String str, String str2, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "com.tpln.plugin.etp";
            }
            return companion.newInstance(str, str2);
        }

        public static /* synthetic */ PluginLoadFragment newInstance$default(Companion companion, String str, String str2, String str3, int i, Object obj) {
            if ((i & 2) != 0) {
                str2 = "com.tpln.plugin.etp";
            }
            if ((i & 4) != 0) {
                str3 = "";
            }
            return companion.newInstance(str, str2, str3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x003d A:{Catch:{ Exception -> 0x00c9 }} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void callLifecycleMethod(String str) {
        try {
            SoftReference softReference;
            LottieAnimationView lottieAnimationView;
            Class cls = this.clazz;
            Animation animation = null;
            int i = 0;
            Method declaredMethod = cls != null ? cls.getDeclaredMethod(str, new Class[0]) : null;
            if (declaredMethod != null) {
                declaredMethod.setAccessible(true);
            }
            if (declaredMethod != null) {
                declaredMethod.invoke(this.mPluginView, new Object[0]);
            }
            if (Intrinsics.b(str, "onResume")) {
                Object obj;
                SoftReference softReference2 = this.lottieBaseLoading;
                if (softReference2 != null) {
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) softReference2.get();
                    if (!(lottieAnimationView2 == null || lottieAnimationView2.isAnimating())) {
                        obj = 1;
                        if (obj != null) {
                            softReference = this.lottieBaseLoading;
                            if (softReference != null) {
                                lottieAnimationView = (LottieAnimationView) softReference.get();
                                if (lottieAnimationView != null) {
                                    lottieAnimationView.q();
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
                obj = null;
                if (obj != null) {
                }
            }
            if (!Intrinsics.b(str, "onPause")) {
                if (!Intrinsics.b(str, "onStop")) {
                    if (Intrinsics.b(str, "onDestroyView")) {
                        softReference = this.lottieBaseLoading;
                        if (softReference != null) {
                            lottieAnimationView = (LottieAnimationView) softReference.get();
                            if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
                                i = 1;
                            }
                        }
                        if (i != 0) {
                            try {
                                softReference = this.lottieBaseLoading;
                                if (softReference != null) {
                                    lottieAnimationView = (LottieAnimationView) softReference.get();
                                    if (lottieAnimationView != null) {
                                        lottieAnimationView.h();
                                    }
                                }
                                softReference = this.lottieBaseLoading;
                                if (softReference != null) {
                                    lottieAnimationView = (LottieAnimationView) softReference.get();
                                    if (lottieAnimationView != null) {
                                        animation = lottieAnimationView.getAnimation();
                                    }
                                }
                                if (animation != null) {
                                    softReference = this.lottieBaseLoading;
                                    if (softReference != null) {
                                        lottieAnimationView = (LottieAnimationView) softReference.get();
                                        if (lottieAnimationView != null) {
                                            lottieAnimationView.clearAnimation();
                                        }
                                    }
                                }
                                softReference = this.lottieBaseLoading;
                                if (softReference != null) {
                                    softReference.clear();
                                    return;
                                }
                                return;
                            } catch (Exception e) {
                                e.printStackTrace();
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
            }
            softReference = this.lottieBaseLoading;
            if (softReference != null) {
                lottieAnimationView = (LottieAnimationView) softReference.get();
                if (lottieAnimationView != null) {
                    lottieAnimationView.pauseAnimation();
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: showError$lambda-13$lambda-12 */
    private static final void m3showError$lambda-13$lambda-12(LinearLayout linearLayout, PluginLoadFragment pluginLoadFragment, int i, Function0 function0) {
        ReflectUtils.g(linearLayout, "$this_run");
        ReflectUtils.g(pluginLoadFragment, "this$0");
        String metaDataByString = AppManagerKt.getMetaDataByString("default_error");
        int identifier = !TextUtils.isEmpty(metaDataByString) ? linearLayout.getContext().getResources().getIdentifier(metaDataByString, "drawable", linearLayout.getContext().getPackageName()) : R.drawable.ic_error;
        linearLayout.setVisibility(0);
        ImageView imageView = pluginLoadFragment.load_iv;
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        if (pluginLoadFragment.checkLottieView(pluginLoadFragment.getView())) {
            SoftReference softReference = pluginLoadFragment.lottieBaseLoading;
            LinearLayout linearLayout2 = softReference != null ? (LottieAnimationView) softReference.get() : null;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(8);
            }
        }
        ImageView imageView2 = pluginLoadFragment.load_iv;
        if (imageView2 != null) {
            ImageViewKt.showImage(imageView2, identifier);
        }
        TextView textView = pluginLoadFragment.loadingTv;
        if (textView != null) {
            textView.setText(linearLayout.getResources().getString(i));
        }
        TextView textView2 = pluginLoadFragment.loadingTv;
        if (textView2 != null) {
            ViewKt.clickDelay$default(textView2, new PluginLoadFragment$showError$1$1$1(pluginLoadFragment, function0), 0, 0, false, 14, null);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x004c  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    /* renamed from: showDownloadProgress$lambda-6$lambda-5 */
    private static final void m2showDownloadProgress$lambda-6$lambda-5(LinearLayout linearLayout, PluginLoadFragment pluginLoadFragment, int i) {
        ReflectUtils.g(linearLayout, "$this_run");
        ReflectUtils.g(pluginLoadFragment, "this$0");
        linearLayout.setVisibility(0);
        ImageView imageView = pluginLoadFragment.load_iv;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (pluginLoadFragment.checkLottieView(pluginLoadFragment.getView())) {
            Object obj;
            SoftReference softReference = pluginLoadFragment.lottieBaseLoading;
            LinearLayout linearLayout2 = softReference != null ? (LottieAnimationView) softReference.get() : null;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            softReference = pluginLoadFragment.lottieBaseLoading;
            if (softReference != null) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) softReference.get();
                if (!(lottieAnimationView == null || lottieAnimationView.isAnimating())) {
                    obj = 1;
                    if (obj != null) {
                        softReference = pluginLoadFragment.lottieBaseLoading;
                        if (softReference != null) {
                            lottieAnimationView = (LottieAnimationView) softReference.get();
                            if (lottieAnimationView != null) {
                                lottieAnimationView.q();
                            }
                        }
                    }
                }
            }
            obj = null;
            if (obj != null) {
            }
        }
        TextView textView = pluginLoadFragment.loadingTv;
        if (textView != null) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.a;
            String string = linearLayout.getResources().getString(R.string.dialog_load_resources);
            Intrinsics.f(string, "resources.getString(R.st…ng.dialog_load_resources)");
            Object[] objArr = new Object[1];
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(i);
            stringBuilder.append('%');
            objArr[0] = stringBuilder.toString();
            string = String.format(string, Arrays.copyOf(objArr, 1));
            Intrinsics.f(string, "format(format, *args)");
            textView.setText(string);
        }
    }

    public void onDestroyView() {
        callLifecycleMethod("onDestroyView");
        Class cls = null;
        try {
            LottieAnimationView lottieAnimationView;
            SoftReference softReference;
            this.clazz = null;
            this.mPluginView = null;
            this.mViewModel.cancel();
            SoftReference softReference2 = this.lottieBaseLoading;
            if (softReference2 != null) {
                lottieAnimationView = (LottieAnimationView) softReference2.get();
                if (lottieAnimationView != null) {
                    lottieAnimationView.h();
                }
            }
            softReference2 = this.lottieBaseLoading;
            if (softReference2 != null) {
                lottieAnimationView = (LottieAnimationView) softReference2.get();
                if (lottieAnimationView != null) {
                    cls = lottieAnimationView.getAnimation();
                }
            }
            if (cls != null) {
                softReference = this.lottieBaseLoading;
                if (softReference != null) {
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) softReference.get();
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.clearAnimation();
                    }
                }
            }
            softReference = this.lottieBaseLoading;
            if (softReference != null) {
                softReference.clear();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m1initObserve$lambda-3(PluginLoadFragment pluginLoadFragment, Result result) {
        ReflectUtils.g(pluginLoadFragment, "this$0");
        if (result instanceof Success) {
            PluginBean pluginBean = (PluginBean) ((Success) result).getData();
            if (pluginBean != null) {
                WeakReference weakReference = pluginLoadFragment.pluginBean;
                if (weakReference != null) {
                    weakReference.clear();
                }
                pluginLoadFragment.pluginBean = new WeakReference(pluginBean);
                if (RePlugin.getPluginVersion(pluginBean.getPackageName()) < pluginBean.getVersionCode()) {
                    PluginManager.onPluginClick$default(PluginManager.INSTANCE, pluginBean, null, false, 6, null);
                } else {
                    pluginLoadFragment.showPluginView();
                }
            }
        } else if (result instanceof Error) {
            pluginLoadFragment.showError(R.string.load_error, new PluginLoadFragment$initObserve$1$2(pluginLoadFragment));
        }
    }

    /* renamed from: showLoading$lambda-9$lambda-7 */
    private static final void m4showLoading$lambda-9$lambda-7(LinearLayout linearLayout, PluginLoadFragment pluginLoadFragment, int i) {
        ReflectUtils.g(linearLayout, "$this_run");
        ReflectUtils.g(pluginLoadFragment, "this$0");
        int i2 = 0;
        linearLayout.setVisibility(0);
        ImageView imageView = pluginLoadFragment.load_iv;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        if (pluginLoadFragment.checkLottieView(pluginLoadFragment.getView())) {
            SoftReference softReference = pluginLoadFragment.lottieBaseLoading;
            LinearLayout linearLayout2 = softReference != null ? (LottieAnimationView) softReference.get() : null;
            if (linearLayout2 != null) {
                linearLayout2.setVisibility(0);
            }
            softReference = pluginLoadFragment.lottieBaseLoading;
            if (softReference != null) {
                LottieAnimationView lottieAnimationView = (LottieAnimationView) softReference.get();
                if (!(lottieAnimationView == null || lottieAnimationView.isAnimating())) {
                    i2 = 1;
                }
            }
            if (i2 != 0) {
                SoftReference softReference2 = pluginLoadFragment.lottieBaseLoading;
                if (softReference2 != null) {
                    LottieAnimationView lottieAnimationView2 = (LottieAnimationView) softReference2.get();
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.q();
                    }
                }
            }
        }
        TextView textView = pluginLoadFragment.loadingTv;
        if (textView != null) {
            textView.setText(linearLayout.getResources().getString(i));
        }
    }

    /* JADX WARNING: Missing block: B:8:0x0017, code:
            if ((r0 != null ? (com.airbnb.lottie.LottieAnimationView) r0.get() : null) == null) goto L_0x0019;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final boolean checkLottieView(View view) {
        if (!isAdded()) {
            return false;
        }
        SoftReference softReference = this.lottieBaseLoading;
        Object obj = null;
        if (softReference != null) {
        }
        if (view != null) {
            obj = (LottieAnimationView) view.findViewById(R.id.load_lottie);
        }
        SoftReference softReference2 = new SoftReference(obj);
        this.lottieBaseLoading = softReference2;
        if (softReference2 != null) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) softReference2.get();
            if (lottieAnimationView != null) {
                lottieAnimationView.setScale(0.9f);
                ThemeExpandKt.setCustomImageAndAnimationDelegate(lottieAnimationView, AppManagerKt.getLottieAnimation(), AppManagerKt.getLottieLoading());
            }
        }
        return true;
    }

    /* JADX WARNING: Removed duplicated region for block: B:14:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final Object updatePlugin(String str, Continuation<? super Unit> continuation) {
        PluginLoadFragment$updatePlugin$1 pluginLoadFragment$updatePlugin$1;
        Object obj;
        Object d;
        int i;
        if (continuation instanceof PluginLoadFragment$updatePlugin$1) {
            pluginLoadFragment$updatePlugin$1 = (PluginLoadFragment$updatePlugin$1) continuation;
            int i2 = pluginLoadFragment$updatePlugin$1.label;
            if ((i2 & IPluginManager.PROCESS_AUTO) != 0) {
                pluginLoadFragment$updatePlugin$1.label = i2 - IPluginManager.PROCESS_AUTO;
                obj = pluginLoadFragment$updatePlugin$1.result;
                d = IntrinsicsKt.d();
                i = pluginLoadFragment$updatePlugin$1.label;
                if (i != 0) {
                    ResultKt.b(obj);
                    Context fetchContext = RePlugin.fetchContext(str);
                    MainCoroutineDispatcher c = Dispatchers.c();
                    PluginLoadFragment$updatePlugin$2 pluginLoadFragment$updatePlugin$2 = new PluginLoadFragment$updatePlugin$2(fetchContext, null);
                    pluginLoadFragment$updatePlugin$1.label = 1;
                    if (BuildersKt.g(c, pluginLoadFragment$updatePlugin$2, pluginLoadFragment$updatePlugin$1) == d) {
                        return d;
                    }
                } else if (i == 1) {
                    try {
                        ResultKt.b(obj);
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                } else {
                    throw new UniqueKeyTreeMap("call to 'resume' before 'invoke' with coroutine");
                }
                return Unit.a;
            }
        }
        pluginLoadFragment$updatePlugin$1 = /* anonymous class already generated */;
        obj = pluginLoadFragment$updatePlugin$1.result;
        d = IntrinsicsKt.d();
        i = pluginLoadFragment$updatePlugin$1.label;
        if (i != 0) {
        }
        return Unit.a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x0028  */
    /* JADX WARNING: Removed duplicated region for block: B:14:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void initData() {
        String str = this.packageName;
        if (str != null) {
            Object obj;
            Bundle arguments = getArguments();
            CharSequence string = arguments != null ? arguments.getString(FILEPATH) : null;
            if (string != null) {
                if (string.length() != 0) {
                    obj = null;
                    if (obj == null) {
                        this.mViewModel.getPluginByPackage(str, false, false);
                        return;
                    }
                    PluginManager pluginManager = PluginManager.INSTANCE;
                    Context requireContext = requireContext();
                    Intrinsics.f(requireContext, "requireContext()");
                    pluginManager.initContext(requireContext);
                    BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.b(), null, new PluginLoadFragment$initData$1$1(string, null), 2, null);
                    return;
                }
            }
            obj = 1;
            if (obj == null) {
            }
        }
    }

    private final void initView(View view) {
        Bundle arguments = getArguments();
        this.packageName = arguments != null ? arguments.getString(PLUGINPACKAGE) : null;
        this.loadingView = (LinearLayout) view.findViewById(R.id.ll_loading);
        this.load_iv = (ImageView) view.findViewById(R.id.load_iv);
        this.loadingTv = (TextView) view.findViewById(R.id.loadingTv);
        checkLottieView(view);
        showLoading$default(this, R.string.dialog_loading_tips, 0, 2, null);
    }

    @SensorsDataInstrumented
    public void onResume() {
        PluginManager.INSTANCE.setUpDownloadListener(this.downloadListener);
        this.isFinish = true;
        callLifecycleMethod("onResume");
        super.onResume();
        SensorsDataAutoTrackHelper.trackFragmentResume(this);
    }

    @SensorsDataInstrumented
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        ReflectUtils.g(view, "view");
        super.onViewCreated(view, bundle);
        initView(view);
        initData();
        initObserve();
        SensorsDataAutoTrackHelper.onFragmentViewCreated(this, view, bundle);
    }

    private final void initObserve() {
        this.mViewModel.getPluginInfo().observe(this, new f(this));
        LDBus lDBus = LDBus.INSTANCE;
        lDBus.observer(PluginConstants.MSG_PLUGIN_ADD_DOWNLOAD_LISTENER, new PluginLoadFragment$initObserve$2(this));
        lDBus.observer(PluginConstants.MSG_PLUGIN_INFO, new PluginLoadFragment$initObserve$3(this));
        lDBus.observer(PluginConstants.MSG_PLUGIN_NEED_RELOAD_FRAGMENT, new PluginLoadFragment$initObserve$4(this));
    }

    private final void showLoading(@StringRes int i, long j) {
        LinearLayout linearLayout = this.loadingView;
        if (linearLayout != null) {
            linearLayout.post(new a(linearLayout, this, i));
            if (j > 0) {
                linearLayout.postDelayed(new b(linearLayout), j);
            }
        }
    }

    public void onPause() {
        PluginManager.INSTANCE.removeListeners();
        callLifecycleMethod("onPause");
        super.onPause();
    }

    public final void showPluginView() {
        synchronized (this) {
            BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(this), Dispatchers.b(), null, /* anonymous class already generated */, 2, null);
        }
    }

    private final void hideLoading() {
        LinearLayout linearLayout = this.loadingView;
        if (linearLayout != null) {
            linearLayout.post(new b(linearLayout));
        }
    }

    private final void showDownloadProgress(int i) {
        LinearLayout linearLayout = this.loadingView;
        if (linearLayout != null) {
            linearLayout.post(new a(linearLayout, this, i));
        }
    }

    public void onStop() {
        callLifecycleMethod("onStop");
        super.onStop();
    }

    public final void showError(@StringRes int i, @Nullable Function0<Unit> function0) {
        LinearLayout linearLayout = this.loadingView;
        if (linearLayout != null) {
            linearLayout.post(new c(linearLayout, this, i, function0));
        }
    }

    /* renamed from: hideLoading$lambda-11$lambda-10 */
    private static final void m0hideLoading$lambda-11$lambda-10(LinearLayout linearLayout) {
        ReflectUtils.g(linearLayout, "$this_run");
        linearLayout.setVisibility(8);
    }

    public static /* synthetic */ void showError$default(PluginLoadFragment pluginLoadFragment, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        pluginLoadFragment.showError(i, function0);
    }

    static /* synthetic */ void showLoading$default(PluginLoadFragment pluginLoadFragment, int i, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            j = -1;
        }
        pluginLoadFragment.showLoading(i, j);
    }

    /* renamed from: showLoading$lambda-9$lambda-8 */
    private static final void m5showLoading$lambda-9$lambda-8(LinearLayout linearLayout) {
        ReflectUtils.g(linearLayout, "$this_run");
        linearLayout.setVisibility(8);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        ReflectUtils.g(layoutInflater, "inflater");
        return getLayoutInflater().inflate(R.layout.fragment_plugin_load_root, viewGroup, false);
    }

    @JvmStatic
    @NotNull
    public static final PluginLoadFragment newInstance(@NotNull String str, @NotNull String str2) {
        return Companion.newInstance(str, str2);
    }

    @JvmStatic
    @NotNull
    public static final PluginLoadFragment newInstance(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        return Companion.newInstance(str, str2, str3);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        Map map = this._$_findViewCache;
        View view = (View) map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = getView();
        if (view != null) {
            view = view.findViewById(i);
            if (view != null) {
                map.put(Integer.valueOf(i), view);
                return view;
            }
        }
        return null;
    }

    @SensorsDataInstrumented
    public void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        SensorsDataAutoTrackHelper.trackOnHiddenChanged(this, z);
    }

    @SensorsDataInstrumented
    public void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        SensorsDataAutoTrackHelper.trackFragmentSetUserVisibleHint(this, z);
    }
}