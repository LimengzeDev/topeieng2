package com.tpln.sprint.activity;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.activity.EnsprintIntegratedTrainingResultActivity$initRvRightOrWrong$madapter$2.AnonymousClass1;
import com.tpln.sprint.bean.SprintITAnswerBean;
import com.tpln.sprint.bean.SprintITResultBean;
import com.tpln.sprint.databinding.EnsprintActivityIntegratedTrainingResultBinding;
import com.tpln.sprint.databinding.SprintItemIntegratedTrainingResultBinding;
import com.tpln.sprint.viewmodel.SprintIntegratedTrainingResultViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000f\u001a\u00020\u0010H\u0002J\n\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0016J\u0012\u0010\u0018\u001a\u00020\u00102\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\"\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u00142\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u001a\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00142\b\u0010\"\u001a\u0004\u0018\u00010#H\u0016R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\f¨\u0006$²\u0006\u0016\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020(0&X\u0002"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintIntegratedTrainingResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityIntegratedTrainingResultBinding;", "()V", "dataPath", "", "itResultBean", "Lcom/tpln/sprint/bean/SprintITResultBean;", "sprintCourseId", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingResultViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingResultViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initArgus", "initData", "initObserve", "initRvRightOrWrong", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "enSprint_release", "madapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/sprint/bean/SprintITAnswerBean;", "Lcom/tpln/sprint/databinding/SprintItemIntegratedTrainingResultBinding;"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "综合训练结果页", path = "/sprint/integrated/training")
/* compiled from: EnsprintIntegratedTrainingResultActivity.kt */
public final class EnsprintIntegratedTrainingResultActivity extends UiStateActivity<EnsprintActivityIntegratedTrainingResultBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    @Autowired(name = "SPRINT_DATA_PATH")
    @JvmField
    public String dataPath;
    @Autowired(name = "SPRINT_DATA")
    @Nullable
    @JvmField
    public SprintITResultBean itResultBean;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$back(EnsprintIntegratedTrainingResultActivity ensprintIntegratedTrainingResultActivity) {
    }

    private final void back() {
    }

    private final SprintIntegratedTrainingResultViewModel getViewModel() {
        return null;
    }

    private final void initRvRightOrWrong(SprintITResultBean sprintITResultBean) {
    }

    /* renamed from: initRvRightOrWrong$lambda-0 */
    private static final BaseRVSimpleAdapter<SprintITAnswerBean, SprintItemIntegratedTrainingResultBinding> m484initRvRightOrWrong$lambda-0(Lazy<AnonymousClass1> lazy) {
        return null;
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }
}