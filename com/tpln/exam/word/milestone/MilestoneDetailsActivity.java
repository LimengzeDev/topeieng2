package com.tpln.exam.word.milestone;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.exam.databinding.ActivityMilestoneDetailsBinding;
import com.tpln.exam.word.adapter.MilestoneWordItemAdapter;
import com.tpln.exam.word.bean.MilestoneDetails;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\n\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\b\u0010\u0019\u001a\u00020\u000eH\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0014J\b\u0010 \u001a\u00020\u001bH\u0002J\u0010\u0010!\u001a\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\fH\u0002J\u0010\u0010\"\u001a\u00020\u001b2\u0006\u0010#\u001a\u00020\u000eH\u0002J\b\u0010$\u001a\u00020\u001bH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0016X\u000e¢\u0006\u0002\n\u0000¨\u0006%"}, d2 = {"Lcom/tpln/exam/word/milestone/MilestoneDetailsActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityMilestoneDetailsBinding;", "()V", "isFromEnSprint", "", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "milestoneDetails0", "Lcom/tpln/exam/word/bean/MilestoneDetails;", "milestoneDetails1", "readDay", "", "selectWordType", "", "viewModel", "Lcom/tpln/exam/word/milestone/MilestoneViewModel;", "getViewModel", "()Lcom/tpln/exam/word/milestone/MilestoneViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "wordsLeftAdapter", "Lcom/tpln/exam/word/adapter/MilestoneWordItemAdapter;", "wordsRightAdapter", "bindVm", "getLayoutId", "initData", "", "initObserve", "initView", "onBackPressed", "onDestroy", "showListData", "showTitleBarName", "updateSelectWordType", "type", "updateTitleBar", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i突破单词里程碑详情页", path = "/exam/milestone_details")
/* compiled from: MilestoneDetailsActivity.kt */
public final class MilestoneDetailsActivity extends UiStateActivity<ActivityMilestoneDetailsBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean isFromEnSprint;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;
    @Nullable
    private MilestoneDetails milestoneDetails0;
    @Nullable
    private MilestoneDetails milestoneDetails1;
    private long readDay;
    private int selectWordType;
    @NotNull
    private final Lazy viewModel$delegate;
    @Nullable
    private MilestoneWordItemAdapter wordsLeftAdapter;
    @Nullable
    private MilestoneWordItemAdapter wordsRightAdapter;

    public static final /* synthetic */ void access$updateSelectWordType(MilestoneDetailsActivity milestoneDetailsActivity, int i) {
    }

    public static final /* synthetic */ void access$updateTitleBar(MilestoneDetailsActivity milestoneDetailsActivity) {
    }

    public static /* synthetic */ void c(MilestoneDetailsActivity milestoneDetailsActivity) {
    }

    public static /* synthetic */ void d(MilestoneDetailsActivity milestoneDetailsActivity, List list) {
    }

    private final MilestoneViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m320initObserve$lambda-7(MilestoneDetailsActivity milestoneDetailsActivity, List list) {
    }

    /* renamed from: initView$lambda-3$lambda-1 */
    private static final boolean m321initView$lambda-3$lambda-1(ActivityMilestoneDetailsBinding activityMilestoneDetailsBinding, View view, MotionEvent motionEvent) {
        return false;
    }

    /* renamed from: initView$lambda-3$lambda-2 */
    private static final boolean m322initView$lambda-3$lambda-2(ActivityMilestoneDetailsBinding activityMilestoneDetailsBinding, View view, MotionEvent motionEvent) {
        return false;
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-9 */
    private static final void m323mOnGlobalLayoutListener$lambda-9(MilestoneDetailsActivity milestoneDetailsActivity) {
    }

    private final void showListData() {
    }

    private final void showTitleBarName(long j) {
    }

    private final void updateSelectWordType(int i) {
    }

    private final void updateTitleBar() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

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

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }
}