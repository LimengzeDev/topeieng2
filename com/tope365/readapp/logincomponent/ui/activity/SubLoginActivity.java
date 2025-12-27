package com.tope365.readapp.logincomponent.ui.activity;

import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.core.content.ContextCompat;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.utils.MyUtils;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.logincomponent.ui.view.popup.BasePopupKt;
import com.tope365.readapp.logincomponent.ui.view.popup.WPopup.Builder;
import com.tope365.readapp.maincomponent.ext.TPSKVExtKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.refactor.R;

@Route(name = "登录页", path = "/logincomponent/login")
public class SubLoginActivity extends CMLoginActivity {
    private void p0() {
        ImageView imageView = (ImageView) findViewById(R.id.iv_login_name_list);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rl_login_username);
        Builder builder = new Builder(this);
        builder.h("VERTICAL");
        builder.b(BasePopupKt.b);
        builder.j(20);
        builder.d(17170445);
        builder.e(new h0(this));
        if (!AppInstallUtilsKt.isInstallApkByName(MyUtils.getString(R.string.package_name_ichinese), this)) {
            if (!TPSKVExtKt.getIsInsure(TPSKV.INSTANCE)) {
                imageView.setBackgroundResource(R.drawable.icon_login_down_username);
                imageView.setOnClickListener(new i0(this, builder, relativeLayout, imageView));
                return;
            }
        }
        imageView.setBackgroundResource(R.drawable.icon_new_login_down_username);
        imageView.setOnClickListener(new g0(this, builder, relativeLayout, imageView));
    }

    @SensorsDataInstrumented
    private /* synthetic */ void s0(Builder builder, RelativeLayout relativeLayout, ImageView imageView, View view) {
        builder.c(TPSKVExtKt.getLoginNames(TPSKV.INSTANCE));
        builder.f(R.drawable.shape_new_login_username_list);
        builder.i(ContextCompat.getColor(this, R.color.color_828BB9));
        builder.g(R.drawable.icon_new_login_down_username, R.drawable.icon_new_login_up_username_ic);
        builder.a().x(relativeLayout, imageView);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
    }

    @SensorsDataInstrumented
    private /* synthetic */ void u0(Builder builder, RelativeLayout relativeLayout, ImageView imageView, View view) {
        builder.c(TPSKVExtKt.getLoginNames(TPSKV.INSTANCE));
        builder.f(R.drawable.shape_login_username_list);
        builder.i(ContextCompat.getColor(this, R.color.color_3A86C0));
        builder.g(R.drawable.icon_login_down_username, R.drawable.icon_login_up_username);
        builder.a().x(relativeLayout, imageView);
        SensorsDataAutoTrackHelper.trackViewOnClick(view);
    }

    private /* synthetic */ void q0(View view, int i) {
        this.h.setText((CharSequence) TPSKVExtKt.getLoginNames(TPSKV.INSTANCE).get(i));
        EditText editText = this.h;
        editText.setSelection(editText.getText().toString().length());
    }

    public void assignViews() {
        super.assignViews();
        p0();
    }

    public /* synthetic */ void r0(View view, int i) {
        q0(view, i);
    }

    public /* synthetic */ void t0(Builder builder, RelativeLayout relativeLayout, ImageView imageView, View view) {
        s0(builder, relativeLayout, imageView, view);
    }

    public /* synthetic */ void v0(Builder builder, RelativeLayout relativeLayout, ImageView imageView, View view) {
        u0(builder, relativeLayout, imageView, view);
    }
}