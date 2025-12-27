package com.tpln.tpetp.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetp.bean.ETPTicketDetailData;
import com.tpln.tpetp.databinding.EtpActivityTicketBinding;
import com.tpln.tpetp.databinding.EtpItemTicketBinding;
import com.tpln.tpetp.provider.EtpProvider;
import com.tpln.tpetp.view.ETPDialogDescription;
import com.tpln.tpetp.viewmodel.EtpTicketViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eJ\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\u0016\u0010#\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0002J\u0016\u0010&\u001a\u00020\u001c2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020(H\u0016J\b\u0010*\u001a\u00020(H\u0016J\b\u0010+\u001a\u00020\u001cH\u0002J\b\u0010,\u001a\u00020\u001cH\u0016J\b\u0010-\u001a\u00020\u001cH\u0016J\b\u0010.\u001a\u00020\u001cH\u0014R'\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00070\u00068BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0016\u001a\u00020\u00178FX\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u000b\u001a\u0004\b\u0018\u0010\u0019¨\u0006/"}, d2 = {"Lcom/tpln/tpetp/activity/ETPTicketActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/tpetp/databinding/EtpActivityTicketBinding;", "Lcom/tpln/tpetp/bean/ETPTicketDetailData;", "()V", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/tpetp/databinding/EtpItemTicketBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "dialog", "Lcom/tpln/tpetp/view/ETPDialogDescription;", "etpProvider", "Lcom/tpln/tpetp/provider/EtpProvider;", "getEtpProvider", "()Lcom/tpln/tpetp/provider/EtpProvider;", "setEtpProvider", "(Lcom/tpln/tpetp/provider/EtpProvider;)V", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "viewModel", "Lcom/tpln/tpetp/viewmodel/EtpTicketViewModel;", "getViewModel", "()Lcom/tpln/tpetp/viewmodel/EtpTicketViewModel;", "viewModel$delegate", "back", "", "view", "Landroid/view/View;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "doMore", "list", "", "doStart", "getEmptyImage", "", "getEmptyText", "getLayoutId", "increaseIndex", "initObserve", "initView", "onDestroy", "etp_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "ETP入场券流水页面", path = "/etp/ticket")
/* compiled from: ETPTicketActivity.kt */
public final class ETPTicketActivity extends PageSourceActivity<EtpActivityTicketBinding, ETPTicketDetailData> {
    @NotNull
    private final Lazy adapter$delegate;
    @Nullable
    private ETPDialogDescription dialog;
    @Nullable
    private EtpProvider etpProvider;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$doMore(ETPTicketActivity eTPTicketActivity, List list) {
    }

    public static final /* synthetic */ void access$doStart(ETPTicketActivity eTPTicketActivity, List list) {
    }

    public static final /* synthetic */ void access$setDialog$p(ETPTicketActivity eTPTicketActivity, ETPDialogDescription eTPDialogDescription) {
    }

    public static final /* synthetic */ void access$showError$s1132607705(ETPTicketActivity eTPTicketActivity, long j, String str) {
    }

    public static final /* synthetic */ void access$showLoading$s1132607705(ETPTicketActivity eTPTicketActivity, Integer num, boolean z) {
    }

    public static final /* synthetic */ void access$showSuccess$s1132607705(ETPTicketActivity eTPTicketActivity, Object obj) {
    }

    private final void doMore(List<ETPTicketDetailData> list) {
    }

    private final void doStart(List<ETPTicketDetailData> list) {
    }

    private final BaseRVSimpleAdapter<ETPTicketDetailData, EtpItemTicketBinding> getAdapter() {
        return null;
    }

    private final void increaseIndex() {
    }

    public final void back(@Nullable View view) {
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
    public final EtpProvider getEtpProvider() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final EtpTicketViewModel getViewModel() {
        return null;
    }

    public void initObserve() {
    }

    public void initView() {
    }

    protected void onDestroy() {
    }

    public final void setEtpProvider(@Nullable EtpProvider etpProvider) {
    }
}