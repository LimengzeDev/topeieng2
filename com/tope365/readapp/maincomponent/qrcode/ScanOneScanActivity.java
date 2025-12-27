package com.tope365.readapp.maincomponent.qrcode;

import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.google.zxing.Result;
import com.king.zxing.CameraScan;
import com.king.zxing.CameraScan.OnScanResultCallback;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.refactor.databinding.ActivityScanOneScanBinding;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\fH\u0002J\u000f\u0010\u0011\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0002\u0010\u0012J\b\u0010\u0013\u001a\u00020\u0014H\u0002J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0016J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\b\u0010\u0019\u001a\u00020\u0014H\u0014J\b\u0010\u001a\u001a\u00020\u0014H\u0014J\u0012\u0010\u001b\u001a\u00020\u00062\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0002J\b\u0010\u001f\u001a\u00020\u0014H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/tope365/readapp/maincomponent/qrcode/ScanOneScanActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/refactor/databinding/ActivityScanOneScanBinding;", "Lcom/king/zxing/CameraScan$OnScanResultCallback;", "()V", "isInitOk", "", "lastScanResultTime", "", "mCameraScan", "Lcom/king/zxing/CameraScan;", "studentHeadUrl", "", "studentName", "getLayoutId", "", "getMatchStringByCountyCode", "getStatusColor", "()Ljava/lang/Integer;", "initCameraScan", "", "initData", "initObserve", "initView", "isScanFastResult", "onDestroy", "onResume", "onScanResultCallback", "result", "Lcom/google/zxing/Result;", "releaseCamera", "twoCodeInvalid", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "扫一扫二维码的界面", path = "/scan/mine/two_code")
/* compiled from: ScanOneScanActivity.kt */
public final class ScanOneScanActivity extends StateLessActivity<ActivityScanOneScanBinding> implements OnScanResultCallback {
    private boolean a;
    @Nullable
    private CameraScan b;
    private long c;
    @Autowired(name = "student_head_url")
    @Nullable
    @JvmField
    public String studentHeadUrl;
    @Autowired(name = "student_name")
    @Nullable
    @JvmField
    public String studentName;

    private final String c() {
        return null;
    }

    private final void d() {
    }

    private final boolean e() {
        return false;
    }

    private final void f() {
    }

    private final void g() {
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public Integer getStatusColor() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onDestroy() {
    }

    protected void onResume() {
    }

    public boolean onScanResultCallback(@Nullable Result result) {
        return false;
    }

    public /* synthetic */ void onScanResultFailure() {
    }
}