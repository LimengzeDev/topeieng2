package com.tpln.tpetp.passbook;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetp.databinding.EtpActivityPassbookDetailBinding;
import com.tpln.tpetp.databinding.EtpItemPassbookDetailBinding;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001cH\u0016J\b\u0010\u001e\u001a\u00020\u0018H\u0016J\b\u0010\u001f\u001a\u00020\u0018H\u0016J\b\u0010 \u001a\u00020\u0018H\u0016J\b\u0010!\u001a\u00020\"H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lcom/tpln/tpetp/passbook/ETPPassBookDetailActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/tpetp/databinding/EtpActivityPassbookDetailBinding;", "Lcom/tpln/tpetp/passbook/EtpDetailRecordItem;", "()V", "createTime", "", "mAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/tpetp/databinding/EtpItemPassbookDetailBinding;", "getMAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "viewModel", "Lcom/tpln/tpetp/passbook/ETPPassBookDetailViewModel;", "getViewModel", "()Lcom/tpln/tpetp/passbook/ETPPassBookDetailViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "doSomeThing", "", "t", "", "getEmptyText", "", "getLayoutId", "initArgus", "initObserve", "initView", "isShowEmptyWithNoData", "", "etp_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "ETP存折详情", path = "/etp/etppassbook")
/* compiled from: ETPPassBookDetailActivity.kt */
public final class ETPPassBookDetailActivity extends PageSourceActivity<EtpActivityPassbookDetailBinding, EtpDetailRecordItem> {
    @Nullable
    private String createTime;
    @NotNull
    private final Lazy mAdapter$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    private final BaseRVSimpleAdapter<EtpDetailRecordItem, EtpItemPassbookDetailBinding> getMAdapter() {
        return null;
    }

    private final ETPPassBookDetailViewModel getViewModel() {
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

    public void doSomeThing(@Nullable Object obj) {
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

    public boolean isShowEmptyWithNoData() {
        return false;
    }
}