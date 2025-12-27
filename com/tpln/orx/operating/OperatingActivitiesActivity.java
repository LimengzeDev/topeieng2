package com.tpln.orx.operating;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.orx.databinding.ItemOperatingActivitiesListBinding;
import com.tpln.orx.databinding.OrxActivityOperatingActivitiesBinding;
import com.tpln.orx.operating.bean.OperatingActivitiesItem;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u001cH\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010 \u001a\u00020\u0018H\u0016J\b\u0010!\u001a\u00020\u0018H\u0016J\b\u0010\"\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u0018H\u0016J9\u0010$\u001a\u00020\u00182\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010&\u001a\u0004\u0018\u00010\u001c2\b\b\u0002\u0010'\u001a\u00020(2\b\b\u0002\u0010)\u001a\u00020(H\u0002¢\u0006\u0002\u0010*R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011¨\u0006+"}, d2 = {"Lcom/tpln/orx/operating/OperatingActivitiesActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/orx/databinding/OrxActivityOperatingActivitiesBinding;", "Lcom/tpln/orx/operating/bean/OperatingActivitiesItem;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/orx/databinding/ItemOperatingActivitiesListBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "fromType", "", "viewModel", "Lcom/tpln/orx/operating/OperatingViewModel;", "getViewModel", "()Lcom/tpln/orx/operating/OperatingViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "doSomeThing", "", "t", "", "getEmptyImage", "", "getEmptyText", "getLayoutId", "initArgus", "initObserve", "initView", "onBackPressed", "resumeRemoteData", "toH5Page", "url", "activityType", "clearH5Cache", "", "hideH5PageTitle", "(Ljava/lang/String;Ljava/lang/Integer;ZZ)V", "orx_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "运营活动中心列表", path = "/orx/operating/activities_list")
/* compiled from: OperatingActivitiesActivity.kt */
public final class OperatingActivitiesActivity extends PageSourceActivity<OrxActivityOperatingActivitiesBinding, OperatingActivitiesItem> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    @NotNull
    private String fromType;
    @NotNull
    private final Lazy viewModel$delegate;

    private final BaseRVSimpleAdapter<OperatingActivitiesItem, ItemOperatingActivitiesListBinding> getAdapter() {
        return null;
    }

    private final OperatingViewModel getViewModel() {
        return null;
    }

    private final void toH5Page(String str, Integer num, boolean z, boolean z2) {
    }

    static /* synthetic */ void toH5Page$default(OperatingActivitiesActivity operatingActivitiesActivity, String str, Integer num, boolean z, boolean z2, int i, Object obj) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public void doSomeThing(@Nullable Object obj) {
    }

    public int getEmptyImage() {
        return 0;
    }

    public int getEmptyText() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    public void resumeRemoteData() {
    }
}