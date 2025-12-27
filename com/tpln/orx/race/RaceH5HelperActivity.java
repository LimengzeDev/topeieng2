package com.tpln.orx.race;

import android.os.Handler;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.network.entity.Result;
import com.tpln.orx.race.net.RaceViewModel;
import com.tpln.webview.WebViewLandscapeActivity;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0016H\u0014J\b\u0010\u001b\u001a\u00020\u0016H\u0014J\b\u0010\u001c\u001a\u00020\u0016H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XD¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0014\u001a\u00020\u0004X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/tpln/orx/race/RaceH5HelperActivity;", "Lcom/tpln/webview/WebViewLandscapeActivity;", "()V", "INTER_UPLOAD_TIME", "", "TAG", "", "UPLOAD_VISIT_HANDLER_DURATION", "UPLOAD_VISIT_TIME_MSG", "canSendMsg", "", "handler", "Landroid/os/Handler;", "isFrom", "mViewModel", "Lcom/tpln/orx/race/net/RaceViewModel;", "getMViewModel", "()Lcom/tpln/orx/race/net/RaceViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "timeCount", "backClick", "", "closeWin", "initData", "initObserve", "onPause", "onResume", "showExitDialog", "orx_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "赛事游戏H5辅助页", path = "/orx/race/h5helper")
/* compiled from: RaceH5HelperActivity.kt */
public final class RaceH5HelperActivity extends WebViewLandscapeActivity {
    private final int INTER_UPLOAD_TIME;
    @NotNull
    private final String TAG;
    private final int UPLOAD_VISIT_HANDLER_DURATION;
    private final int UPLOAD_VISIT_TIME_MSG;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean canSendMsg;
    @NotNull
    private Handler handler;
    @Nullable
    private String isFrom;
    @NotNull
    private final Lazy mViewModel$delegate;
    private int timeCount;

    public static /* synthetic */ void a(RaceH5HelperActivity raceH5HelperActivity, Result result) {
    }

    public static final /* synthetic */ void access$backClick(RaceH5HelperActivity raceH5HelperActivity) {
    }

    public static final /* synthetic */ void access$setTimeCount$p(RaceH5HelperActivity raceH5HelperActivity, int i) {
    }

    private final void backClick() {
    }

    private final RaceViewModel getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m440initObserve$lambda-0(RaceH5HelperActivity raceH5HelperActivity, Result result) {
    }

    private final void showExitDialog() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void closeWin() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }
}