package com.readapp.newreadappeng;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tope365.readapp.logincomponent.ui.activity.WelcomeActivity;
import com.tpln.core.storage.TPSKV;
import com.tpln.module.exts.TpskvSpExtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0014¨\u0006\u0007"}, d2 = {"Lcom/readapp/newreadappeng/AppActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "app_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: AppActivity.kt */
public final class AppActivity extends AppCompatActivity {
    @NotNull
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();

    protected void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        TPSKV tpskv = TPSKV.INSTANCE;
        String str = "";
        TpskvSpExtKt.setTokenFromOtherApp(tpskv, str);
        TpskvSpExtKt.setAppInfoFromOtherApp(tpskv, str);
        Bundle extras = getIntent().getExtras();
        Object obj = 1;
        if (extras != null) {
            String string = extras.getString("token", str);
            if (string != null) {
                if ((string.length() > 0 ? 1 : null) != null) {
                    TpskvSpExtKt.setTokenFromOtherApp(tpskv, string);
                }
            }
        }
        extras = getIntent().getExtras();
        if (extras != null) {
            str = extras.getString("appInfo", str);
            if (str != null) {
                if (str.length() <= 0) {
                    obj = null;
                }
                if (obj != null) {
                    TpskvSpExtKt.setAppInfoFromOtherApp(tpskv, str);
                }
            }
        }
        startActivity(new Intent(this, WelcomeActivity.class));
        finish();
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
        view = findViewById(i);
        if (view == null) {
            return null;
        }
        map.put(Integer.valueOf(i), view);
        return view;
    }
}