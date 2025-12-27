package com.tope365.readapp.logincomponent.ui.activity;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.mvc.activity.BaseMvcActivity;
import com.tope365.readapp.logincomponent.model.bean.TimeZoneBean;
import com.tope365.readapp.logincomponent.ui.adapter.TimeZoneListAdapter;
import com.tpln.view.widget.sougoutext.NoShareEditText;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001(B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J+\u0010\u0018\u001a\u00020\u0014\"\u0004\b\u0000\u0010\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u0002H\u0019H\u0016¢\u0006\u0002\u0010\u001fJ\u001a\u0010 \u001a\u00020\u00142\u0006\u0010\u001a\u001a\u00020\u001b2\b\u0010!\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\"\u001a\u00020\u0014H\u0016J\b\u0010#\u001a\u00020$H\u0016J\u0010\u0010%\u001a\u00020\u00142\b\u0010\u0007\u001a\u0004\u0018\u00010\bJ\b\u0010&\u001a\u00020\u001dH\u0016J\b\u0010'\u001a\u00020\u001bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X.¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X.¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX.¢\u0006\u0002\n\u0000R\u0016\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX.¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\nX.¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X.¢\u0006\u0002\n\u0000¨\u0006)"}, d2 = {"Lcom/tope365/readapp/logincomponent/ui/activity/TimeZoneListActivity;", "Lcom/tope365/mvc/activity/BaseMvcActivity;", "()V", "adapter", "Lcom/tope365/readapp/logincomponent/ui/adapter/TimeZoneListAdapter;", "etTimeZone", "Lcom/tpln/view/widget/sougoutext/NoShareEditText;", "finishListener", "Lcom/tope365/readapp/logincomponent/ui/activity/TimeZoneListActivity$onFinishListener;", "ivClear", "Landroid/widget/ImageView;", "list", "", "Lcom/tope365/readapp/logincomponent/model/bean/TimeZoneBean;", "recyclerview", "Landroidx/recyclerview/widget/RecyclerView;", "timeZoneBack", "tvTimeZone", "Landroid/widget/TextView;", "finish", "", "initBefore", "initView", "initdata", "onSuccess", "E", "type", "", "res", "", "e", "(ILjava/lang/String;Ljava/lang/Object;)V", "onfail", "errorType", "reflash", "setHasWL", "", "setOnFinishListener", "setTag", "setXMLView", "onFinishListener", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "时区列表", path = "/timeZone/list")
/* compiled from: TimeZoneListActivity.kt */
public final class TimeZoneListActivity extends BaseMvcActivity {
    private NoShareEditText a;
    private ImageView b;
    private RecyclerView c;
    private TimeZoneListAdapter d;
    private ImageView e;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u0012\u0010\u0002\u001a\u00020\u00032\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005H&¨\u0006\u0006"}, d2 = {"Lcom/tope365/readapp/logincomponent/ui/activity/TimeZoneListActivity$onFinishListener;", "", "finishParams", "", "timeZoneBean", "Lcom/tope365/readapp/logincomponent/model/bean/TimeZoneBean;", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: TimeZoneListActivity.kt */
    public interface onFinishListener {
        void finishParams(@Nullable TimeZoneBean timeZoneBean);
    }

    @SensorsDataInstrumented
    private static final void m(TimeZoneListActivity timeZoneListActivity, View view) {
    }

    private static final void n(TimeZoneListActivity timeZoneListActivity, int i, Object obj) {
    }

    public static /* synthetic */ void o(TimeZoneListActivity timeZoneListActivity, View view) {
    }

    public static /* synthetic */ void p(TimeZoneListActivity timeZoneListActivity, int i, Object obj) {
    }

    public void finish() {
    }

    public void initBefore() {
    }

    public void initView() {
    }

    public void initdata() {
    }

    public <E> void onSuccess(int i, @NotNull String str, E e) {
    }

    public void onfail(int i, @Nullable String str) {
    }

    public void reflash() {
    }

    public boolean setHasWL() {
        return false;
    }

    @NotNull
    public String setTag() {
        return null;
    }

    public int setXMLView() {
        return 0;
    }
}