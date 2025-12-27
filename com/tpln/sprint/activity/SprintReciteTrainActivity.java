package com.tpln.sprint.activity;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.exam.listening.main.ListeningMainViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.databinding.SprintReciteTrainActivityLayoutBinding;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0012\u001a\u00020\u0013H\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0013H\u0016J\b\u0010\u0019\u001a\u00020\u0013H\u0016J\b\u0010\u001a\u001a\u00020\u0013H\u0016J\b\u0010\u001b\u001a\u00020\u0013H\u0016J\b\u0010\u001c\u001a\u00020\u0013H\u0014J\u001a\u0010\u001d\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00172\b\u0010\u001f\u001a\u0004\u0018\u00010 H\u0016J\b\u0010!\u001a\u00020\u0013H\u0014J\b\u0010\"\u001a\u00020\u0013H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\n\u001a\u00020\u000b8BX\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000¨\u0006#"}, d2 = {"Lcom/tpln/sprint/activity/SprintReciteTrainActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintReciteTrainActivityLayoutBinding;", "()V", "isActivityVisible", "", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "mainViewModel", "Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "getMainViewModel", "()Lcom/tpln/sprint/viewmodel/SprintMainViewModel;", "mainViewModel$delegate", "Lkotlin/Lazy;", "serverName", "", "backDialogShow", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initArgus", "initData", "initObserve", "initView", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺 背诵训练", path = "/sprint/recitationTraining")
/* compiled from: SprintReciteTrainActivity.kt */
public final class SprintReciteTrainActivity extends UiStateActivity<SprintReciteTrainActivityLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean isActivityVisible;
    @Nullable
    private LexiconProvider lexiconProvider;
    @Nullable
    private final StatisticService mStatisticService;
    @NotNull
    private final Lazy mainViewModel$delegate;
    @NotNull
    private String serverName;

    public static final /* synthetic */ void access$backDialogShow(SprintReciteTrainActivity sprintReciteTrainActivity) {
    }

    private final void backDialogShow() {
    }

    private final ListeningMainViewModel getMainViewModel() {
        return null;
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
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

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    protected void onResume() {
    }
}