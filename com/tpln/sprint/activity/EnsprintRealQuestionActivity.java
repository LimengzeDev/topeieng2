package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.StuAnswer;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.bean.SprintUploadAnswer;
import com.tpln.sprint.databinding.EnsprintActivityRealQuestionBinding;
import com.tpln.sprint.viewmodel.SprintRealQuestionViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\"\u001a\u00020#H\u0002J\n\u0010$\u001a\u0004\u0018\u00010%H\u0016J\b\u0010&\u001a\u00020\u0006H\u0016J\b\u0010'\u001a\u00020\u0018H\u0002J\b\u0010(\u001a\u00020#H\u0016J\b\u0010)\u001a\u00020#H\u0016J\b\u0010*\u001a\u00020#H\u0017J\b\u0010+\u001a\u00020#H\u0002J\b\u0010,\u001a\u00020#H\u0016J\u0010\u0010-\u001a\u00020#2\u0006\u0010.\u001a\u00020\u0006H\u0002J\u0010\u0010/\u001a\u00020#2\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020#H\u0014J\u001a\u00103\u001a\u0002042\u0006\u00105\u001a\u00020\u00062\b\u00106\u001a\u0004\u0018\u000107H\u0016J\b\u00108\u001a\u00020#H\u0014J\b\u00109\u001a\u00020#H\u0014J\b\u0010:\u001a\u00020#H\u0014J\b\u0010;\u001a\u00020#H\u0014J\u0018\u0010<\u001a\u00020#2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020\u0006H\u0002J\u000e\u0010@\u001a\u00020#2\u0006\u0010A\u001a\u000204J\u0010\u0010B\u001a\u00020#2\u0006\u0010=\u001a\u00020>H\u0002J\u0006\u0010C\u001a\u00020#J\b\u0010D\u001a\u00020#H\u0002R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R \u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0012\u0010\u0016\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u000e¢\u0006\u0002\n\u0000R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0013\"\u0004\b\u001b\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u001d8BX\u0002¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001f¨\u0006E"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintRealQuestionActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityRealQuestionBinding;", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "()V", "isanalysis", "", "ldsqData", "", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "questionData", "Lcom/tpln/question/entity/QuestionEntity;", "resultList", "", "Lcom/tpln/sprint/bean/SprintUploadAnswer;", "getResultList", "()Ljava/util/List;", "setResultList", "(Ljava/util/List;)V", "sprintCourseId", "time", "", "uploadAnswers", "getUploadAnswers", "setUploadAnswers", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintRealQuestionViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintRealQuestionViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getSeentenceQuestionTime", "initArgus", "initData", "initObserve", "initQuestion", "initView", "loadEnsprintRealQuestion", "iscount", "onAnswerCallback", "answer", "Lcom/tpln/question/entity/StuAnswer;", "onDestroy", "onKeyDown", "", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "onStart", "onStop", "questionNotpassWithPercentDialog", "it", "Lcom/tpln/sprint/bean/SprintUpdateReturnBean;", "count", "setStartTime", "isFist", "showNoPassRealQuestionDialog", "stopTimer", "subDate", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "真题做题", path = "/sprint/realQuestion")
/* compiled from: EnsprintRealQuestionActivity.kt */
public final class EnsprintRealQuestionActivity extends UiStateActivity<EnsprintActivityRealQuestionBinding> implements OnFinishQuestionCallback {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Autowired(name = "SPRINT_REALQUESTION_ISANALYSIS")
    @JvmField
    public int isanalysis;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String ldsqData;
    @Nullable
    private LexiconProvider lexiconProvider;
    @Nullable
    private final StatisticService mStatisticService;
    @Nullable
    private QuestionEntity questionData;
    @NotNull
    private List<SprintUploadAnswer> resultList;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    private long time;
    @NotNull
    private List<SprintUploadAnswer> uploadAnswers;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(EnsprintRealQuestionActivity ensprintRealQuestionActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    public static final /* synthetic */ void access$back(EnsprintRealQuestionActivity ensprintRealQuestionActivity) {
    }

    public static final /* synthetic */ void access$loadEnsprintRealQuestion(EnsprintRealQuestionActivity ensprintRealQuestionActivity, int i) {
    }

    public static final /* synthetic */ void access$subDate(EnsprintRealQuestionActivity ensprintRealQuestionActivity) {
    }

    private final void back() {
    }

    private final long getSeentenceQuestionTime() {
        return 0;
    }

    private final SprintRealQuestionViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m493initObserve$lambda-7(EnsprintRealQuestionActivity ensprintRealQuestionActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void initQuestion() {
    }

    private final void loadEnsprintRealQuestion(int i) {
    }

    private final void questionNotpassWithPercentDialog(SprintUpdateReturnBean sprintUpdateReturnBean, int i) {
    }

    private final void showNoPassRealQuestionDialog(SprintUpdateReturnBean sprintUpdateReturnBean) {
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

    public int getLayoutId() {
        return 0;
    }

    @NotNull
    public final List<SprintUploadAnswer> getResultList() {
        return null;
    }

    @NotNull
    public final List<SprintUploadAnswer> getUploadAnswers() {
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

    protected void onPause() {
    }

    protected void onResume() {
    }

    protected void onStart() {
    }

    protected void onStop() {
    }

    public final void setResultList(@NotNull List<SprintUploadAnswer> list) {
    }

    public final void setStartTime(boolean z) {
    }

    public final void setUploadAnswers(@NotNull List<SprintUploadAnswer> list) {
    }

    public final void stopTimer() {
    }
}