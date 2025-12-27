package com.tpln.exam.listening.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.exam.databinding.ActivityListeningNewquestiontypeResultFromIsprintBinding;
import com.tpln.exam.listening.bean.NextCourse;
import com.tpln.exam.listening.bean.ResultNewQuestionTypeResourcesEntity;
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog;
import com.tpln.exam.listening.viewmodel.ListeningAnswerViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.UploadAnswer;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010-\u001a\u0004\u0018\u00010.H\u0016J\b\u0010/\u001a\u00020\rH\u0016J\b\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u000201H\u0016J\b\u00103\u001a\u000201H\u0016J\b\u00104\u001a\u000201H\u0016J\b\u00105\u001a\u000201H\u0016J\b\u00106\u001a\u000201H\u0014J\b\u00107\u001a\u000201H\u0014R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0014\u001a\n \u0016*\u0004\u0018\u00010\u00150\u0015X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0019\u001a\n \u0016*\u0004\u0018\u00010\u001a0\u001aX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\"\u001a\n \u0016*\u0004\u0018\u00010#0#X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010'\u001a\u00020(8FX\u0002¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b)\u0010*¨\u00068"}, d2 = {"Lcom/tpln/exam/listening/activity/ListeningNewQuestionTypeResultFromIsprintActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityListeningNewquestiontypeResultFromIsprintBinding;", "()V", "answerQuestionEntity", "", "Lcom/tpln/question/entity/QuestionEntity;", "answers", "", "Lcom/tpln/question/entity/UploadAnswer;", "errorDialog", "Lcom/tpln/exam/listening/dialog/TipsTwoBtnDialog;", "isAdvancedRetell", "", "isPass", "", "Ljava/lang/Boolean;", "islastquestion", "jumpType", "", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "kotlin.jvm.PlatformType", "listenProgress", "listeningId", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "nextCourse", "Lcom/tpln/exam/listening/bean/NextCourse;", "questionProgress", "resourcesType", "resultEntity", "Lcom/tpln/exam/listening/bean/ResultNewQuestionTypeResourcesEntity;", "resultPram", "smartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "tvAccuracyRate", "Landroid/widget/TextView;", "tvUseTime", "viewModel", "Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "getViewModel", "()Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "goWhere", "", "initArgus", "initData", "initObserve", "initView", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "听力新题型结果页面", path = "/exam/listeningNewQuestionTypeResult")
/* compiled from: ListeningNewQuestionTypeResultFromIsprintActivity.kt */
public final class ListeningNewQuestionTypeResultFromIsprintActivity extends UiStateActivity<ActivityListeningNewquestiontypeResultFromIsprintBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private List<QuestionEntity> answerQuestionEntity;
    @Nullable
    private List<UploadAnswer> answers;
    @Nullable
    private TipsTwoBtnDialog errorDialog;
    private int isAdvancedRetell;
    @Nullable
    private Boolean isPass;
    private int islastquestion;
    @Nullable
    private String jumpType;
    private LexiconProvider lexiconProvider;
    private int listenProgress;
    @Nullable
    private String listeningId;
    private final StatisticService mStatisticService;
    @Nullable
    private NextCourse nextCourse;
    private int questionProgress;
    @Nullable
    private String resourcesType;
    @Nullable
    private ResultNewQuestionTypeResourcesEntity resultEntity;
    @Nullable
    private String resultPram;
    private final SmartGoHomeService smartService;
    @Nullable
    private TextView tvAccuracyRate;
    @Nullable
    private TextView tvUseTime;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, Result result) {
    }

    public static final /* synthetic */ void access$goWhere(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity) {
    }

    public static final /* synthetic */ void access$setAnswerQuestionEntity$p(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, List list) {
    }

    public static final /* synthetic */ void access$setErrorDialog$p(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, TipsTwoBtnDialog tipsTwoBtnDialog) {
    }

    public static /* synthetic */ void b(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, Result result) {
    }

    public static /* synthetic */ void c(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, View view) {
    }

    private final void goWhere() {
    }

    /* renamed from: initObserve$lambda-3$lambda-1 */
    private static final void m262initObserve$lambda-3$lambda-1(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-3$lambda-2 */
    private static final void m263initObserve$lambda-3$lambda-2(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, Result result) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-5$lambda-4 */
    private static final void m264initView$lambda-5$lambda-4(ListeningNewQuestionTypeResultFromIsprintActivity listeningNewQuestionTypeResultFromIsprintActivity, View view) {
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
    public final ListeningAnswerViewModel getViewModel() {
        return null;
    }

    public void initArgus() {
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
}