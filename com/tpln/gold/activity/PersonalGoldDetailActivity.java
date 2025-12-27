package com.tpln.gold.activity;

import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnTouchListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.SecurityProvider;
import com.tpln.gold.databinding.ActivityPersonalGolddetailBinding;
import com.tpln.gold.viewmodel.GoldViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "金币详情", path = "/goldcomponent/personalgolddetail")
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\b\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u001aH\u0002J\b\u0010\u001e\u001a\u00020\u001aH\u0002J\b\u0010\u001f\u001a\u00020\u001aH\u0016J\b\u0010 \u001a\u00020\u001aH\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\b\u0010\"\u001a\u00020\u001aH\u0016J\b\u0010#\u001a\u00020\u001aH\u0002J\u0012\u0010$\u001a\u00020\u001a2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\b\u0010'\u001a\u00020\u001aH\u0014J\b\u0010(\u001a\u00020\u001aH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R+\u0010\u0006\u001a\u0012\u0012\u0004\u0012\u00020\u00050\u0007j\b\u0012\u0004\u0012\u00020\u0005`\b8BX\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR\u001d\u0010\r\u001a\u0004\u0018\u00010\u000e8BX\u0002¢\u0006\f\n\u0004\b\u0011\u0010\f\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/tpln/gold/activity/PersonalGoldDetailActivity;", "Lcom/tpln/gold/activity/BaseGoldActivity;", "Lcom/tpln/gold/databinding/ActivityPersonalGolddetailBinding;", "()V", "mGoldNum", "", "mTitles", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "getMTitles", "()Ljava/util/ArrayList;", "mTitles$delegate", "Lkotlin/Lazy;", "securityProvider", "Lcom/tpln/core/router/provider/SecurityProvider;", "getSecurityProvider", "()Lcom/tpln/core/router/provider/SecurityProvider;", "securityProvider$delegate", "viewModel", "Lcom/tpln/gold/viewmodel/GoldViewModel;", "getViewModel", "()Lcom/tpln/gold/viewmodel/GoldViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "flash", "", "getLayoutId", "", "gotoGoldHelp", "gotoStealGold", "initArgus", "initData", "initObserve", "initView", "isCanSteal", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "showNone", "DraggableTouchListener", "goldcoin_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: PersonalGoldDetailActivity.kt */
public final class PersonalGoldDetailActivity extends BaseGoldActivity<ActivityPersonalGolddetailBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String mGoldNum;
    @NotNull
    private final Lazy mTitles$delegate;
    @NotNull
    private final Lazy securityProvider$delegate;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0018\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/tpln/gold/activity/PersonalGoldDetailActivity$DraggableTouchListener;", "Landroid/view/View$OnTouchListener;", "(Lcom/tpln/gold/activity/PersonalGoldDetailActivity;)V", "dX", "", "dY", "startTime", "", "startX", "startY", "onTouch", "", "view", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "goldcoin_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: PersonalGoldDetailActivity.kt */
    private final class DraggableTouchListener implements OnTouchListener {
        private float dX;
        private float dY;
        private long startTime;
        private float startX;
        private float startY;
        final /* synthetic */ PersonalGoldDetailActivity this$0;

        public DraggableTouchListener(PersonalGoldDetailActivity personalGoldDetailActivity) {
        }

        public boolean onTouch(@NotNull View view, @NotNull MotionEvent motionEvent) {
            return false;
        }
    }

    public static /* synthetic */ void a(PersonalGoldDetailActivity personalGoldDetailActivity, Result result) {
    }

    public static final /* synthetic */ void access$gotoGoldHelp(PersonalGoldDetailActivity personalGoldDetailActivity) {
    }

    public static final /* synthetic */ void access$gotoStealGold(PersonalGoldDetailActivity personalGoldDetailActivity) {
    }

    private final void flash() {
    }

    private final ArrayList<String> getMTitles() {
        return null;
    }

    private final SecurityProvider getSecurityProvider() {
        return null;
    }

    private final GoldViewModel getViewModel() {
        return null;
    }

    private final void gotoGoldHelp() {
    }

    private final void gotoStealGold() {
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m324initObserve$lambda-0(PersonalGoldDetailActivity personalGoldDetailActivity, Result result) {
    }

    private final void isCanSteal() {
    }

    private final void showNone() {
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

    protected void onCreate(@Nullable Bundle bundle) {
    }

    protected void onResume() {
    }
}