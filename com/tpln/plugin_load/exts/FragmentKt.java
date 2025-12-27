package com.tpln.plugin_load.exts;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import com.alibaba.android.arouter.facade.Postcard;
import com.qihoo360.replugin.RePlugin;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.utils.BugReportUtilsKt;
import com.tpln.core.utils.ThreadManager;
import com.tpln.plugin_load.PluginLoadException;
import com.tpln.plugin_load.R;
import com.tpln.plugin_load.bean.PluginBean;
import com.tpln.plugin_load.slient.PluginManager;
import com.tpln.view.dialog.BaseLoadingDialog;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n\u001a:\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\r¨\u0006\u000e"}, d2 = {"openPlugin", "", "Landroidx/fragment/app/Fragment;", "pluginBean", "Lcom/tpln/plugin_load/bean/PluginBean;", "bundle", "Landroid/os/Bundle;", "isShowLoading", "", "delayTime", "", "openPluginForResult", "resultCode", "", "plugin-load_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: Fragment.kt */
public final class FragmentKt {
    public static final void openPlugin(@NotNull Fragment fragment, @NotNull PluginBean pluginBean, @Nullable Bundle bundle, boolean z, long j) {
        Fragment fragment2 = fragment;
        PluginBean pluginBean2 = pluginBean;
        Bundle bundle2 = bundle;
        boolean z2 = z;
        ReflectUtils.g(fragment, "<this>");
        ReflectUtils.g(pluginBean, "pluginBean");
        ObjectRef objectRef = new ObjectRef();
        if (z2) {
            fragment.requireActivity().runOnUiThread(new n(objectRef, fragment));
        }
        int pluginVersion = RePlugin.getPluginVersion(pluginBean.getPackageName());
        if (pluginVersion >= pluginBean.getVersionCode()) {
            if (pluginVersion != -1) {
                fragment.requireActivity().runOnUiThread(new n(objectRef, fragment));
                Intent intent = new Intent();
                intent.setComponent(new Postcard(pluginBean.getPackageName(), pluginBean.getClassPath()));
                if (bundle2 != null) {
                    intent.putExtras(bundle);
                }
                if (fragment.getActivity() != null) {
                    BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(fragment), Dispatchers.b(), null, new FragmentKt$openPlugin$5(fragment, intent, pluginBean, z, j, objectRef, null), 2, null);
                    return;
                }
                ThreadManager.Companion.getINSTANCE().setExecutors(new w(fragment, intent, pluginBean));
                if (z2) {
                    new Handler(Looper.getMainLooper()).postDelayed(new x(objectRef), j);
                    return;
                }
                return;
            }
        }
        fragment.requireActivity().runOnUiThread(new p(objectRef));
        PluginManager pluginManager = PluginManager.INSTANCE;
        Context requireContext = fragment.requireContext();
        Intrinsics.f(requireContext, "requireContext()");
        pluginManager.initContext(requireContext);
        pluginManager.onPluginClick(pluginBean, bundle, z2);
    }

    public static final void openPluginForResult(@NotNull Fragment fragment, @NotNull PluginBean pluginBean, @Nullable Bundle bundle, boolean z, long j, int i) {
        Fragment fragment2 = fragment;
        PluginBean pluginBean2 = pluginBean;
        Bundle bundle2 = bundle;
        boolean z2 = z;
        ReflectUtils.g(fragment, "<this>");
        ReflectUtils.g(pluginBean, "pluginBean");
        ObjectRef objectRef = new ObjectRef();
        if (z2) {
            fragment.requireActivity().runOnUiThread(new n(objectRef, fragment));
        }
        int pluginVersion = RePlugin.getPluginVersion(pluginBean.getPackageName());
        if (pluginVersion >= pluginBean.getVersionCode()) {
            if (pluginVersion != -1) {
                fragment.requireActivity().runOnUiThread(new n(objectRef, fragment));
                Intent intent = new Intent();
                intent.setComponent(new Postcard(pluginBean.getPackageName(), pluginBean.getClassPath()));
                if (bundle2 != null) {
                    intent.putExtras(bundle);
                }
                if (fragment.getActivity() != null) {
                    BuildersKt.d(LifecycleOwnerKt.getLifecycleScope(fragment), Dispatchers.b(), null, new FragmentKt$openPluginForResult$5(fragment, intent, z, j, objectRef, null), 2, null);
                    return;
                }
                ThreadManager.Companion.getINSTANCE().setExecutors(new m(fragment, intent));
                if (z2) {
                    new Handler(Looper.getMainLooper()).postDelayed(new o(objectRef), j);
                    return;
                }
                return;
            }
        }
        fragment.requireActivity().runOnUiThread(new r(objectRef));
        PluginManager pluginManager = PluginManager.INSTANCE;
        Context requireContext = fragment.requireContext();
        Intrinsics.f(requireContext, "requireContext()");
        pluginManager.initContext(requireContext);
        pluginManager.onPluginClick(pluginBean, bundle, z);
    }

    /* renamed from: openPlugin$lambda-4 */
    private static final void m24openPlugin$lambda-4(Fragment fragment, Intent intent, PluginBean pluginBean) {
        ReflectUtils.g(fragment, "$this_openPlugin");
        ReflectUtils.g(intent, "$dest");
        ReflectUtils.g(pluginBean, "$pluginBean");
        if (fragment.isAdded() && !RePlugin.startActivity(fragment.requireContext(), intent) && !StringsKt.P(pluginBean.getClassPath(), "example", false, 2, null)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("插件打开失败！包名---");
            stringBuilder.append(pluginBean.getPackageName());
            stringBuilder.append("类名---");
            stringBuilder.append(pluginBean.getClassPath());
            BugReportUtilsKt.reportException$default("CLI002", stringBuilder.toString(), null, new PluginLoadException(null, 1, null), 4, null);
        }
    }

    /* renamed from: openPlugin$lambda-0 */
    private static final void m21openPlugin$lambda-0(ObjectRef objectRef, Fragment fragment) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(fragment, "$this_openPlugin");
        FragmentActivity requireActivity = fragment.requireActivity();
        Intrinsics.f(requireActivity, "requireActivity()");
        BaseLoadingDialog baseLoadingDialog = new BaseLoadingDialog(requireActivity);
        objectRef.element = baseLoadingDialog;
        baseLoadingDialog = baseLoadingDialog;
        if (baseLoadingDialog != null) {
            String string = fragment.getResources().getString(R.string.dialog_loading_tips);
            Intrinsics.f(string, "resources.getString(R.string.dialog_loading_tips)");
            baseLoadingDialog.show(string, false);
        }
    }

    /* renamed from: openPluginForResult$lambda-10 */
    private static final void m25openPluginForResult$lambda-10(Fragment fragment, Intent intent) {
        ReflectUtils.g(fragment, "$this_openPluginForResult");
        ReflectUtils.g(intent, "$dest");
        if (fragment.isAdded()) {
            RePlugin.startActivity(fragment.requireContext(), intent);
        }
    }

    /* renamed from: openPluginForResult$lambda-6 */
    private static final void m26openPluginForResult$lambda-6(ObjectRef objectRef, Fragment fragment) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(fragment, "$this_openPluginForResult");
        FragmentActivity requireActivity = fragment.requireActivity();
        Intrinsics.f(requireActivity, "requireActivity()");
        BaseLoadingDialog baseLoadingDialog = new BaseLoadingDialog(requireActivity);
        objectRef.element = baseLoadingDialog;
        baseLoadingDialog = baseLoadingDialog;
        if (baseLoadingDialog != null) {
            String string = fragment.getResources().getString(R.string.dialog_loading_tips);
            Intrinsics.f(string, "resources.getString(R.string.dialog_loading_tips)");
            baseLoadingDialog.show(string, false);
        }
    }

    public static /* synthetic */ void openPlugin$default(Fragment fragment, PluginBean pluginBean, Bundle bundle, boolean z, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        boolean z2 = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            j = 2000;
        }
        openPlugin(fragment, pluginBean, bundle2, z2, j);
    }

    /* renamed from: openPlugin$lambda-1 */
    private static final void m22openPlugin$lambda-1(ObjectRef objectRef) {
        ReflectUtils.g(objectRef, "$dialog");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    /* renamed from: openPlugin$lambda-2 */
    private static final void m23openPlugin$lambda-2(ObjectRef objectRef, Fragment fragment) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(fragment, "$this_openPlugin");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            String string = fragment.getResources().getString(R.string.dialog_loading_tips);
            Intrinsics.f(string, "resources.getString(R.string.dialog_loading_tips)");
            baseLoadingDialog.show(string, true);
        }
    }

    /* renamed from: openPlugin$lambda-5 */
    private static final void m12openPlugin$lambda-5(ObjectRef objectRef) {
        ReflectUtils.g(objectRef, "$dialog");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    public static /* synthetic */ void openPluginForResult$default(Fragment fragment, PluginBean pluginBean, Bundle bundle, boolean z, long j, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        boolean z2 = (i2 & 4) != 0 ? false : z;
        if ((i2 & 8) != 0) {
            j = 2000;
        }
        openPluginForResult(fragment, pluginBean, bundle2, z2, j, i);
    }

    /* renamed from: openPluginForResult$lambda-11 */
    private static final void m14openPluginForResult$lambda-11(ObjectRef objectRef) {
        ReflectUtils.g(objectRef, "$dialog");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    /* renamed from: openPluginForResult$lambda-7 */
    private static final void m27openPluginForResult$lambda-7(ObjectRef objectRef) {
        ReflectUtils.g(objectRef, "$dialog");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    /* renamed from: openPluginForResult$lambda-8 */
    private static final void m28openPluginForResult$lambda-8(ObjectRef objectRef, Fragment fragment) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(fragment, "$this_openPluginForResult");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            String string = fragment.getResources().getString(R.string.dialog_loading_tips);
            Intrinsics.f(string, "resources.getString(R.string.dialog_loading_tips)");
            baseLoadingDialog.show(string, true);
        }
    }
}