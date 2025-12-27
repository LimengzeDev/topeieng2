package com.tope365.readapp.security.activity;

import android.os.Bundle;
import android.text.TextWatcher;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.PopupWindow;
import androidx.databinding.ViewDataBinding;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.readapp.basecommon.ui.BaseCommonActivity;
import com.readapp.basecommon.widget.SureToSetDialog;
import com.readapp.basecommon.widget.SureToSetDialog.onClickListener;
import com.readapp.basecommonnet.interfaces.OnServerResponseListener2;
import com.readapp.common.mvvm.fragment.LoadFragment;
import com.readapp.common.mvvm.view.TitleModel;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tope365.readapp.security.model.SecurityPatternQuestion;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.refactor.databinding.ActivityBaseBinding;
import com.tpln.refactor.databinding.SecurityActivityLetterPwdBinding;
import com.tpln.refactor.databinding.SecurityTitleBarBinding;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010,\u001a\u00020\u000e2\b\u0010-\u001a\u0004\u0018\u00010\u0004H\u0002J\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020/H\u0002J\u0006\u00101\u001a\u00020/J\u0006\u00102\u001a\u00020/J\b\u00103\u001a\u00020\u000eH\u0002J\b\u00104\u001a\u00020/H\u0016J\u0012\u00105\u001a\u00020/2\b\u00106\u001a\u0004\u0018\u000107H\u0014J\b\u00108\u001a\u00020/H\u0014J\b\u00109\u001a\u00020/H\u0002J3\u0010:\u001a\u0002H;\"\n\b\u0000\u0010;*\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010?2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010@J3\u0010A\u001a\u0002H;\"\n\b\u0000\u0010;*\u0004\u0018\u00010<2\u0006\u0010=\u001a\u00020\u001a2\b\u0010>\u001a\u0004\u0018\u00010\u00042\b\u0010B\u001a\u0004\u0018\u00010\u0013¢\u0006\u0002\u0010CJ\b\u0010D\u001a\u00020\u000eH\u0016J.\u0010E\u001a\u00020/2\b\b\u0002\u0010F\u001a\u00020\u001a2\b\b\u0002\u0010G\u001a\u00020\u001a2\b\b\u0002\u0010H\u001a\u00020\u001a2\b\u0010I\u001a\u0004\u0018\u00010\u0004J.\u0010J\u001a\u00020/2\b\u0010K\u001a\u0004\u0018\u00010\u00042\b\u0010L\u001a\u0004\u0018\u00010\u00042\b\u0010M\u001a\u0004\u0018\u00010\u00042\b\u0010N\u001a\u0004\u0018\u00010OJ\u0010\u0010P\u001a\u00020/2\u0006\u0010Q\u001a\u00020\u001aH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0018\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u0019X\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u0006\u0012\u0002\b\u00030\u001cX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001f\u001a\u0004\u0018\u00010 8FX\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b!\u0010\"R\u0010\u0010%\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/tope365/readapp/security/activity/SecuritySetPwdActivity;", "Lcom/readapp/basecommon/ui/BaseCommonActivity;", "()V", "answer", "", "baseBinding", "Lcom/tpln/refactor/databinding/ActivityBaseBinding;", "getBaseBinding", "()Lcom/tpln/refactor/databinding/ActivityBaseBinding;", "setBaseBinding", "(Lcom/tpln/refactor/databinding/ActivityBaseBinding;)V", "binding", "Lcom/tpln/refactor/databinding/SecurityActivityLetterPwdBinding;", "isFromJump", "", "listPq", "", "Lcom/tope365/readapp/security/model/SecurityPatternQuestion;", "listener", "Landroid/view/View$OnClickListener;", "mLoadFragment", "Lcom/readapp/common/mvvm/fragment/LoadFragment;", "mPopupWindow", "Landroid/widget/PopupWindow;", "mapSelect", "", "", "onServerResponseListener", "Lcom/readapp/basecommonnet/interfaces/OnServerResponseListener2;", "pageType", "passwordKind", "securityProvider", "Lcom/tpln/core/router/provider/SecurityProvider;", "getSecurityProvider", "()Lcom/tpln/core/router/provider/SecurityProvider;", "securityProvider$delegate", "Lkotlin/Lazy;", "selectPatternQuestion", "sureToSetDialog", "Lcom/readapp/basecommon/widget/SureToSetDialog;", "textWatcher", "Landroid/text/TextWatcher;", "titleBarbing", "Lcom/tpln/refactor/databinding/SecurityTitleBarBinding;", "checkPwd", "pwd", "clearPwd", "", "dismissPop", "hideLoadFragment", "init", "isEdit", "onBackPressed", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "savePwd", "setContentView", "T", "Landroidx/databinding/ViewDataBinding;", "resId", "title", "Lcom/readapp/common/mvvm/view/TitleModel;", "(ILcom/readapp/common/mvvm/view/TitleModel;Landroid/view/View$OnClickListener;)Landroidx/databinding/ViewDataBinding;", "setContentViewOnlyLeft", "clickListener", "(ILjava/lang/String;Landroid/view/View$OnClickListener;)Landroidx/databinding/ViewDataBinding;", "setHasWL", "showLoadFragment", "bgRelContentLoad", "mode", "loadType", "progresDesc", "showPop", "msg", "leftDesc", "rightDesc", "onClickListener", "Lcom/readapp/basecommon/widget/SureToSetDialog$onClickListener;", "showQuestionSelector", "width", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "密码设置，密保设置", path = "/security/pwd_set")
/* compiled from: SecuritySetPwdActivity.kt */
public final class SecuritySetPwdActivity extends BaseCommonActivity {
    @Nullable
    private PopupWindow a;
    @Nullable
    private SecurityActivityLetterPwdBinding b;
    @Nullable
    private SecurityTitleBarBinding c;
    @Nullable
    private ActivityBaseBinding d;
    @Nullable
    private List<? extends SecurityPatternQuestion> e;
    @Nullable
    private SecurityPatternQuestion f;
    @NotNull
    private final Map<Integer, SecurityPatternQuestion> g;
    @NotNull
    private final Lazy h;
    private int i;
    private int j;
    @Nullable
    private String k;
    private boolean l;
    @Nullable
    private SureToSetDialog m;
    @Nullable
    private LoadFragment n;
    @NotNull
    private final TextWatcher o;
    @NotNull
    private final OnClickListener p;
    @NotNull
    private final OnServerResponseListener2<?> q;

