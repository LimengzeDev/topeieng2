package com.tpln.sprint.activity;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.callback.OnFinishQuestionCallback;
import com.tpln.question.entity.QuestionItemEntity;
import com.tpln.question.entity.StuAnswer;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.databinding.EnsprintActivityLongDifficultSentenceQuestionBinding;
import com.tpln.sprint.viewmodel.SprintLongDifficultSentenceViewModel;
import com.tpln.view.dialog.EnCommonTipsDialog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0010\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\nH\u0002J\n\u0010+\u001a\u0004\u0018\u00010,H\u0016J\b\u0010-\u001a\u00020\bH\u0016J\b\u0010.\u001a\u00020\u0013H\u0002J\b\u0010/\u001a\u00020)H\u0002J\b\u00100\u001a\u00020)H\u0016J\b\u00101\u001a\u00020)H\u0016J\b\u00102\u001a\u00020)H\u0016J\b\u00103\u001a\u00020)H\u0002J\b\u00104\u001a\u00020)H\u0016J\u0010\u00105\u001a\u00020)2\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020)H\u0014J\u001a\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020\b2\b\u0010;\u001a\u0004\u0018\u00010<H\u0016J\u000e\u0010=\u001a\u00020)2\u0006\u0010>\u001a\u00020\nJ\u0006\u0010?\u001a\u00020)J\u0010\u0010@\u001a\u00020)2\u0006\u0010A\u001a\u00020\nH\u0002J\b\u0010B\u001a\u00020)H\u0002R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\u000b\"\u0004\b\f\u0010\rR\u0012\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\u00138\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001e\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001b\u0010#\u001a\u00020$8BX\u0002¢\u0006\f\n\u0004\b'\u0010\u0019\u001a\u0004\b%\u0010&¨\u0006C"}, d2 = {"Lcom/tpln/sprint/activity/EnsprintLongDifficultSentenceQuestionActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityLongDifficultSentenceQuestionBinding;", "Lcom/tpln/question/callback/OnFinishQuestionCallback;", "()V", "enCommonTipsDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "index", "", "isShowDialog", "", "()Z", "setShowDialog", "(Z)V", "ldsqData", "", "ldsqDataBean", "Lcom/tpln/question/entity/QuestionItemEntity;", "lookDifftime", "", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "Lkotlin/Lazy;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "maxNumber", "sprintCourseId", "time", "getTime", "()J", "setTime", "(J)V", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintLongDifficultSentenceViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintLongDifficultSentenceViewModel;", "viewModel$delegate", "back", "", "isBack", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getSeentenceQuestionTime", "goLookSentence", "initArgus", "initData", "initObserve", "initQuestion", "initView", "onAnswerCallback", "answer", "Lcom/tpln/question/entity/StuAnswer;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "setStartTime", "isFist", "stopTimer", "subDate", "isSubmit", "tipShow", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "长难句做题", path = "/sprint/longDifficultQuestionSentence")
/* compiled from: EnsprintLongDifficultSentenceQuestionActivity.kt */
public final class EnsprintLongDifficultSentenceQuestionActivity extends UiStateActivity<EnsprintActivityLongDifficultSentenceQuestionBinding> implements OnFinishQuestionCallback {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private EnCommonTipsDialog enCommonTipsDialog;
    @Autowired(name = "INDEX")
    @JvmField
    public int index;
    private boolean isShowDialog;
    @NotNull
    @Autowired(name = "SPRINT_DATA")
    @JvmField
    public String ldsqData;
    @Nullable
    private QuestionItemEntity ldsqDataBean;
    @Autowired(name = "takelongAnalysisTime")
    @JvmField
    public long lookDifftime;
    @NotNull
    private final Lazy mScreenStatusListener$delegate;
    @Nullable
    private final StatisticService mStatisticService;
    @Autowired(name = "SPRINTCOURSE_MAX_NUMBER")
    @JvmField
    public int maxNumber;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String sprintCourseId;
    private long time;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(EnsprintLongDifficultSentenceQuestionActivity ensprintLongDifficultSentenceQuestionActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    public static final /* synthetic */ void access$back(EnsprintLongDifficultSentenceQuestionActivity ensprintLongDifficultSentenceQuestionActivity, boolean z) {
    }

    public static final /* synthetic */ void access$goLookSentence(EnsprintLongDifficultSentenceQuestionActivity ensprintLongDifficultSentenceQuestionActivity) {
    }

    public static final /* synthetic */ void access$subDate(EnsprintLongDifficultSentenceQuestionActivity ensprintLongDifficultSentenceQuestionActivity, boolean z) {
    }

    private final void back(boolean z) {
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    private final long getSeentenceQuestionTime() {
        return 0;
    }

    private final SprintLongDifficultSentenceViewModel getViewModel() {
        return null;
    }

    private final void goLookSentence() {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m485initObserve$lambda-3(EnsprintLongDifficultSentenceQuestionActivity ensprintLongDifficultSentenceQuestionActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    private final void initQuestion() {
    }

    private final void subDate(boolean z) {
    }

    private final void tipShow() {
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

    public final long getTime() {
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

    public final boolean isShowDialog() {
        return false;
    }

    public void onAnswerCallback(@NotNull StuAnswer stuAnswer) {
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    public final void setShowDialog(boolean z) {
    }

    public final void setStartTime(boolean z) {
    }

    public final void setTime(long j) {
    }

    public final void stopTimer() {
    }
}