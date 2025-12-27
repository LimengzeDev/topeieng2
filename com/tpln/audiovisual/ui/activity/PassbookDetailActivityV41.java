package com.tpln.audiovisual.ui.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.audiovisual.databinding.ActivityPassbookDetailV4Binding;
import com.tpln.audiovisual.databinding.ItemPassbookDetailV41Binding;
import com.tpln.audiovisual.model.passbook.PassbookDetailV41;
import com.tpln.audiovisual.viewmodel.passbook.PassbookViewModel;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020\u0019H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0019H\u0016J\b\u0010$\u001a\u00020\u0019H\u0002J\b\u0010%\u001a\u00020\u0019H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/PassbookDetailActivityV41;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/audiovisual/databinding/ActivityPassbookDetailV4Binding;", "Lcom/tpln/audiovisual/model/passbook/PassbookDetailV41;", "()V", "createTime", "", "mAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/audiovisual/databinding/ItemPassbookDetailV41Binding;", "getMAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/passbook/PassbookViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/passbook/PassbookViewModel;", "mViewModel$delegate", "newcreateTime", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "doSomeThing", "", "t", "", "getLayoutId", "", "initArgus", "initObserve", "initView", "isShowEmptyWithNoData", "", "resumeRemoteData", "showErr", "showNoData", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(path = "/audiovisual/passbook_detail")
/* compiled from: PassbookDetailActivityV41.kt */
public final class PassbookDetailActivityV41 extends PageSourceActivity<ActivityPassbookDetailV4Binding, PassbookDetailV41> {
    @Nullable
    private String createTime;
    @NotNull
    private final Lazy mAdapter$delegate;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private String newcreateTime;

    private final BaseRVSimpleAdapter<PassbookDetailV41, ItemPassbookDetailV41Binding> getMAdapter() {
        return null;
    }

    private final PassbookViewModel getMViewModel() {
        return null;
    }

    private final void showErr() {
    }

    private final void showNoData() {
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

    public void resumeRemoteData() {
    }
}