    public static final /* synthetic */ void i(SecuritySetPwdActivity securitySetPwdActivity, String str) {
    }

    private final boolean isEdit() {
        return false;
    }

    public static final /* synthetic */ void j(SecuritySetPwdActivity securitySetPwdActivity, List list) {
    }

    public static final /* synthetic */ void k(SecuritySetPwdActivity securitySetPwdActivity, SecurityPatternQuestion securityPatternQuestion) {
    }

    private final boolean l(String str) {
        return false;
    }

    private final void m() {
    }

    private final void n() {
    }

    public static /* synthetic */ void o(SecuritySetPwdActivity securitySetPwdActivity, View view) {
    }

    public static /* synthetic */ void p(SecuritySetPwdActivity securitySetPwdActivity) {
    }

    public static /* synthetic */ void q(SecuritySetPwdActivity securitySetPwdActivity, int i, SecurityPatternQuestion securityPatternQuestion) {
    }

    @SensorsDataInstrumented
    private static final void r(SecuritySetPwdActivity securitySetPwdActivity, View view) {
    }

    private final void s() {
    }

    public static /* synthetic */ void u(SecuritySetPwdActivity securitySetPwdActivity, int i, int i2, int i3, String str, int i4, Object obj) {
    }

    private final void w(int i) {
    }

    private static final void x(SecuritySetPwdActivity securitySetPwdActivity, int i, SecurityPatternQuestion securityPatternQuestion) {
    }

    private static final void y(SecuritySetPwdActivity securitySetPwdActivity) {
    }

    @Nullable
    public final SecurityProvider getSecurityProvider() {
        return null;
    }

    /*  JADX ERROR: JadxRuntimeException in pass: BlockProcessor
        jadx.core.utils.exceptions.JadxRuntimeException: Unreachable block: B:2:0x0001
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.modifyBlocksTree(Unknown Source:82)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.processBlocksTree(Unknown Source:19)
        	at jadx.core.dex.visitors.blocksmaker.BlockProcessor.visit(Unknown Source:7)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:9)
        	at jadx.core.dex.visitors.DepthTraversal.visit(Unknown Source:41)
        	at jadx.core.ProcessClass.process(Unknown Source:54)
        	at jadx.core.ProcessClass.processDependencies(Unknown Source:22)
        	at jadx.core.ProcessClass.process(Unknown Source:68)
        	at jadx.api.JadxDecompiler.processClass(Unknown Source:4)
        	at jadx.api.JavaClass.decompile(Unknown Source:19)
        */
    public final void hideLoadFragment() {
        /*
        r1 = this;
        return;	 Catch:{ Exception -> 0x0012 }
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tope365.readapp.security.activity.SecuritySetPwdActivity.hideLoadFragment():void");
    }

    public final void init() {
    }

    public void onBackPressed() {
    }

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onDestroy() {
    }

    public final <T extends ViewDataBinding> T setContentViewOnlyLeft(int i, @Nullable String str, @Nullable OnClickListener onClickListener) {
        return null;
    }

    public boolean setHasWL() {
        return false;
    }

    public final void showLoadFragment(int i, int i2, int i3, @Nullable String str) {
    }

    public final <T extends ViewDataBinding> T t(int i, @Nullable TitleModel titleModel, @Nullable OnClickListener onClickListener) {
        return null;
    }

    public final void v(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable onClickListener onclicklistener) {
    }
}