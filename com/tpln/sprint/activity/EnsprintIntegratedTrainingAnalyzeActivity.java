package com.tpln.sprint.activity;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.StuAnswer;
import com.tpln.sprint.bean.SprintITResultBean;
import com.tpln.sprint.databinding.EnsprintActivityIntegratedTrainingAnalyzeBinding;
import com.tpln.sprint.viewmodel.SprintIntegratedTrainingAnalyzeViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0012H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0002J\b\u0010\u001b\u001a\u00020\u0012H\u0016J\u0010\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0012H\u0014J\u001a\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u00162\b\u0010#\u001a\u0004\u0018\u00010$H\u0016R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintIntegratedTrainingAnalyzeActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityIntegratedTrainingAnalyzeBinding;", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "()V", "dataPath", "", "itResultBean", "Lcom/tpln/sprint/bean/SprintITResultBean;", "questionData", "Lcom/tpln/question/entity/QuestionEntity;", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingAnalyzeViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingAnalyzeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initArgus", "initData", "initObserve", "initQuestion", "initView", "onAnswerCallback", "answer", "Lcom/tpln/question/entity/StuAnswer;", "onDestroy", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "综合训练详解", path = "/sprint/integrated/training/analyze")
/* compiled from: EnsprintIntegratedTrainingAnalyzeActivity.kt */
public final class EnsprintIntegratedTrainingAnalyzeActivity extends UiStateActivity<EnsprintActivityIntegratedTrainingAnalyzeBinding> implements OnFinishQuestionCallback {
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
    @Nullable
    private QuestionEntity questionData;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$back(EnsprintIntegratedTrainingAnalyzeActivity ensprintIntegratedTrainingAnalyzeActivity) {
    }

    private final void back() {
    }

    private final SprintIntegratedTrainingAnalyzeViewModel getViewModel() {
        return null;
    }

    private final void initQuestion() {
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

    public void onAnswerCallback(@NotNull StuAnswer stuAnswer) {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }
}