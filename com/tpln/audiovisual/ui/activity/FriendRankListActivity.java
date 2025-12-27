package com.tpln.audiovisual.ui.activity;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import com.tpln.audiovisual.databinding.ActivityFriendRankListBinding;
import com.tpln.audiovisual.databinding.ItemFriendRankBinding;
import com.tpln.audiovisual.model.FriendRankListModel;
import com.tpln.audiovisual.ui.dialog.TicketDecreasePup;
import com.tpln.audiovisual.ui.dialog.TicketDialog;
import com.tpln.audiovisual.viewmodel.FriendRankPageViewModel;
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

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\f\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010+\u001a\u00020,H\u0016J\b\u0010-\u001a\u00020.H\u0016J\u001e\u0010/\u001a\u0002002\u0006\u00101\u001a\u0002022\f\u00103\u001a\b\u0012\u0004\u0012\u00020004H\u0002J\u001e\u00105\u001a\u0002002\u0006\u00101\u001a\u0002022\f\u00103\u001a\b\u0012\u0004\u0012\u00020004H\u0002J\u0012\u00106\u001a\u00020\b2\b\u00107\u001a\u0004\u0018\u000108H\u0016J\u0012\u00109\u001a\u0002002\b\u0010:\u001a\u0004\u0018\u00010;H\u0016J\u0012\u0010<\u001a\u0002002\b\u0010=\u001a\u0004\u0018\u00010\u0006H\u0002J\b\u0010>\u001a\u00020\u001dH\u0016J\b\u0010?\u001a\u000200H\u0016J\b\u0010@\u001a\u000200H\u0016J\b\u0010A\u001a\u000200H\u0016J\b\u0010B\u001a\u00020\bH\u0016J\b\u0010C\u001a\u000200H\u0014J\b\u0010D\u001a\u000200H\u0016J\b\u0010E\u001a\u000200H\u0016J\u0010\u0010F\u001a\u0002002\u0006\u0010G\u001a\u00020HH\u0016J\u0010\u0010I\u001a\u0002002\u0006\u00101\u001a\u000202H\u0002J\u0018\u0010J\u001a\u0002002\u0006\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010\u0006J\u001e\u0010N\u001a\u0002002\u0006\u00101\u001a\u0002022\f\u0010O\u001a\b\u0012\u0004\u0012\u00020004H\u0002J\b\u0010P\u001a\u000200H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R'\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00110\u00108BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u000e\u0010\u0016\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u001f\u001a\u0004\u0018\u00010 8BX\u0002¢\u0006\f\n\u0004\b#\u0010\u0015\u001a\u0004\b!\u0010\"R\u000e\u0010$\u001a\u00020\u001dX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b*\u0010\u0015\u001a\u0004\b(\u0010)¨\u0006Q"}, d2 = {"Lcom/tpln/audiovisual/ui/activity/FriendRankListActivity;", "Lcom/tpln/mvvm/activity/PageSourceActivity;", "Lcom/tpln/audiovisual/databinding/ActivityFriendRankListBinding;", "Lcom/tpln/audiovisual/model/FriendRankListModel;", "()V", "mAudioSource", "", "mDecreaseDialogShowing", "", "getMDecreaseDialogShowing", "()Z", "setMDecreaseDialogShowing", "(Z)V", "mDecreaseTicketDialog", "Lcom/tpln/audiovisual/ui/dialog/TicketDecreasePup;", "mFriendRankResultAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/audiovisual/databinding/ItemFriendRankBinding;", "getMFriendRankResultAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "mFriendRankResultAdapter$delegate", "Lkotlin/Lazy;", "mIsDeductionAllowed", "mLowVersionDialog", "Lcom/tpln/audiovisual/ui/dialog/TicketDialog;", "mNetChangeDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "mNoTicketDialog", "mPrePageOrientation", "", "mSeasonId", "mSmartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartService$delegate", "mSource", "mStepId", "mViewModel", "Lcom/tpln/audiovisual/viewmodel/FriendRankPageViewModel;", "getMViewModel", "()Lcom/tpln/audiovisual/viewmodel/FriendRankPageViewModel;", "mViewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "bindXRecyclerView", "Lcom/tpln/view/widget/xrecyclerview/XRecyclerView;", "checkNet", "", "context", "Landroid/content/Context;", "listener", "Lkotlin/Function0;", "checkNetAndCanPlay", "dispatchTouchEvent", "ev", "Landroid/view/MotionEvent;", "doSomeThing", "t", "", "enterNext", "opponentId", "getLayoutId", "initArgus", "initObserve", "initView", "isShowEmptyWithNoData", "onPause", "resumeRemoteData", "sensorsExposure", "sensorsLeave", "duration", "", "showChangeNetDialog", "showDecreaseTicketDialog", "view", "Landroid/view/View;", "friendId", "showLowVersionDialog", "okClickListener", "showNoTickets", "audiovisual_englishDebug"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: FriendRankListActivity.kt */
public final class FriendRankListActivity extends PageSourceActivity<ActivityFriendRankListBinding, FriendRankListModel> {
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

    public static final /* synthetic */ void access$checkNet(FriendRankListActivity friendRankListActivity, Context context, Function0 function0) {
    }

    public static final /* synthetic */ void access$checkNetAndCanPlay(FriendRankListActivity friendRankListActivity, Context context, Function0 function0) {
    }

    public static final /* synthetic */ void access$enterNext(FriendRankListActivity friendRankListActivity, String str) {
    }

    public static final /* synthetic */ void access$showNoTickets(FriendRankListActivity friendRankListActivity) {
    }

    private final void checkNet(Context context, Function0<Unit> function0) {
    }

    private final void checkNetAndCanPlay(Context context, Function0<Unit> function0) {
    }

    private final void enterNext(String str) {
    }

    private final BaseRVSimpleAdapter<FriendRankListModel, ItemFriendRankBinding> getMFriendRankResultAdapter() {
        return null;
    }

    private final SmartGoHomeService getMSmartService() {
        return null;
    }

    private final FriendRankPageViewModel getMViewModel() {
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

    protected void onPause() {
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