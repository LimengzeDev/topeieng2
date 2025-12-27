package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.StuAnswer;
import com.tpln.sprint.bean.SprintITResultBean;
import com.tpln.sprint.databinding.EnsprintActivityCompsiteQuestionBinding;
import com.tpln.sprint.viewmodel.SprintQuestionViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\n\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u001dH\u0016J\b\u0010\u001e\u001a\u00020\u0011H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010 \u001a\u00020\u0019H\u0016J\b\u0010!\u001a\u00020\u0019H\u0017J\b\u0010\"\u001a\u00020\u0019H\u0002J\b\u0010#\u001a\u00020\u0019H\u0016J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u0019H\u0014J\u001a\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u001d2\b\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\u0019H\u0014J\b\u0010.\u001a\u00020\u0019H\u0014J\u0012\u0010/\u001a\u00020)2\b\u0010+\u001a\u0004\u0018\u000100H\u0016J\u000e\u00101\u001a\u00020\u00192\u0006\u00102\u001a\u00020)J\u0006\u00103\u001a\u00020\u0019J\b\u00104\u001a\u00020\u0019H\u0002R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\b\"\u0004\b\u000f\u0010\nR\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015¨\u00065"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintCompositeQuestionActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityCompsiteQuestionBinding;", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "()V", "dataPath", "", "getDataPath", "()Ljava/lang/String;", "setDataPath", "(Ljava/lang/String;)V", "questionData", "Lcom/tpln/question/entity/QuestionEntity;", "sprintCourseId", "getSprintCourseId", "setSprintCourseId", "time", "", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintQuestionViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintQuestionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "getSeentenceQuestionTime", "initArgus", "initData", "initObserve", "initQuestion", "initView", "onAnswerCallback", "answer", "Lcom/tpln/question/entity/StuAnswer;", "onDestroy", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "onStart", "onStop", "onTouchEvent", "Landroid/view/MotionEvent;", "setStartTime", "isFist", "stopTimer", "subDate", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "综合训练答题", path = "/sprint/compsoiteQuestion")
/* compiled from: EnsprintCompositeQuestionActivity.kt */
public final class EnsprintCompositeQuestionActivity extends UiStateActivity<EnsprintActivityCompsiteQuestionBinding> implements OnFinishQuestionCallback {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String dataPath;
    @Nullable
    private QuestionEntity questionData;
    @NotNull
    private String sprintCourseId;
    private long time;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(EnsprintCompositeQuestionActivity ensprintCompositeQuestionActivity, SprintITResultBean sprintITResultBean) {
    }

    public static final /* synthetic */ void access$back(EnsprintCompositeQuestionActivity ensprintCompositeQuestionActivity) {
    }

    public static final /* synthetic */ void access$subDate(EnsprintCompositeQuestionActivity ensprintCompositeQuestionActivity) {
    }

    private final void back() {
    }

    private final long getSeentenceQuestionTime() {
        return 0;
    }

    private final SprintQuestionViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m480initObserve$lambda-2(EnsprintCompositeQuestionActivity ensprintCompositeQuestionActivity, SprintITResultBean sprintITResultBean) {
    }

    private final void initQuestion() {
    }

    private final void subDate() {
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

    @NotNull
    public final String getDataPath() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final String getSprintCourseId() {
        return null;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    @SuppressLint({"StringFormatInvalid"})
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

    protected void onStart() {
    }

    protected void onStop() {
    }

    public boolean onTouchEvent(@Nullable MotionEvent motionEvent) {
        return false;
    }

    public final void setDataPath(@NotNull String str) {
    }

    public final void setSprintCourseId(@NotNull String str) {
    }

    public final void setStartTime(boolean z) {
    }

    public final void stopTimer() {
    }
}