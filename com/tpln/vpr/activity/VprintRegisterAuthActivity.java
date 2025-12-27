package com.tpln.vpr.activity;

import android.content.Intent;
import android.os.Handler;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.xsengine.databinding.VprintActivityRegisterBinding;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(path = "/Vprint/RegisterAuthActivity")
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001+B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020!H\u0016J\b\u0010#\u001a\u00020!H\u0016J\"\u0010$\u001a\u00020!2\u0006\u0010%\u001a\u00020\u00052\u0006\u0010&\u001a\u00020\u00052\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010)\u001a\u00020!H\u0014J\b\u0010*\u001a\u00020!H\u0002R\u0014\u0010\u0004\u001a\u00020\u0005XD¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u001a\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u0007\"\u0004\b\n\u0010\u000bR\u001a\u0010\f\u001a\u00020\rX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0017\"\u0004\b\u001c\u0010\u0019¨\u0006,"}, d2 = {"Lcom/tpln/vpr/activity/VprintRegisterAuthActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/xsengine/databinding/VprintActivityRegisterBinding;", "()V", "AUTH_BTN_DELAY", "", "getAUTH_BTN_DELAY", "()I", "countSecond", "getCountSecond", "setCountSecond", "(I)V", "countTimeRunnable", "Ljava/lang/Runnable;", "getCountTimeRunnable", "()Ljava/lang/Runnable;", "setCountTimeRunnable", "(Ljava/lang/Runnable;)V", "handler", "Landroid/os/Handler;", "privacyAgreement", "", "getPrivacyAgreement", "()Ljava/lang/String;", "setPrivacyAgreement", "(Ljava/lang/String;)V", "userAgreement", "getUserAgreement", "setUserAgreement", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "", "initObserve", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onPause", "setSpannableString", "MyClickableSpan", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: VprintRegisterAuthActivity.kt */
public final class VprintRegisterAuthActivity extends UiStateActivity<VprintActivityRegisterBinding> {
    private final int AUTH_BTN_DELAY;
    private int countSecond;
    @NotNull
    private Runnable countTimeRunnable;
    @NotNull
    private Handler handler;
    @Nullable
    private String privacyAgreement;
    @Nullable
    private String userAgreement;

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0010\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u001a\u0010\u0005\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\t¨\u0006\u0011"}, d2 = {"Lcom/tpln/vpr/activity/VprintRegisterAuthActivity$MyClickableSpan;", "Landroid/text/style/ClickableSpan;", "position", "", "(Lcom/tpln/vpr/activity/VprintRegisterAuthActivity;Ljava/lang/String;)V", "positionStr", "getPositionStr", "()Ljava/lang/String;", "setPositionStr", "(Ljava/lang/String;)V", "onClick", "", "widget", "Landroid/view/View;", "updateDrawState", "ds", "Landroid/text/TextPaint;", "xsengine_englishRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: VprintRegisterAuthActivity.kt */
    public final class MyClickableSpan extends ClickableSpan {
        @NotNull
        private String positionStr;
        final /* synthetic */ VprintRegisterAuthActivity this$0;

        public MyClickableSpan(@NotNull VprintRegisterAuthActivity vprintRegisterAuthActivity, String str) {
        }

        @NotNull
        public final String getPositionStr() {
            return null;
        }

        @SensorsDataInstrumented
        public void onClick(@NotNull View view) {
        }

        public final void setPositionStr(@NotNull String str) {
        }

        public void updateDrawState(@NotNull TextPaint textPaint) {
        }
    }

    public static /* synthetic */ void a(VprintRegisterAuthActivity vprintRegisterAuthActivity) {
    }

    /* renamed from: countTimeRunnable$lambda-1 */
    private static final void m668countTimeRunnable$lambda-1(VprintRegisterAuthActivity vprintRegisterAuthActivity) {
    }

    private final void setSpannableString() {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public final int getAUTH_BTN_DELAY() {
        return 0;
    }

    public final int getCountSecond() {
        return 0;
    }

    @NotNull
    public final Runnable getCountTimeRunnable() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final String getPrivacyAgreement() {
        return null;
    }

    @Nullable
    public final String getUserAgreement() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    protected void onPause() {
    }

    public final void setCountSecond(int i) {
    }

    public final void setCountTimeRunnable(@NotNull Runnable runnable) {
    }

    public final void setPrivacyAgreement(@Nullable String str) {
    }

    public final void setUserAgreement(@Nullable String str) {
    }
}