package com.tpln.audiovisual.ui.activity;

import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.audiovisual.databinding.ActivityTicketListInfoBinding;
import com.tpln.audiovisual.databinding.ItemTicketListBinding;
import com.tpln.audiovisual.databinding.ItemTicketListNewLayout40Binding;
import com.tpln.audiovisual.model.TicketListPModel;
import com.tpln.audiovisual.ui.dialog.TicketDialog;
import com.tpln.audiovisual.viewmodel.TicketPageViewModel;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0002\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\"\u001a\u00020#H\u0016J\b\u0010$\u001a\u00020%H\u0016J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0016J\b\u0010*\u001a\u00020!H\u0016J\b\u0010+\u001a\u00020'H\u0016J\b\u0010,\u001a\u00020'H\u0016J\b\u0010-\u001a\u00020'H\u0016J\b\u0010.\u001a\u00020\nH\u0016J\b\u0010/\u001a\u00020'H\u0014J\b\u00100\u001a\u00020'H\u0016J\u0010\u00101\u001a\u00020'2\u0006\u00102\u001a\u000203H\u0016J\b\u00104\u001a\u00020'H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u000b\u001a\u0004\u0018\u00010\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000eR'\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00130\u00128BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0010\u001a\u0004\b\u0014\u0010\u0015R'\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00180\u00128BX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0010\u001a\u0004\b\u0019\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0010\u001a\u0004\b\u001d\u0010\u001eR\u000e\u0010 \u001a\u00020!X\u000e¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/TicketListActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/audiovisual/databinding/ActivityTicketListInfoBinding;", "Lcom/tpln/audiovisual/model/TicketListPModel;", "()V", "mAudioSource", "", "mChildrenRulesDialog", "Lcom/tpln/audiovisual/ui/dialog/TicketDialog;", "mShow40UI", "", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "Lkotlin/Lazy;", "mTicket40ResultAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/audiovisual/databinding/ItemTicketListNewLayout40Binding;", "getMTicket40ResultAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mTicket40ResultAdapter$delegate", "mTicketResultAdapter", "Lcom/tpln/audiovisual/databinding/ItemTicketListBinding;", "getMTicketResultAdapter", "mTicketResultAdapter$delegate", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/TicketPageViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/TicketPageViewModel;", "mViewModel$delegate", "ticket", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "doSomeThing", "", "t", "", "getLayoutId", "initArgus", "initObserve", "initView", "isShowEmptyWithNoData", "onPause", "sensorsExposure", "sensorsLeave", "duration", "", "showChildrenRules", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "视听券列表页面", path = "/audiovisual/audiovisual_tickets")
/* compiled from: TicketListActivity.kt */
public final class TicketListActivity extends PageSourceActivity<ActivityTicketListInfoBinding, TicketListPModel> {
    @NotNull
    private String mAudioSource;
    @Nullable
    private TicketDialog mChildrenRulesDialog;
    private final boolean mShow40UI;
    @NotNull
    private final Lazy mSmartService$delegate;
    @NotNull
    private final Lazy mTicket40ResultAdapter$delegate;
    @NotNull
    private final Lazy mTicketResultAdapter$delegate;
    @NotNull
    private final Lazy mViewModel$delegate;
    private int ticket;

    public static final /* synthetic */ void access$showChildrenRules(TicketListActivity ticketListActivity) {
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final BaseRVSimpleAdapter<TicketListPModel, ItemTicketListNewLayout40Binding> getMTicket40ResultAdapter() {
        return null;
    }

    private final BaseRVSimpleAdapter<TicketListPModel, ItemTicketListBinding> getMTicketResultAdapter() {
        return null;
    }

    private final TicketPageViewModel getMViewModel() {
        return null;
    }

    private final void showChildrenRules() {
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

    protected void onPause() {
    }

    public void sensorsExposure() {
    }

    public void sensorsLeave(long j) {
    }
}