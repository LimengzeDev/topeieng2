package com.tpln.tpetp.passbook;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.ViewDataBinding;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.utils.HeaderController;
import com.tpln.mvvm.activity.PageSourceBarActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetp.databinding.Etp2ItemCunzheDetailBinding;
import com.tpln.tpetp.databinding.EtpActivityEtp2DetailBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004B\u0005¢\u0006\u0002\u0010\u0005J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0019H\u0016J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0012\u0010\u001f\u001a\u0004\u0018\u00010 2\u0006\u0010\u001d\u001a\u00020!H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0016J\b\u0010#\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020$H\u0016J\b\u0010&\u001a\u00020$H\u0016R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R'\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\t8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u000f\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0011\u0010\u0012¨\u0006'"}, d2 = {"Lcom/tpln/tpetp/passbook/ETP2DetailActivity;", "Lcom/tpln/mvvm/activity/PageSourceBarActivity;", "Lcom/tpln/tpetp/databinding/EtpActivityEtp2DetailBinding;", "Lcom/tpln/tpetp/passbook/Etp2DetailRecordItem;", "Lcom/tpln/core/utils/HeaderController;", "()V", "createTime", "", "mAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/tpetp/databinding/Etp2ItemCunzheDetailBinding;", "getMAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/tpln/tpetp/passbook/ETP2DetailViewModel;", "getViewModel", "()Lcom/tpln/tpetp/passbook/ETP2DetailViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "getEmptyImage", "", "getEmptyText", "getHeaderLayoutBinding", "Landroidx/databinding/ViewDataBinding;", "headerContent", "Landroid/widget/FrameLayout;", "getHeaderView", "Landroid/view/View;", "Landroid/view/ViewGroup;", "getLayoutId", "initArgus", "", "initObserve", "initView", "etp_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "ETP2存折详情", path = "/etp/passbook//etp2_detail")
/* compiled from: ETP2DetailActivity.kt */
public final class ETP2DetailActivity extends PageSourceBarActivity<EtpActivityEtp2DetailBinding, Etp2DetailRecordItem> implements HeaderController {
    @Nullable
    private String createTime;
    @NotNull
    private final Lazy mAdapter$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    private final BaseRVSimpleAdapter<Etp2DetailRecordItem, Etp2ItemCunzheDetailBinding> getMAdapter() {
        return null;
    }

    private final ETP2DetailViewModel getViewModel() {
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

    public int getEmptyImage() {
        return 0;
    }

    public int getEmptyText() {
        return 0;
    }

    @Nullable
    public ViewDataBinding getHeaderLayoutBinding(@NotNull FrameLayout frameLayout) {
        return null;
    }

    @Nullable
    public View getHeaderView(@NotNull ViewGroup viewGroup) {
        return null;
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
}