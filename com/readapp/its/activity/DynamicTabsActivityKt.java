package com.readapp.its.activity;

import android.os.Handler;
import android.os.Message;
import android.view.View;
import com.readapp.its.viewmodel.ItsViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.refactor.databinding.ActivityDynamicTabsBinding;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0013\u001a\u00020\rH\u0016J\b\u0010\u0014\u001a\u00020\u0011H\u0016J\b\u0010\u0015\u001a\u00020\u0011H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001cH\u0002J\b\u0010\u001d\u001a\u00020\u0011H\u0014J\b\u0010\u001e\u001a\u00020\u0011H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/readapp/its/activity/DynamicTabsActivityKt;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityDynamicTabsBinding;", "()V", "itsHandler", "Landroid/os/Handler;", "itsModel", "Lcom/readapp/its/viewmodel/ItsViewModel;", "getItsModel", "()Lcom/readapp/its/viewmodel/ItsViewModel;", "itsModel$delegate", "Lkotlin/Lazy;", "pageType", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkPermissions", "", "getItsSpeakPaperList", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "isShowProtection", "", "loadAll", "msg", "Landroid/os/Message;", "onDestroy", "onPause", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: DynamicTabsActivityKt.kt */
public final class DynamicTabsActivityKt extends UiStateActivity<ActivityDynamicTabsBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Handler itsHandler;
    @NotNull
    private final Lazy itsModel$delegate;
    private int pageType;

    public static /* synthetic */ void a(DynamicTabsActivityKt dynamicTabsActivityKt, ArrayList arrayList) {
    }

    public static final /* synthetic */ void access$loadAll(DynamicTabsActivityKt dynamicTabsActivityKt, Message message) {
    }

    private final void checkPermissions() {
    }

    private final ItsViewModel getItsModel() {
        return null;
    }

    private final void getItsSpeakPaperList() {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m9initObserve$lambda-0(DynamicTabsActivityKt dynamicTabsActivityKt, ArrayList arrayList) {
    }

    private final void loadAll(Message message) {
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

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isShowProtection() {
        return false;
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }
}