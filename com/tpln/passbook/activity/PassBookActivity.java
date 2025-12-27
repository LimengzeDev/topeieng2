package com.tpln.passbook.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.passbook.databinding.ActivityPersonalPassbookBinding;
import com.tpln.passbook.net.bean.PersonalTitleBean;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006H\u0002J\b\u0010\u0010\u001a\u00020\u000eH\u0002J\b\u0010\u0011\u001a\u00020\u0006H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0016J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0002J\b\u0010\u0016\u001a\u00020\u000eH\u0002J\b\u0010\u0017\u001a\u00020\u000eH\u0016J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0002J\b\u0010\u001a\u001a\u00020\u000eH\u0002J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u0006H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/tpln/passbook/activity/PassBookActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/passbook/databinding/ActivityPersonalPassbookBinding;", "()V", "fragments", "", "", "isFirst", "", "isShowCollect", "mCurrentPosition", "mTitleBtnList", "Lcom/tpln/passbook/net/bean/PersonalTitleBean;", "clickISprintOrSchool", "", "titleTypeId", "collectSensor", "getLayoutId", "initArgus", "initData", "initObserve", "initRecyclerView", "initTabPager", "initView", "resumeRemoteData", "setClickEvent", "showExclusiveUI", "updateTitleBtnStatus", "position", "updateUIAfterChangeTab", "uploadSensors", "passbook_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "存折列表", path = "/passbook/day_and_month")
/* compiled from: PassBookActivity.kt */
public final class PassBookActivity extends StateLessActivity<ActivityPersonalPassbookBinding> {
    @NotNull
    private List<Integer> fragments;
    private boolean isFirst;
    private boolean isShowCollect;
    private int mCurrentPosition;
    @NotNull
    private final List<PersonalTitleBean> mTitleBtnList;

    public static final /* synthetic */ void access$setFirst$p(PassBookActivity passBookActivity, boolean z) {
    }

    public static final /* synthetic */ void access$updateUIAfterChangeTab(PassBookActivity passBookActivity, int i) {
    }

    public static final /* synthetic */ void access$uploadSensors(PassBookActivity passBookActivity, int i) {
    }

    private final void clickISprintOrSchool(int i) {
    }

    private final void collectSensor() {
    }

    private final void initRecyclerView() {
    }

    private final void initTabPager() {
    }

    private final void setClickEvent() {
    }

    private final void showExclusiveUI() {
    }

    private final void updateTitleBtnStatus(int i) {
    }

    private final void updateUIAfterChangeTab(int i) {
    }

    private final void uploadSensors(int i) {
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

    public void resumeRemoteData() {
    }
}