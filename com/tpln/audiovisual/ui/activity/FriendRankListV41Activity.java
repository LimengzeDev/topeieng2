package com.tpln.audiovisual.ui.activity;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.audiovisual.databinding.ActivityFriendRankListV41Binding;
import com.tpln.audiovisual.databinding.ItemFriendRankV4Binding;
import com.tpln.audiovisual.model.FriendRankListV41Model;
import com.tpln.audiovisual.ui.dialog.TicketDecreasePup;
import com.tpln.audiovisual.ui.dialog.TicketDialog;
import com.tpln.audiovisual.viewmodel.FriendRankPageV4ViewModel;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.mvvm.activity.PageSourceActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import com.tpln.view.dialog.EnCommonTipsDialog;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010,\u001a\u00020-H\u0002J\b\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u000201H\u0016J\u001e\u00102\u001a\u00020-2\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020-06H\u0002J\u001e\u00107\u001a\u00020-2\u0006\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00020-06H\u0002J\u0012\u00108\u001a\u00020\u00062\b\u00109\u001a\u0004\u0018\u00010:H\u0016J\u0012\u0010;\u001a\u00020-2\b\u0010<\u001a\u0004\u0018\u00010=H\u0016J1\u0010>\u001a\u00020-2\u0006\u0010?\u001a\u00020\u001e2\u0006\u0010@\u001a\u00020A2\b\u0010B\u001a\u0004\u0018\u00010A2\b\u0010C\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0002\u0010DJ\b\u0010E\u001a\u00020\u001eH\u0016J\b\u0010F\u001a\u00020-H\u0016J\b\u0010G\u001a\u00020-H\u0016J\b\u0010H\u001a\u00020-H\u0016J\b\u0010I\u001a\u00020\u0006H\u0016J\u0012\u0010J\u001a\u00020-2\b\u0010K\u001a\u0004\u0018\u00010LH\u0014J\b\u0010M\u001a\u00020-H\u0014J\b\u0010N\u001a\u00020-H\u0014J\b\u0010O\u001a\u00020-H\u0016J\b\u0010P\u001a\u00020-H\u0016J\u0010\u0010Q\u001a\u00020-2\u0006\u0010R\u001a\u00020AH\u0016J\u0010\u0010S\u001a\u00020-2\u0006\u00103\u001a\u000204H\u0002J\u0018\u0010T\u001a\u00020-2\u0006\u0010U\u001a\u00020V2\b\u0010B\u001a\u0004\u0018\u00010\bJ\u001e\u0010W\u001a\u00020-2\u0006\u00103\u001a\u0002042\f\u0010X\u001a\b\u0012\u0004\u0012\u00020-06H\u0002J\b\u0010Y\u001a\u00020-H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R'\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00120\u00118BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0017\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u001d\u0010 \u001a\u0004\u0018\u00010!8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b\"\u0010#R\u000e\u0010%\u001a\u00020\u001eX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020(8BX\u0002¢\u0006\f\n\u0004\b+\u0010\u0016\u001a\u0004\b)\u0010*¨\u0006Z"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/FriendRankListV41Activity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/audiovisual/databinding/ActivityFriendRankListV41Binding;", "Lcom/tpln/audiovisual/model/FriendRankListV41Model;", "()V", "isInitOk", "", "mAudioSource", "", "mDecreaseDialogShowing", "getMDecreaseDialogShowing", "()Z", "setMDecreaseDialogShowing", "(Z)V", "mDecreaseTicketDialog", "Lcom/tpln/audiovisual/ui/dialog/TicketDecreasePup;", "mFriendRankResultAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/audiovisual/databinding/ItemFriendRankV4Binding;", "getMFriendRankResultAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mFriendRankResultAdapter$delegate", "Lkotlin/Lazy;", "mIsDeductionAllowed", "mLowVersionDialog", "Lcom/tpln/audiovisual/ui/dialog/TicketDialog;", "mNetChangeDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "mNoTicketDialog", "mPrePageOrientation", "", "mSeasonId", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "mSource", "mStepId", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/FriendRankPageV4ViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/FriendRankPageV4ViewModel;", "mViewModel$delegate", "backToHome", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "checkNet", "context", "Landroid/content/Context;", "listener", "Lkotlin/Function0;", "checkNetAndCanPlay", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "doSomeThing", "t", "", "entryNextStep", "source", "stepId", "", "friendId", "seasonId", "(IJLjava/lang/Long;Ljava/lang/String;)V", "getLayoutId", "initArgus", "initObserve", "initView", "isShowEmptyWithNoData", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "resumeRemoteData", "sensorsExposure", "sensorsLeave", "duration", "showChangeNetDialog", "showDecreaseTicketDialog", "view", "Landroid/view/View;", "showLowVersionDialog", "okClickListener", "showNoTickets", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(path = "/audiovisual/audiovisual_select_friend")
/* compiled from: FriendRankListV41Activity.kt */
public final class FriendRankListV41Activity extends PageSourceActivity<ActivityFriendRankListV41Binding, FriendRankListV41Model> {
    private boolean isInitOk;
    @NotNull
    private String mAudioSource;
    private boolean mDecreaseDialogShowing;
    @Nullable
    private TicketDecreasePup mDecreaseTicketDialog;
    @NotNull
    private final Lazy mFriendRankResultAdapter$delegate;
    private boolean mIsDeductionAllowed;
    @Nullable
    private TicketDialog mLowVersionDialog;
    @Nullable
    private EnCommonTipsDialog mNetChangeDialog;
    @Nullable
    private TicketDialog mNoTicketDialog;
    private int mPrePageOrientation;
    @Nullable
    private String mSeasonId;
    @NotNull
    private final Lazy mSmartService$delegate;
    private int mSource;
    @NotNull
    private String mStepId;
    @NotNull
    private final Lazy mViewModel$delegate;

