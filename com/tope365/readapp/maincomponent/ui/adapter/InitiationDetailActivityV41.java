package com.tope365.readapp.maincomponent.ui.adapter;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView.OnScrollListener;
import com.tope365.readapp.maincomponent.model.bean.initiation.InitiationPassbookDetailV41;
import com.tope365.readapp.maincomponent.ui.viewmodel.AudiovisualViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.refactor.databinding.ActivityInitiationDetailV4Binding;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0007H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0002J\b\u0010&\u001a\u00020\"H\u0002J\u0016\u0010'\u001a\u00020\"2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0002J\b\u0010+\u001a\u00020\"H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0013\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0018\u001a\u00020\u00198BX\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001a\u0010\u001bR\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000¨\u0006,"}, d2 = {"Lcom/tope365/readapp/maincomponent/ui/adapter/InitiationDetailActivityV41;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityInitiationDetailV4Binding;", "()V", "createTime", "", "lastVisibleItem", "", "linearLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "getLinearLayoutManager", "()Landroidx/recyclerview/widget/LinearLayoutManager;", "linearLayoutManager$delegate", "Lkotlin/Lazy;", "mAdapter", "Lcom/tope365/readapp/maincomponent/ui/adapter/InitiationPassbookDetailAdapterV41;", "getMAdapter", "()Lcom/tope365/readapp/maincomponent/ui/adapter/InitiationPassbookDetailAdapterV41;", "mAdapter$delegate", "mCurrentPage", "mHasMoreData", "", "mOnScrollListener", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "mViewModel", "Lcom/tope365/readapp/maincomponent/ui/viewmodel/AudiovisualViewModel;", "getMViewModel", "()Lcom/tope365/readapp/maincomponent/ui/viewmodel/AudiovisualViewModel;", "mViewModel$delegate", "newcreateTime", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "", "initObserve", "initView", "loadPage", "showErr", "showList", "list", "", "Lcom/tope365/readapp/maincomponent/model/bean/initiation/InitiationPassbookDetailV41;", "showNoData", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: InitiationDetailActivityV41.kt */
public final class InitiationDetailActivityV41 extends UiStateActivity<ActivityInitiationDetailV4Binding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String createTime;
    private int lastVisibleItem;
    @NotNull
    private final Lazy linearLayoutManager$delegate;
    @NotNull
    private final Lazy mAdapter$delegate;
    private int mCurrentPage;
    private boolean mHasMoreData;
    @NotNull
    private final OnScrollListener mOnScrollListener;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private String newcreateTime;

    public static /* synthetic */ void a(InitiationDetailActivityV41 initiationDetailActivityV41, Result result) {
    }

    public static final /* synthetic */ void access$loadPage(InitiationDetailActivityV41 initiationDetailActivityV41) {
    }

    public static final /* synthetic */ void access$setLastVisibleItem$p(InitiationDetailActivityV41 initiationDetailActivityV41, int i) {
    }

    private final LinearLayoutManager getLinearLayoutManager() {
        return null;
    }

    private final InitiationPassbookDetailAdapterV41 getMAdapter() {
        return null;
    }

    private final AudiovisualViewModel getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m55initObserve$lambda-2(InitiationDetailActivityV41 initiationDetailActivityV41, Result result) {
    }

    private final void loadPage() {
    }

    private final void showErr() {
    }

    private final void showList(List<InitiationPassbookDetailV41> list) {
    }

    private final void showNoData() {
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
}