package com.tpln.tpetp.activity;

import android.view.View;
import android.widget.Button;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.tpetp.bean.ETPFriendData;
import com.tpln.tpetp.databinding.EtpActivityFriendListNewBinding;
import com.tpln.tpetp.databinding.EtpItemSelectBinding;
import com.tpln.tpetp.provider.EtpProvider;
import com.tpln.tpetp.view.ETPTicketGetPup;
import com.tpln.tpetp.viewmodel.EtpFriendViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\n\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020)H\u0016J\u0018\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00032\u0006\u0010-\u001a\u00020.H\u0002J\u0016\u0010/\u001a\u00020+2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000301H\u0002J\u0016\u00102\u001a\u00020+2\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u000301H\u0002J\b\u00103\u001a\u00020\u000fH\u0016J\b\u00104\u001a\u00020+H\u0002J\b\u00105\u001a\u00020+H\u0016J\b\u00106\u001a\u00020+H\u0016J\b\u00107\u001a\u00020+H\u0016J\b\u00108\u001a\u00020+H\u0016J\b\u00109\u001a\u00020+H\u0002J\u0006\u0010:\u001a\u00020+R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R'\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\b8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X.¢\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u00020\u0013X.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u000e\u0010\u001e\u001a\u00020\u0011X.¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0011X.¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0011X.¢\u0006\u0002\n\u0000R\u001b\u0010!\u001a\u00020\"8BX\u0002¢\u0006\f\n\u0004\b%\u0010\r\u001a\u0004\b#\u0010$¨\u0006;"}, d2 = {"Lcom/tpln/tpetp/activity/ETPFriendListNewActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/tpetp/databinding/EtpActivityFriendListNewBinding;", "Lcom/tpln/tpetp/bean/ETPFriendData;", "()V", "aChild", "", "adapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/tpetp/databinding/EtpItemSelectBinding;", "getAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "adapter$delegate", "Lkotlin/Lazy;", "curTicket", "", "pictureId", "", "provider", "Lcom/tpln/tpetp/provider/EtpProvider;", "getProvider", "()Lcom/tpln/tpetp/provider/EtpProvider;", "setProvider", "(Lcom/tpln/tpetp/provider/EtpProvider;)V", "pup", "Lcom/tpln/tpetp/view/ETPTicketGetPup;", "getPup", "()Lcom/tpln/tpetp/view/ETPTicketGetPup;", "setPup", "(Lcom/tpln/tpetp/view/ETPTicketGetPup;)V", "serverId", "serverUrl", "strTicket", "viewModel", "Lcom/tpln/tpetp/viewmodel/EtpFriendViewModel;", "getViewModel", "()Lcom/tpln/tpetp/viewmodel/EtpFriendViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "clickChallengeBtn", "", "t", "it", "Landroid/widget/Button;", "doMore", "list", "", "doStart", "getLayoutId", "increaseIndex", "initArgus", "initData", "initObserve", "initView", "setEmptyView", "showToRead", "etp_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "选择好友页面", path = "/etp/friend/list")
/* compiled from: ETPFriendListNewActivity.kt */
public final class ETPFriendListNewActivity extends PageSourceActivity<EtpActivityFriendListNewBinding, ETPFriendData> {
    private boolean aChild;
    @NotNull
    private final Lazy adapter$delegate;
    private int curTicket;
    private String pictureId;
    public EtpProvider provider;
    @Nullable
    private ETPTicketGetPup pup;
    private String serverId;
    private String serverUrl;
    private String strTicket;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(View view) {
    }

    public static final /* synthetic */ void access$clickChallengeBtn(ETPFriendListNewActivity eTPFriendListNewActivity, ETPFriendData eTPFriendData, Button button) {
    }

    public static final /* synthetic */ void access$doMore(ETPFriendListNewActivity eTPFriendListNewActivity, List list) {
    }

    public static final /* synthetic */ void access$doStart(ETPFriendListNewActivity eTPFriendListNewActivity, List list) {
    }

    public static final /* synthetic */ void access$setCurTicket$p(ETPFriendListNewActivity eTPFriendListNewActivity, int i) {
    }

    public static final /* synthetic */ void access$setEmptyView(ETPFriendListNewActivity eTPFriendListNewActivity) {
    }

    public static final /* synthetic */ void access$setStrTicket$p(ETPFriendListNewActivity eTPFriendListNewActivity, String str) {
    }

    public static final /* synthetic */ void access$showError$s1132607705(ETPFriendListNewActivity eTPFriendListNewActivity, long j, String str) {
    }

    public static final /* synthetic */ void access$showLoading$s1132607705(ETPFriendListNewActivity eTPFriendListNewActivity, Integer num, boolean z) {
    }

    public static final /* synthetic */ void access$showSuccess$s1132607705(ETPFriendListNewActivity eTPFriendListNewActivity, Object obj) {
    }

    public static /* synthetic */ void b(ETPFriendListNewActivity eTPFriendListNewActivity, ETPFriendData eTPFriendData) {
    }

    private final void clickChallengeBtn(ETPFriendData eTPFriendData, Button button) {
    }

    /* renamed from: clickChallengeBtn$lambda-2 */
    private static final void m589clickChallengeBtn$lambda-2(ETPFriendListNewActivity eTPFriendListNewActivity, ETPFriendData eTPFriendData) {
    }

    private final void doMore(List<ETPFriendData> list) {
    }

    private final void doStart(List<ETPFriendData> list) {
    }

    private final BaseRVSimpleAdapter<ETPFriendData, EtpItemSelectBinding> getAdapter() {
        return null;
    }

    private final EtpFriendViewModel getViewModel() {
        return null;
    }

    private final void increaseIndex() {
    }

    private final void setEmptyView() {
    }

    @SensorsDataInstrumented
    /* renamed from: setEmptyView$lambda-11$lambda-10 */
    private static final void m590setEmptyView$lambda-11$lambda-10(View view) {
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

    @NotNull
    public final EtpProvider getProvider() {
        return null;
    }

    @Nullable
    public final ETPTicketGetPup getPup() {
        return null;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public final void setProvider(@NotNull EtpProvider etpProvider) {
    }

    public final void setPup(@Nullable ETPTicketGetPup eTPTicketGetPup) {
    }

    public final void showToRead() {
    }
}