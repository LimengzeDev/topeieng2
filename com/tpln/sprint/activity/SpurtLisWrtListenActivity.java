package com.tpln.sprint.activity;

import android.graphics.Typeface;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.Paragraph;
import com.tpln.sprint.bean.SprintTextBean;
import com.tpln.sprint.databinding.SpurtLayoutListwritListenBinding;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0005H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\b\u0010\u0019\u001a\u00020\u0016H\u0014J\b\u0010\u001a\u001a\u00020\u0016H\u0014J\b\u0010\u001b\u001a\u00020\u0005H\u0016J\b\u0010\u001c\u001a\u00020\u0005H\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/tpln/sprint/activity/SpurtLisWrtListenActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/sprint/databinding/SpurtLayoutListwritListenBinding;", "()V", "currentIndex", "", "isActivityVisible", "", "item", "Lcom/tpln/sprint/bean/Paragraph;", "jsonList", "Lcom/tpln/sprint/bean/SprintTextBean;", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "serverName", "", "typeFace", "Landroid/graphics/Typeface;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "", "initObserve", "initView", "onPause", "onResume", "setNavigationBarBgRes", "setTextColor", "setTextTitle", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "分段听写", path = "/listenwrit/listen")
/* compiled from: SpurtLisWrtListenActivity.kt */
public final class SpurtLisWrtListenActivity extends UiBarStateActivity<SpurtLayoutListwritListenBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int currentIndex;
    private boolean isActivityVisible;
    private Paragraph item;
    @Nullable
    private SprintTextBean jsonList;
    @Nullable
    private LexiconProvider lexiconProvider;
    @NotNull
    private String serverName;
    @Nullable
    private Typeface typeFace;

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @Nullable
    public BaseViewModel bindVm() {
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

    protected void onPause() {
    }

    protected void onResume() {
    }

    public int setNavigationBarBgRes() {
        return 0;
    }

    public int setTextColor() {
        return 0;
    }

    public int setTextTitle() {
        return 0;
    }
}