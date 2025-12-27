package com.tpln.sprint.activity;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.MileStoneBean;
import com.tpln.sprint.databinding.EnsprintActivityMilestoneBinding;
import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\n\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0011H\u0016J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\u001a\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u00152\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0016R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001f"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintMilestoneActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityMilestoneBinding;", "()V", "dataJson", "", "getDataJson", "()Ljava/lang/String;", "setDataJson", "(Ljava/lang/String;)V", "itResultBean", "Lcom/tpln/sprint/bean/MileStoneBean;", "getItResultBean", "()Lcom/tpln/sprint/bean/MileStoneBean;", "setItResultBean", "(Lcom/tpln/sprint/bean/MileStoneBean;)V", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initArgus", "initData", "initObserve", "initView", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "冲刺里程碑", path = "/sprint/milestone")
/* compiled from: EnsprintMilestoneActivity.kt */
public final class EnsprintMilestoneActivity extends UiStateActivity<EnsprintActivityMilestoneBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private String dataJson;
    @Nullable
    private MileStoneBean itResultBean;

    public static final /* synthetic */ void access$back(EnsprintMilestoneActivity ensprintMilestoneActivity) {
    }

    private final void back() {
    }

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

    @Nullable
    public final String getDataJson() {
        return null;
    }

    @Nullable
    public final MileStoneBean getItResultBean() {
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

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public final void setDataJson(@Nullable String str) {
    }

    public final void setItResultBean(@Nullable MileStoneBean mileStoneBean) {
    }
}