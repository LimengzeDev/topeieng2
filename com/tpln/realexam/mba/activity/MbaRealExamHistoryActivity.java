package com.tpln.realexam.mba.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.realexam.bean.HistoryMainBean;
import com.tpln.realexam.databinding.TpRealexamMbaActivityRealexamHistoryBinding;
import com.tpln.realexam.mba.adapter.MbaRealExamHistoryPagerAdapter;
import com.tpln.realexam.mba.fragment.history.MbaRealExamHistoryFragment;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "MBA历史记录", path = "/mbarealexam/history")
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0019B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\r\u001a\u00020\u000eH\u0002J\u0010\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0011\u001a\u00020\u0005H\u0016J\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0002J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\b\u0010\u0016\u001a\u00020\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u0005H\u0002J\b\u0010\u0018\u001a\u00020\u000eH\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamHistoryActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/realexam/databinding/TpRealexamMbaActivityRealexamHistoryBinding;", "()V", "centerPositon", "", "fragments", "", "Lcom/tpln/realexam/mba/fragment/history/MbaRealExamHistoryFragment;", "historyAdapter", "Lcom/tpln/realexam/mba/adapter/MbaRealExamHistoryPagerAdapter;", "mainBean", "Lcom/tpln/realexam/bean/HistoryMainBean;", "addChildFragment", "", "centerContainerStateChange", "position", "getLayoutId", "initAdapter", "initData", "initListener", "initObserve", "initView", "loadNewData", "onRestart", "Companion", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MbaRealExamHistoryActivity.kt */
public final class MbaRealExamHistoryActivity extends StateLessActivity<TpRealexamMbaActivityRealexamHistoryBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    public static final int POSITION_LEFT = 0;
    public static final int POSITION_RIGHT = 1;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int centerPositon;
    @NotNull
    private List<MbaRealExamHistoryFragment> fragments;
    @Nullable
    private MbaRealExamHistoryPagerAdapter historyAdapter;
    @NotNull
    private HistoryMainBean mainBean;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamHistoryActivity$Companion;", "", "()V", "POSITION_LEFT", "", "POSITION_RIGHT", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: MbaRealExamHistoryActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final /* synthetic */ void access$centerContainerStateChange(MbaRealExamHistoryActivity mbaRealExamHistoryActivity, int i) {
    }

    public static final /* synthetic */ void access$loadNewData(MbaRealExamHistoryActivity mbaRealExamHistoryActivity, int i) {
    }

    public static final /* synthetic */ void access$setCenterPositon$p(MbaRealExamHistoryActivity mbaRealExamHistoryActivity, int i) {
    }

    private final void addChildFragment() {
    }

    private final void centerContainerStateChange(int i) {
    }

    private final void initAdapter() {
    }

    private final void initListener() {
    }

    private final void loadNewData(int i) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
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

    protected void onRestart() {
    }
}