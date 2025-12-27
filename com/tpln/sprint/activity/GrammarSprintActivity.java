package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.JavascriptInterface;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.databinding.ActivityEnsprintGrammarBinding;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "i冲刺语法冲刺页面", path = "/ensprint/grammar")
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\"B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0002J\n\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0016J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\nH\u0016J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\u001a\u0010\u0019\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\nH\u0016J\b\u0010\u001f\u001a\u00020\u000eH\u0003J\u0010\u0010 \u001a\u00020\n2\b\u0010!\u001a\u0004\u0018\u00010\u0005R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/tpln/sprint/activity/GrammarSprintActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/ActivityEnsprintGrammarBinding;", "()V", "ERROR_URL", "", "TAG", "checkpointId", "gameUrl", "loadUrlSucc", "", "sprintUnit", "", "assignView", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onWindowFocusChanged", "hasFocus", "portraitScreen", "shouldOverrideUrlLoading", "url", "CommonInteraction", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: GrammarSprintActivity.kt */
public final class GrammarSprintActivity extends UiStateActivity<ActivityEnsprintGrammarBinding> {
    @NotNull
    private final String ERROR_URL;
    @NotNull
    private final String TAG;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String checkpointId;
    @NotNull
    private String gameUrl;
    private boolean loadUrlSucc;
    private int sprintUnit;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0004H\u0007J\b\u0010\u0013\u001a\u00020\bH\u0007J\b\u0010\u0014\u001a\u00020\u0015H\u0007J\u0010\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0004H\u0007J\b\u0010\u0018\u001a\u00020\u0015H\u0007R\u0011\u0010\u0003\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\u0007\u001a\u00020\b8G¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000b\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006R\u0011\u0010\u000f\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0006¨\u0006\u0019"}, d2 = {"Lcom/tpln/sprint/activity/GrammarSprintActivity$CommonInteraction;", "", "(Lcom/tpln/sprint/activity/GrammarSprintActivity;)V", "getCheckpointId", "", "getGetCheckpointId", "()Ljava/lang/String;", "getSprintUnit", "", "getGetSprintUnit", "()I", "productPower", "getProductPower", "studentID", "getStudentID", "token", "getToken", "hostToDns", "host", "isSupportHttpDns", "reload", "", "requestWithDns", "jsonStr", "toClose", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: GrammarSprintActivity.kt */
    public final class CommonInteraction {
        final /* synthetic */ GrammarSprintActivity this$0;

        public CommonInteraction(GrammarSprintActivity grammarSprintActivity) {
        }

        public static /* synthetic */ void a(GrammarSprintActivity grammarSprintActivity) {
        }

        /* renamed from: reload$lambda-0 */
        private static final void m504reload$lambda-0(GrammarSprintActivity grammarSprintActivity) {
        }

        @JavascriptInterface
        @NotNull
        public final String getGetCheckpointId() {
            return null;
        }

        @JavascriptInterface
        public final int getGetSprintUnit() {
            return 0;
        }

        @JavascriptInterface
        @NotNull
        public final String getProductPower() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String getStudentID() {
            return null;
        }

        @JavascriptInterface
        @NotNull
        public final String getToken() {
            return null;
        }

        @JavascriptInterface
        @Nullable
        public final String hostToDns(@NotNull String str) {
            return null;
        }

        @JavascriptInterface
        public final int isSupportHttpDns() {
            return 0;
        }

        @JavascriptInterface
        public final void reload() {
        }

        @JavascriptInterface
        public final void requestWithDns(@NotNull String str) {
        }

        @JavascriptInterface
        public final void toClose() {
        }
    }

    public static final /* synthetic */ void access$portraitScreen(GrammarSprintActivity grammarSprintActivity) {
    }

    public static final /* synthetic */ void access$setLoadUrlSucc$p(GrammarSprintActivity grammarSprintActivity, boolean z) {
    }

    private final void assignView() {
    }

    @SuppressLint({"SourceLockedOrientationActivity"})
    private final void portraitScreen() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public void onWindowFocusChanged(boolean z) {
    }

    public final boolean shouldOverrideUrlLoading(@Nullable String str) {
        return false;
    }
}