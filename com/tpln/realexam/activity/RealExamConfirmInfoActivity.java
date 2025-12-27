package com.tpln.realexam.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.realexam.bean.PaperHeading;
import com.tpln.realexam.bean.RealExamBottomInfo;
import com.tpln.realexam.databinding.TpRealexamActivityRealExamConfirmInfoLayoutBinding;
import com.tpln.realexam.databinding.TpRealexamAdapterConfirmListItemLayoutBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\u000f\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010\u0013J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0015H\u0016R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\rX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/tpln/realexam/activity/RealExamConfirmInfoActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/realexam/databinding/TpRealexamActivityRealExamConfirmInfoLayoutBinding;", "()V", "mAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/realexam/bean/PaperHeading;", "Lcom/tpln/realexam/databinding/TpRealexamAdapterConfirmListItemLayoutBinding;", "getMAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mList", "", "paperCheckInfo", "Lcom/tpln/realexam/bean/RealExamBottomInfo;", "getLayoutId", "", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "", "initData", "initObserve", "initView", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "真题确认信息页", path = "/realexam/confirminfo")
/* compiled from: RealExamConfirmInfoActivity.kt */
public final class RealExamConfirmInfoActivity extends StateLessActivity<TpRealexamActivityRealExamConfirmInfoLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mAdapter$delegate;
    @NotNull
    private final List<PaperHeading> mList;
    @Nullable
    private RealExamBottomInfo paperCheckInfo;

    private final BaseRVSimpleAdapter<PaperHeading, TpRealexamAdapterConfirmListItemLayoutBinding> getMAdapter() {
        return null;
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

    @Nullable
    public Integer getStatusColor() {
        return null;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }
}