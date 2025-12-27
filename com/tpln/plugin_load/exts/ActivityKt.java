package com.tpln.plugin_load.exts;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleOwner;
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

@Metadata(d1 = {"\u0000,\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\u001a2\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n\u001a:\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\b\u001a:\u0010\f\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n¨\u0006\u000f"}, d2 = {"openPlugin", "", "Landroid/app/Activity;", "pluginBean", "Lcom/tpln/plugin_load/bean/PluginBean;", "bundle", "Landroid/os/Bundle;", "isShowLoading", "", "delayTime", "", "isFinish", "openPluginForResult", "resultCode", "", "plugin-load_release"}, k = 2, mv = {1, 6, 0}, xi = 48)
/* compiled from: Activity.kt */
public final class ActivityKt {
    public static final void openPlugin(@NotNull Activity activity, @NotNull PluginBean pluginBean, @Nullable Bundle bundle, boolean z, long j, boolean z2) {
        Activity activity2 = activity;
        PluginBean pluginBean2 = pluginBean;
        Bundle bundle2 = bundle;
        boolean z3 = z;
        ReflectUtils.g(activity2, "<this>");
        ReflectUtils.g(pluginBean2, "pluginBean");
        ObjectRef objectRef = new ObjectRef();
        if (z3) {
            activity2.runOnUiThread(new c(objectRef, activity2));
        }
        int pluginVersion = RePlugin.getPluginVersion(pluginBean.getPackageName());
        if (pluginVersion >= pluginBean.getVersionCode()) {
            if (pluginVersion != -1) {
                activity2.runOnUiThread(new c(objectRef, activity2));
                Intent intent = new Intent();
                intent.setComponent(new Postcard(pluginBean.getPackageName(), pluginBean.getClassPath()));
                if (bundle2 != null) {
                    intent.putExtras(bundle2);
                }
                if (activity2 instanceof AppCompatActivity) {
                    BuildersKt.d(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) activity2), Dispatchers.b(), null, new ActivityKt$openPlugin$5(activity, intent, pluginBean, z, j, objectRef, null), 2, null);
                } else {
                    ThreadManager.Companion.getINSTANCE().setExecutors(new b(intent, activity2, pluginBean2));
                    if (z3) {
                        new Handler(Looper.getMainLooper()).postDelayed(new d(objectRef), j);
                    }
                }
                if (z2) {
                    activity.finish();
                    return;
                }
                return;
            }
        }
        activity2.runOnUiThread(new h(objectRef));
        PluginManager pluginManager = PluginManager.INSTANCE;
        pluginManager.initContext(activity2);
        pluginManager.onPluginClick(pluginBean2, bundle2, z3);
    }

    public static final void openPluginForResult(@NotNull Activity activity, @NotNull PluginBean pluginBean, @Nullable Bundle bundle, int i, boolean z, long j) {
        Activity activity2 = activity;
        PluginBean pluginBean2 = pluginBean;
        Bundle bundle2 = bundle;
        boolean z2 = z;
        ReflectUtils.g(activity, "<this>");
        ReflectUtils.g(pluginBean, "pluginBean");
        ObjectRef objectRef = new ObjectRef();
        if (z2) {
            activity.runOnUiThread(new c(objectRef, activity));
        }
        int pluginVersion = RePlugin.getPluginVersion(pluginBean.getPackageName());
        if (pluginVersion >= pluginBean.getVersionCode()) {
            if (pluginVersion != -1) {
                activity.runOnUiThread(new c(objectRef, activity));
                Intent intent = new Intent();
                intent.setComponent(new Postcard(pluginBean.getPackageName(), pluginBean.getClassPath()));
                if (bundle2 != null) {
                    intent.putExtras(bundle);
                }
                if (activity2 instanceof AppCompatActivity) {
                    BuildersKt.d(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) activity2), Dispatchers.b(), null, new ActivityKt$openPluginForResult$5(activity, intent, z, j, objectRef, null), 2, null);
                    return;
                }
                ThreadManager.Companion.getINSTANCE().setExecutors(new g(intent, activity));
                if (z2) {
                    new Handler(Looper.getMainLooper()).postDelayed(new k(objectRef), j);
                    return;
                }
                return;
            }
        }
        activity.runOnUiThread(new a(objectRef));
        PluginManager pluginManager = PluginManager.INSTANCE;
        pluginManager.initContext(activity);
        pluginManager.onPluginClick(pluginBean, bundle, z2);
    }

    /* renamed from: openPlugin$lambda-4 */
    private static final void m11openPlugin$lambda-4(Intent intent, Activity activity, PluginBean pluginBean) {
        ReflectUtils.g(intent, "$dest");
        ReflectUtils.g(activity, "$this_openPlugin");
        ReflectUtils.g(pluginBean, "$pluginBean");
        intent.addFlags(268435456);
        if (!RePlugin.startActivity(activity.getApplication(), intent) && !StringsKt.P(pluginBean.getClassPath(), "example", false, 2, null)) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("插件打开失败！包名---");
            stringBuilder.append(pluginBean.getPackageName());
            stringBuilder.append("类名---");
            stringBuilder.append(pluginBean.getClassPath());
            BugReportUtilsKt.reportException$default("CLI002", stringBuilder.toString(), null, new PluginLoadException(null, 1, null), 4, null);
        }
    }

    /* renamed from: openPlugin$lambda-0 */
    private static final void m8openPlugin$lambda-0(ObjectRef objectRef, Activity activity) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(activity, "$this_openPlugin");
        BaseLoadingDialog baseLoadingDialog = new BaseLoadingDialog(activity);
        objectRef.element = baseLoadingDialog;
        baseLoadingDialog = baseLoadingDialog;
        if (baseLoadingDialog != null) {
            String string = activity.getResources().getString(R.string.dialog_loading_tips);
            Intrinsics.f(string, "resources.getString(R.string.dialog_loading_tips)");
            baseLoadingDialog.show(string, false);
        }
    }

    /* renamed from: openPluginForResult$lambda-10 */
    private static final void m13openPluginForResult$lambda-10(Intent intent, Activity activity) {
        ReflectUtils.g(intent, "$dest");
        ReflectUtils.g(activity, "$this_openPluginForResult");
        intent.addFlags(268435456);
        RePlugin.startActivity(activity.getApplication(), intent);
    }

    /* renamed from: openPluginForResult$lambda-6 */
    private static final void m15openPluginForResult$lambda-6(ObjectRef objectRef, Activity activity) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(activity, "$this_openPluginForResult");
        BaseLoadingDialog baseLoadingDialog = new BaseLoadingDialog(activity);
        objectRef.element = baseLoadingDialog;
        baseLoadingDialog = baseLoadingDialog;
        if (baseLoadingDialog != null) {
            String string = activity.getResources().getString(R.string.dialog_loading_tips);
            Intrinsics.f(string, "resources.getString(R.string.dialog_loading_tips)");
            baseLoadingDialog.show(string, false);
        }
    }

    public static final void openPlugin(@NotNull Activity activity, @NotNull PluginBean pluginBean, @Nullable Bundle bundle, boolean z, long j) {
        ReflectUtils.g(activity, "<this>");
        ReflectUtils.g(pluginBean, "pluginBean");
        openPlugin(activity, pluginBean, bundle, z, j, false);
    }

    public static /* synthetic */ void openPlugin$default(Activity activity, PluginBean pluginBean, Bundle bundle, boolean z, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        boolean z2 = (i & 4) != 0 ? false : z;
        if ((i & 8) != 0) {
            j = 2000;
        }
        openPlugin(activity, pluginBean, bundle2, z2, j);
    }

    public static /* synthetic */ void openPlugin$default(Activity activity, PluginBean pluginBean, Bundle bundle, boolean z, long j, boolean z2, int i, Object obj) {
        if ((i & 2) != 0) {
            bundle = null;
        }
        openPlugin(activity, pluginBean, bundle, (i & 4) != 0 ? false : z, j, (i & 16) != 0 ? false : z2);
    }

    /* renamed from: openPlugin$lambda-1 */
    private static final void m9openPlugin$lambda-1(ObjectRef objectRef) {
        ReflectUtils.g(objectRef, "$dialog");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    /* renamed from: openPlugin$lambda-2 */
    private static final void m10openPlugin$lambda-2(ObjectRef objectRef, Activity activity) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(activity, "$this_openPlugin");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            String string = activity.getResources().getString(R.string.dialog_loading_tips);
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

    public static /* synthetic */ void openPluginForResult$default(Activity activity, PluginBean pluginBean, Bundle bundle, int i, boolean z, long j, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            bundle = null;
        }
        Bundle bundle2 = bundle;
        boolean z2 = (i2 & 8) != 0 ? false : z;
        if ((i2 & 16) != 0) {
            j = 2000;
        }
        openPluginForResult(activity, pluginBean, bundle2, i, z2, j);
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
    private static final void m16openPluginForResult$lambda-7(ObjectRef objectRef) {
        ReflectUtils.g(objectRef, "$dialog");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            baseLoadingDialog.dismiss();
        }
    }

    /* renamed from: openPluginForResult$lambda-8 */
    private static final void m17openPluginForResult$lambda-8(ObjectRef objectRef, Activity activity) {
        ReflectUtils.g(objectRef, "$dialog");
        ReflectUtils.g(activity, "$this_openPluginForResult");
        BaseLoadingDialog baseLoadingDialog = (BaseLoadingDialog) objectRef.element;
        if (baseLoadingDialog != null) {
            String string = activity.getResources().getString(R.string.dialog_loading_tips);
            Intrinsics.f(string, "resources.getString(R.string.dialog_loading_tips)");
            baseLoadingDialog.show(string, true);
        }
    }
}