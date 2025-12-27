package com.tpln.authentication.ui;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.authentication.bean.AuthBean;
import com.tpln.authentication.databinding.ActivityAuthenticationBinding;
import com.tpln.authentication.viewmodel.AuthViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0010H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\u0010\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u001c"}, d2 = {"Lcom/tpln/authentication/ui/AuthStartActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/authentication/databinding/ActivityAuthenticationBinding;", "()V", "id", "", "name", "viewModel", "Lcom/tpln/authentication/viewmodel/AuthViewModel;", "getViewModel", "()Lcom/tpln/authentication/viewmodel/AuthViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "doAuth", "", "getLayoutId", "", "initData", "initObserve", "initView", "openCloudFaceService", "authBean", "Lcom/tpln/authentication/bean/AuthBean;", "toResultActivity", "isSuccess", "", "authentication_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "人脸识别页面", path = "/face/facecheck")
/* compiled from: AuthStartActivity.kt */
public final class AuthStartActivity extends UiStateActivity<ActivityAuthenticationBinding> {
    @NotNull
    private String id;
    @NotNull
    private String name;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(AuthStartActivity authStartActivity, Result result) {
    }

    public static final /* synthetic */ void access$doAuth(AuthStartActivity authStartActivity) {
    }

    public static final /* synthetic */ void access$toResultActivity(AuthStartActivity authStartActivity, boolean z) {
    }

    public static /* synthetic */ void b(AuthStartActivity authStartActivity, Result result) {
    }

    private final void doAuth() {
    }

    private final AuthViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m95initObserve$lambda-1(AuthStartActivity authStartActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m96initObserve$lambda-2(AuthStartActivity authStartActivity, Result result) {
    }

    private final void openCloudFaceService(AuthBean authBean) {
    }

    private final void toResultActivity(boolean z) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }
}