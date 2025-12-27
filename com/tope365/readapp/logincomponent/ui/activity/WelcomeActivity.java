package com.tope365.readapp.logincomponent.ui.activity;

import android.content.Intent;
import android.os.Build.VERSION;
import android.view.View;
import androidx.core.app.ActivityCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.qihoo360.replugin.utils.ReflectUtils;
import com.tpln.core.utils.L;
import com.tpln.module.start.welcome.StartUpBaseActivity;
import com.tpln.plugin_load.slient.SilentDownloadService;
import com.tpln.refactor.R;
import com.tpln.refactor.databinding.ActivityWelcomeBinding;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H\u0016J\b\u0010\u0006\u001a\u00020\u0007H\u0016J-\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\f0\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0002\u0010\u000fJ\b\u0010\u0010\u001a\u00020\u0007H\u0002¨\u0006\u0011"}, d2 = {"Lcom/tope365/readapp/logincomponent/ui/activity/WelcomeActivity;", "Lcom/tpln/module/start/welcome/StartUpBaseActivity;", "Lcom/tpln/refactor/databinding/ActivityWelcomeBinding;", "()V", "getLayoutId", "", "initView", "", "onRequestPermissionsResult", "requestCode", "permissions", "", "", "grantResults", "", "(I[Ljava/lang/String;[I)V", "permissionDeniedForever", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "欢迎页", path = "/logincomponent/welcome")
/* compiled from: WelcomeActivity.kt */
public final class WelcomeActivity extends StartUpBaseActivity<ActivityWelcomeBinding> {
    @NotNull
    public Map<Integer, View> a = new LinkedHashMap();

    public void onRequestPermissionsResult(int i, @NotNull String[] strArr, @NotNull int[] iArr) {
        ReflectUtils.g(strArr, "permissions");
        ReflectUtils.g(iArr, "grantResults");
        super.onRequestPermissionsResult(i, strArr, iArr);
        if (i == getMRequestCode()) {
            Object obj;
            for (int i2 : iArr) {
                if (i2 == -1 && VERSION.SDK_INT >= 23) {
                    requestPermissions(strArr);
                    obj = 1;
                    break;
                }
            }
            obj = null;
            int length = strArr.length;
            int i3 = 0;
            while (i3 < length) {
                boolean shouldShowRequestPermissionRationale = ActivityCompat.shouldShowRequestPermissionRationale(this, strArr[i3]);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("canShowPermissionDialog:");
                stringBuilder.append(shouldShowRequestPermissionRationale);
                L.e(stringBuilder.toString());
                if (shouldShowRequestPermissionRationale) {
                    i3++;
                } else {
                    L.e("权限点击拒绝不再询问");
                    a();
                    return;
                }
            }
            if (obj == null) {
                StartUpBaseActivity.checkPermissionToLogin$default(this, false, 1, null);
            }
        }
    }

    public void initView() {
        L.e("WelcomeActivity shareLanguage initView");
        try {
            stopService(new Intent(this, SilentDownloadService.class));
        } catch (Exception e) {
            e.printStackTrace();
        }
        super.initView();
    }

    private final void a() {
        startActivity(new Intent(this, AppBridgeActivity.class));
        overridePendingTransition(R.anim.anim_enter, R.anim.anim_exit);
        finish();
    }

    public int getLayoutId() {
        return R.layout.activity_welcome;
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