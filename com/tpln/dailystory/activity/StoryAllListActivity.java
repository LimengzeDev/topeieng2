package com.tpln.dailystory.activity;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.dailystory.databinding.ActivityStoryAllListBinding;
import com.tpln.dailystory.databinding.ItemStoryAllBinding;
import com.tpln.dailystory.model.StoryInfo;
import com.tpln.dailystory.viewmodel.PageStoryViewModel;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001eH\u0002J\b\u0010\u001f\u001a\u00020\u001eH\u0016J\b\u0010 \u001a\u00020\u001eH\u0016J\b\u0010!\u001a\u00020\u001eH\u0016J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020\u001eH\u0002J\b\u0010%\u001a\u00020\u001eH\u0016J\b\u0010&\u001a\u00020\u001eH\u0002J \u0010'\u001a\u00020\u001e2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001b2\u0006\u0010+\u001a\u00020#H\u0002R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014¨\u0006,"}, d2 = {"Lcom/tpln/dailystory/activity/StoryAllListActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/dailystory/databinding/ActivityStoryAllListBinding;", "Lcom/tpln/dailystory/model/StoryInfo;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/dailystory/databinding/ItemStoryAllBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "viewModel", "Lcom/tpln/dailystory/viewmodel/PageStoryViewModel;", "getViewModel", "()Lcom/tpln/dailystory/viewmodel/PageStoryViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getEmptyText", "", "getLayoutId", "hideStateView", "", "initData", "initObserve", "initView", "isShowEmptyWithNoData", "", "reFlush", "resumeRemoteData", "showNone", "toStoryDetail", "educationOpinionID", "", "i", "read", "dailystory_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "每日故事列表", path = "/daily_stories/story_all_list")
/* compiled from: StoryAllListActivity.kt */
public final class StoryAllListActivity extends PageSourceActivity<ActivityStoryAllListBinding, StoryInfo> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(StoryAllListActivity storyAllListActivity, Result result) {
    }

    public static final /* synthetic */ void access$reFlush(StoryAllListActivity storyAllListActivity) {
    }

    public static final /* synthetic */ void access$toStoryDetail(StoryAllListActivity storyAllListActivity, String str, int i, boolean z) {
    }

    private final BaseRVSimpleAdapter<StoryInfo, ItemStoryAllBinding> getAdapter() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final PageStoryViewModel getViewModel() {
        return null;
    }

    private final void hideStateView() {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m106initObserve$lambda-0(StoryAllListActivity storyAllListActivity, Result result) {
    }

    private final void reFlush() {
    }

    private final void showNone() {
    }

    private final void toStoryDetail(String str, int i, boolean z) {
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

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public int getEmptyText() {
        return 0;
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

    public boolean isShowEmptyWithNoData() {
        return false;
    }

    public void resumeRemoteData() {
    }
}