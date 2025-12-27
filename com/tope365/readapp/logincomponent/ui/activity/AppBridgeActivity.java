package com.tope365.readapp.logincomponent.ui.activity;

import android.view.View;
import com.readapp.basecommon.commonutils.PermissionUtils;
import com.tpln.core.utils.L;
import com.tpln.module.login.LoginUtilsKt;
import com.tpln.module.start.welcome.StartUpBaseActivity;
import com.tpln.refactor.R;
import com.tpln.refactor.databinding.ActivityAppbridgeBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J-\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\u001f\u0010\u0010\u001a\u00020\u00072\u0010\u0010\n\u001a\f\u0012\u0006\b\u0001\u0012\u00020\f\u0018\u00010\u000bH\u0016¢\u0006\u0002\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/tope365/readapp/logincomponent/ui/activity/AppBridgeActivity;", "Lcom/tpln/module/start/welcome/StartUpBaseActivity;", "Lcom/tpln/refactor/databinding/ActivityAppbridgeBinding;", "()V", "getLayoutId", "", "initView", "", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "requestPermissions", "([Ljava/lang/String;)V", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: AppBridgeActivity.kt */
public final class AppBridgeActivity extends StartUpBaseActivity<ActivityAppbridgeBinding> {
    @NotNull
    public Map<Integer, View> a = new LinkedHashMap();

    public void onRequestPermissionsResult(int i, @NotNull String[] strArr, @NotNull int[] iArr) {
        Intrinsics.g(strArr, "permissions");
        Intrinsics.g(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (ArraysKt.z(iArr, -1)) {
            LoginUtilsKt.openLoginPath(true);
        } else {
            checkPermissionToLogin(false);
        }
    }

    public void initView() {
        super.initView();
        L.e("AppBridgeActivity shareLanguage initView");
    }

    public int getLayoutId() {
        return R.layout.activity_appbridge;
    }

    public void requestPermissions(@Nullable String[] strArr) {
        PermissionUtils.requestMultiPermissions(this, null);
    }

    public void _$_clearFindViewByIdCache() {
        this.a.clear();
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        Map map = this.a;
        View view = (View) map.get(Integer.valueOf(i));
        if (view != null) {
            return view;
        }
        view = findViewById(i);
        if (view == null) {
            return null;
        }
        map.put(Integer.valueOf(i), view);
        return view;
    }
}