    public static final /* synthetic */ void access$backToHome(FriendRankListV41Activity friendRankListV41Activity) {
    }

    public static final /* synthetic */ void access$checkNet(FriendRankListV41Activity friendRankListV41Activity, Context context, Function0 function0) {
    }

    public static final /* synthetic */ void access$checkNetAndCanPlay(FriendRankListV41Activity friendRankListV41Activity, Context context, Function0 function0) {
    }

    public static final /* synthetic */ void access$entryNextStep(FriendRankListV41Activity friendRankListV41Activity, int i, long j, Long l, String str) {
    }

    public static final /* synthetic */ void access$showNoTickets(FriendRankListV41Activity friendRankListV41Activity) {
    }

    private final void backToHome() {
    }

    private final void checkNet(Context context, Function0<Unit> function0) {
    }

    private final void checkNetAndCanPlay(Context context, Function0<Unit> function0) {
    }

    private final void entryNextStep(int i, long j, Long l, String str) {
    }

    private final BaseRVSimpleAdapter<FriendRankListV41Model, ItemFriendRankV4Binding> getMFriendRankResultAdapter() {
        return null;
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final FriendRankPageV4ViewModel getMViewModel() {
        return null;
    }

    private final void showChangeNetDialog(Context context) {
    }

    private final void showLowVersionDialog(Context context, Function0<Unit> function0) {
    }

    private final void showNoTickets() {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    @NotNull
    public XRecyclerView bindXRecyclerView() {
        return null;
    }

    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    public void doSomeThing(@Nullable Object obj) {
    }

    public int getLayoutId() {
        return 0;
    }

    public final boolean getMDecreaseDialogShowing() {
        return false;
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

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public void resumeRemoteData() {
    }

    public void sensorsExposure() {
    }

    public void sensorsLeave(long j) {
    }

    public final void setMDecreaseDialogShowing(boolean z) {
    }

    public final void showDecreaseTicketDialog(@NotNull View view, @Nullable String str) {
    }
}