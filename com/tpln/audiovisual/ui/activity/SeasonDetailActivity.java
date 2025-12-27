package com.tpln.audiovisual.ui.activity;

import android.view.MotionEvent;
import androidx.fragment.app.Fragment;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.audiovisual.databinding.ActivitySeasonDetailBinding;
import com.tpln.audiovisual.ui.adapter.SeasonDetailTitleAdapter;
import com.tpln.audiovisual.ui.adapter.SeasonTabFragmentPagerAdapter;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.mvvm.activity.StateLessActivity;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0012\u0010*\u001a\u00020\u000e2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\fH\u0016J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020/H\u0016J\b\u00101\u001a\u00020/H\u0016J\b\u00102\u001a\u00020/H\u0002J\b\u00103\u001a\u00020/H\u0002J\b\u00104\u001a\u00020/H\u0016J\b\u00105\u001a\u00020/H\u0016J\b\u00106\u001a\u00020/H\u0016J\u0010\u00107\u001a\u00020/2\u0006\u00108\u001a\u000209H\u0016J\b\u0010:\u001a\u00020/H\u0002R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058BX\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u0014X\u000e¢\u0006\u0004\n\u0002\u0010\u0015R\u000e\u0010\u0016\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0017\u001a\u00020\fXD¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u000eX\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u001e\u001a\u0004\u0018\u00010\u001f8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b \u0010!R\u000e\u0010$\u001a\u00020%X.¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X.¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/SeasonDetailActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/audiovisual/databinding/ActivitySeasonDetailBinding;", "()V", "fragmentList", "Ljava/util/ArrayList;", "Landroidx/fragment/app/Fragment;", "getFragmentList", "()Ljava/util/ArrayList;", "mAudioSource", "", "mCurrPageNum", "", "mDecreaseDialogShowing", "", "getMDecreaseDialogShowing", "()Z", "setMDecreaseDialogShowing", "(Z)V", "mInternalStrs", "", "[Ljava/lang/String;", "mIsDeductionAllowed", "mPageSize", "getMPageSize", "()I", "mSeasonId", "mSeasonName", "mSeriesName", "mShow40UI", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "Lkotlin/Lazy;", "mTabFragmentPagerAdapter", "Lcom/tpln/audiovisual/ui/adapter/SeasonTabFragmentPagerAdapter;", "mTitle", "mTotalEpisodes", "titleAdapter", "Lcom/tpln/audiovisual/ui/adapter/SeasonDetailTitleAdapter;", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "getLayoutId", "initArgus", "", "initData", "initObserve", "initRecyclerView", "initTabPager", "initView", "resumeRemoteData", "sensorsExposure", "sensorsLeave", "duration", "", "updatePageAndInternalByEpisode", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视听选集页", path = "/audiovisual/season_detail")
/* compiled from: SeasonDetailActivity.kt */
public final class SeasonDetailActivity extends StateLessActivity<ActivitySeasonDetailBinding> {
    @NotNull
    private String mAudioSource;
    private int mCurrPageNum;
    private boolean mDecreaseDialogShowing;
    @NotNull
    private String[] mInternalStrs;
    private boolean mIsDeductionAllowed;
    private final int mPageSize;
    @NotNull
    private String mSeasonId;
    @NotNull
    private String mSeasonName;
    @NotNull
    private String mSeriesName;
    private final boolean mShow40UI;
    @NotNull
    private final Lazy mSmartService$delegate;
    private SeasonTabFragmentPagerAdapter mTabFragmentPagerAdapter;
    @Nullable
    private String mTitle;
    private int mTotalEpisodes;
    private SeasonDetailTitleAdapter titleAdapter;

    public static final /* synthetic */ void access$setMCurrPageNum$p(SeasonDetailActivity seasonDetailActivity, int i) {
    }

    private final ArrayList<Fragment> getFragmentList() {
        return null;
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final void initRecyclerView() {
    }

    private final void initTabPager() {
    }

    private final void updatePageAndInternalByEpisode() {
    }

    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    public int getLayoutId() {
        return 0;
    }

    public final boolean getMDecreaseDialogShowing() {
        return false;
    }

    public final int getMPageSize() {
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

    public void sensorsExposure() {
    }

    public void sensorsLeave(long j) {
    }

    public final void setMDecreaseDialogShowing(boolean z) {
    }
}