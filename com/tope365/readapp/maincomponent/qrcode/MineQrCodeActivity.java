package com.tope365.readapp.maincomponent.qrcode;

import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.readapp.maincomponent.qrcode.viewmodel.MineQrCodeViewModel;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.refactor.databinding.ActivityMineQrcodeBinding;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0012H\u0016J\b\u0010\u0014\u001a\u00020\u0012H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0005H\u0002R\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8FX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u0019"}, d2 = {"Lcom/tope365/readapp/maincomponent/qrcode/MineQrCodeActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/refactor/databinding/ActivityMineQrcodeBinding;", "()V", "studentHeadUrl", "", "studentName", "viewModel", "Lcom/tope365/readapp/maincomponent/qrcode/viewmodel/MineQrCodeViewModel;", "getViewModel", "()Lcom/tope365/readapp/maincomponent/qrcode/viewmodel/MineQrCodeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "setNavigationBarBgRes", "setTextTitle", "setUIData", "twoCodeUrl", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "我的二维码界面", path = "/mine/two_code")
/* compiled from: MineQrCodeActivity.kt */
public final class MineQrCodeActivity extends UiBarStateActivity<ActivityMineQrcodeBinding> {
    @NotNull
    private final Lazy a;
    @Autowired(name = "student_head_url")
    @Nullable
    @JvmField
    public String studentHeadUrl;
    @Autowired(name = "student_name")
    @Nullable
    @JvmField
    public String studentName;

    private static final void b(MineQrCodeActivity mineQrCodeActivity, Result result) {
    }

    public static /* synthetic */ void c(MineQrCodeActivity mineQrCodeActivity, Result result) {
    }

    private final void d(String str) {
    }

    @NotNull
    public final MineQrCodeViewModel a() {
        return null;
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

    public int setNavigationBarBgRes() {
        return 0;
    }

    public int setTextTitle() {
        return 0;
    }
}