package com.tpln.exam.listening.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.exam.databinding.ActivityListeningLoadingBinding;
import com.tpln.exam.listening.main.ListeningMainViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\f\u001a\u00020\u0005H\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u000fH\u0016J\b\u0010\u0011\u001a\u00020\u000fH\u0016J\b\u0010\u0012\u001a\u00020\u000fH\u0016J\b\u0010\u0013\u001a\u00020\u000fH\u0014J\b\u0010\u0014\u001a\u00020\u000fH\u0014R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, d2 = {"Lcom/tpln/exam/listening/activity/SprintLoadingListeningActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityListeningLoadingBinding;", "()V", "mainViewModel", "Lcom/tpln/exam/listening/main/ListeningMainViewModel;", "getMainViewModel", "()Lcom/tpln/exam/listening/main/ListeningMainViewModel;", "mainViewModel$delegate", "Lkotlin/Lazy;", "unit", "", "bindVm", "getLayoutId", "initArgus", "", "initData", "initObserve", "initView", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i突破听力加载页", path = "/exam/listening_Training_Loading")
/* compiled from: SprintLoadingListeningActivity.kt */
public final class SprintLoadingListeningActivity extends UiStateActivity<ActivityListeningLoadingBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mainViewModel$delegate;
    private int unit;

    public static /* synthetic */ void a(SprintLoadingListeningActivity sprintLoadingListeningActivity, Result result) {
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m270initObserve$lambda-0(SprintLoadingListeningActivity sprintLoadingListeningActivity, Result result) {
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

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }
}