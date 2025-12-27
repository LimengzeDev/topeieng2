package com.tpln.sprint.activity;

import android.app.Activity;
import android.content.res.Configuration;
import android.view.View;
import android.view.ViewTreeObserver.OnGlobalLayoutListener;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.StateLessActivity;
import com.tpln.sprint.databinding.SprintActivityWordLoadingBinding;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\tH\u0016J\b\u0010\u000b\u001a\u00020\tH\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0012\u0010\u000f\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/tpln/sprint/activity/SpringWordLoadingActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/sprint/databinding/SprintActivityWordLoadingBinding;", "()V", "mOnGlobalLayoutListener", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "getLayoutId", "", "initData", "", "initObserve", "initView", "onConfigurationChanged", "newConfig", "Landroid/content/res/Configuration;", "setFullScreenWithOutNav", "context", "Landroid/app/Activity;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺单词训练加载页", path = "/sprint/wordTraining")
/* compiled from: SpringWordLoadingActivity.kt */
public final class SpringWordLoadingActivity extends StateLessActivity<SprintActivityWordLoadingBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final OnGlobalLayoutListener mOnGlobalLayoutListener;

    public static /* synthetic */ void a(SpringWordLoadingActivity springWordLoadingActivity) {
    }

    /* renamed from: mOnGlobalLayoutListener$lambda-1 */
    private static final void m505mOnGlobalLayoutListener$lambda-1(SpringWordLoadingActivity springWordLoadingActivity) {
    }

    private final void setFullScreenWithOutNav(Activity activity) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onConfigurationChanged(@NotNull Configuration configuration) {
    }
}