package com.tpln.module.personal.wisdom;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.module.personal.wisdom.entry.RewardItem;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.network.entity.Result;
import com.tpln.refactor.databinding.ActivityPersonalWisdomBallDetailBinding;
import com.tpln.refactor.databinding.ItemWisdomDetailListBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u001bH\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0016R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u000e\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u000b\u001a\u0004\b\u0015\u0010\u0016¨\u0006 "}, d2 = {"Lcom/tpln/module/personal/wisdom/PersonalWisdomBallActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/refactor/databinding/ActivityPersonalWisdomBallDetailBinding;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/module/personal/wisdom/entry/RewardItem;", "Lcom/tpln/refactor/databinding/ItemWisdomDetailListBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getMLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "mLayoutManager$delegate", "mWisdomBallNum", "", "viewModel", "Lcom/tpln/module/personal/wisdom/RewardViewModel;", "getViewModel", "()Lcom/tpln/module/personal/wisdom/RewardViewModel;", "viewModel$delegate", "getLayoutId", "", "gotoWisdomBallList", "", "initArgus", "initData", "initObserve", "initView", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "智慧球详情", path = "/mainmoudlehome/personalWisdomdetail")
/* compiled from: PersonalWisdomBallActivity.kt */
public final class PersonalWisdomBallActivity extends StateLessActivity<ActivityPersonalWisdomBallDetailBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy adapter$delegate;
    @NotNull
    private final Lazy mLayoutManager$delegate;
    @NotNull
    private String mWisdomBallNum;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(PersonalWisdomBallActivity personalWisdomBallActivity, Result result) {
    }

    public static final /* synthetic */ void access$gotoWisdomBallList(PersonalWisdomBallActivity personalWisdomBallActivity) {
    }

    private final BaseRVSimpleAdapter<RewardItem, ItemWisdomDetailListBinding> getAdapter() {
        return null;
    }

    private final LinearLayoutManager getMLayoutManager() {
        return null;
    }

    private final RewardViewModel getViewModel() {
        return null;
    }

    private final void gotoWisdomBallList() {
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m421initObserve$lambda-2(PersonalWisdomBallActivity personalWisdomBallActivity, Result result) {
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

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }
}