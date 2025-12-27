package com.tpln.audiovisual.ui.activity;

import android.view.KeyEvent;
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback;
import com.tpln.audiovisual.databinding.ActivityInitationSelectRoleBinding;
import com.tpln.audiovisual.model.AudioVisualGameEntryStepModel;
import com.tpln.audiovisual.model.RoleReadingVo;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.mvvm.activity.StateLessActivity;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u0007H\u0016J\b\u0010\u001a\u001a\u00020\u0018H\u0002J\b\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0014J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00072\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u0010\u0010%\u001a\u00020\u00182\u0006\u0010&\u001a\u00020\u000eH\u0002J\b\u0010'\u001a\u00020\u0018H\u0016J\u0010\u0010(\u001a\u00020\u00182\u0006\u0010)\u001a\u00020*H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX.¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/SelectRoleActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/audiovisual/databinding/ActivityInitationSelectRoleBinding;", "()V", "mAudioSource", "", "mDefaultPageCount", "", "mEntryStepData", "Lcom/tpln/audiovisual/model/AudioVisualGameEntryStepModel;", "mPosition", "mPrePageOrientation", "mRoleList", "Ljava/util/ArrayList;", "Lcom/tpln/audiovisual/model/RoleReadingVo;", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "Lkotlin/Lazy;", "onPageChangeCallback", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "finish", "", "getLayoutId", "hideBottomUIMenu", "initArgus", "initData", "initObserve", "initView", "onDestroy", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "selectRoleAndStart", "roleInfo", "sensorsExposure", "sensorsLeave", "duration", "", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: SelectRoleActivity.kt */
public final class SelectRoleActivity extends StateLessActivity<ActivityInitationSelectRoleBinding> {
    @NotNull
    private String mAudioSource;
    private final int mDefaultPageCount;
    @Nullable
    private AudioVisualGameEntryStepModel mEntryStepData;
    private int mPosition;
    private int mPrePageOrientation;
    private ArrayList<RoleReadingVo> mRoleList;
    @NotNull
    private final Lazy mSmartService$delegate;
    @Nullable
    private OnPageChangeCallback onPageChangeCallback;

    /* renamed from: access$finish$s-614902055 */
    public static final /* synthetic */ void m92access$finish$s-614902055(SelectRoleActivity selectRoleActivity) {
    }

    public static final /* synthetic */ void access$selectRoleAndStart(SelectRoleActivity selectRoleActivity, RoleReadingVo roleReadingVo) {
    }

    public static final /* synthetic */ void access$setMPosition$p(SelectRoleActivity selectRoleActivity, int i) {
    }

    public static final /* synthetic */ void access$setOnPageChangeCallback$p(SelectRoleActivity selectRoleActivity, OnPageChangeCallback onPageChangeCallback) {
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final void hideBottomUIMenu() {
    }

    private final void selectRoleAndStart(RoleReadingVo roleReadingVo) {
    }

    public void finish() {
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

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public void sensorsExposure() {
    }

    public void sensorsLeave(long j) {
    }
}