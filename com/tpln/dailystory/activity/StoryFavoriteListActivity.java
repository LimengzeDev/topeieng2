package com.tpln.dailystory.activity;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.dailystory.databinding.ActivityStoryFavoriteListBinding;
import com.tpln.dailystory.databinding.ItemStoryFavoriteBinding;
import com.tpln.dailystory.model.StoryInfo;
import com.tpln.dailystory.viewmodel.PageStoryFavoriteViewModel;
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

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0014H\u0016J\b\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020 H\u0016J\b\u0010\"\u001a\u00020 H\u0016J\b\u0010#\u001a\u00020 H\u0016J\b\u0010$\u001a\u00020 H\u0016J\u0010\u0010%\u001a\u00020 2\u0006\u0010&\u001a\u00020\u0003H\u0002J\u0016\u0010'\u001a\u00020 2\u0006\u0010(\u001a\u00020\u00032\u0006\u0010)\u001a\u00020\u0014J\b\u0010*\u001a\u00020 H\u0002R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0014XD¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u000b\u001a\u0004\b\u0017\u0010\u0018¨\u0006+"}, d2 = {"Lcom/tpln/dailystory/activity/StoryFavoriteListActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/dailystory/databinding/ActivityStoryFavoriteListBinding;", "Lcom/tpln/dailystory/model/StoryInfo;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/dailystory/databinding/ItemStoryFavoriteBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "isFromAll", "", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "pageSize", "", "viewModel", "Lcom/tpln/dailystory/viewmodel/PageStoryFavoriteViewModel;", "getViewModel", "()Lcom/tpln/dailystory/viewmodel/PageStoryFavoriteViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getLayoutId", "hideStateView", "", "initArgus", "initData", "initObserve", "initView", "itemClick", "item", "removeItem", "items", "position", "showNone", "dailystory_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "每日故事收藏列表", path = "/daily_stories/story_favorite_list")
/* compiled from: StoryFavoriteListActivity.kt */
public final class StoryFavoriteListActivity extends PageSourceActivity<ActivityStoryFavoriteListBinding, StoryInfo> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    private boolean isFromAll;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    private final int pageSize;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(StoryFavoriteListActivity storyFavoriteListActivity, Result result) {
    }

    public static final /* synthetic */ void access$itemClick(StoryFavoriteListActivity storyFavoriteListActivity, StoryInfo storyInfo) {
    }

    public static /* synthetic */ void b(StoryFavoriteListActivity storyFavoriteListActivity, Result result) {
    }

    private final BaseRVSimpleAdapter<StoryInfo, ItemStoryFavoriteBinding> getAdapter() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final PageStoryFavoriteViewModel getViewModel() {
        return null;
    }

    private final void hideStateView() {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m107initObserve$lambda-0(StoryFavoriteListActivity storyFavoriteListActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m108initObserve$lambda-1(StoryFavoriteListActivity storyFavoriteListActivity, Result result) {
    }

    private final void itemClick(StoryInfo storyInfo) {
    }

    private final void showNone() {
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

    public final void removeItem(@NotNull StoryInfo storyInfo, int i) {
    }
}