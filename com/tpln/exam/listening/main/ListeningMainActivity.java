package com.tpln.exam.listening.main;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.exam.databinding.ActivityMainListeningBinding;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0014H\u0016J\b\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0014J\b\u0010\u0018\u001a\u00020\u0014H\u0014R\u0016\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u0016\u0010\r\u001a\n \u0006*\u0004\u0018\u00010\u000e0\u000eX\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/tpln/exam/listening/main/ListeningMainActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityMainListeningBinding;", "()V", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "kotlin.jvm.PlatformType", "mViewModel", "Lcom/tpln/exam/listening/main/ListeningMainViewModel;", "getMViewModel", "()Lcom/tpln/exam/listening/main/ListeningMainViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "smartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initData", "", "initObserve", "initView", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "听力首页", path = "/exam/listening_main")
/* compiled from: ListeningMainActivity.kt */
public final class ListeningMainActivity extends UiStateActivity<ActivityMainListeningBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private final StatisticService mStatisticService;
    @NotNull
    private final Lazy mViewModel$delegate;
    private final SmartGoHomeService smartService;

    public static /* synthetic */ void a(ListeningMainActivity listeningMainActivity, Result result) {
    }

    public static /* synthetic */ void b(ListeningMainActivity listeningMainActivity, Result result) {
    }

    public static /* synthetic */ void c(ListeningMainActivity listeningMainActivity, Result result) {
    }

    private final ListeningMainViewModel getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m271initObserve$lambda-1(ListeningMainActivity listeningMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m272initObserve$lambda-2(ListeningMainActivity listeningMainActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m273initObserve$lambda-3(ListeningMainActivity listeningMainActivity, Result result) {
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