package com.tpln.exam.word.feedback;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.exam.databinding.ActivityExamWordFeedbackBinding;
import com.tpln.exam.databinding.ExamWordItemErrorQuestionBinding;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u001bH\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\b\u0010\u001d\u001a\u00020\u001bH\u0016J\b\u0010\u001e\u001a\u00020\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\u001bH\u0016J\b\u0010!\u001a\u00020\u001bH\u0014J\b\u0010\"\u001a\u00020\u001bH\u0014J\b\u0010#\u001a\u00020\u001bH\u0014J\u0010\u0010$\u001a\u00020\u001b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006%"}, d2 = {"Lcom/tpln/exam/word/feedback/WordFeedbackActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityExamWordFeedbackBinding;", "()V", "answer", "", "isOpenQuestion", "", "()Z", "setOpenQuestion", "(Z)V", "listeningId", "mViewModel", "Lcom/tpln/exam/word/feedback/WordFeedbackViewModel;", "getMViewModel", "()Lcom/tpln/exam/word/feedback/WordFeedbackViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "selectIndex", "", "getSelectIndex", "()I", "setSelectIndex", "(I)V", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "doSubmit", "", "getLayoutId", "initData", "initObserve", "initQuestionList", "initView", "onDestroy", "onPause", "onResume", "operatorOpenQuestion", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: WordFeedbackActivity.kt */
public final class WordFeedbackActivity extends UiStateActivity<ActivityExamWordFeedbackBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String answer;
    private boolean isOpenQuestion;
    @NotNull
    @Autowired
    @JvmField
    public String listeningId;
    @NotNull
    private final Lazy mViewModel$delegate;
    private int selectIndex;

    public static /* synthetic */ void a(WordFeedbackActivity wordFeedbackActivity, ExamWordItemErrorQuestionBinding examWordItemErrorQuestionBinding, List list, View view) {
    }

    public static final /* synthetic */ void access$setAnswer$p(WordFeedbackActivity wordFeedbackActivity, String str) {
    }

    public static /* synthetic */ void b(WordFeedbackActivity wordFeedbackActivity, View view) {
    }

    public static /* synthetic */ void c(WordFeedbackActivity wordFeedbackActivity, View view) {
    }

    public static /* synthetic */ void d(WordFeedbackActivity wordFeedbackActivity, View view) {
    }

    private final void doSubmit() {
    }

    private final WordFeedbackViewModel getMViewModel() {
        return null;
    }

    private final void initQuestionList() {
    }

    @SensorsDataInstrumented
    /* renamed from: initQuestionList$lambda-1$lambda-0 */
    private static final void m303initQuestionList$lambda-1$lambda-0(WordFeedbackActivity wordFeedbackActivity, ExamWordItemErrorQuestionBinding examWordItemErrorQuestionBinding, List list, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-3 */
    private static final void m304initView$lambda-3(WordFeedbackActivity wordFeedbackActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-4 */
    private static final void m305initView$lambda-4(WordFeedbackActivity wordFeedbackActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-5 */
    private static final void m306initView$lambda-5(WordFeedbackActivity wordFeedbackActivity, View view) {
    }

    private final void operatorOpenQuestion(boolean z) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public final int getSelectIndex() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public final boolean isOpenQuestion() {
        return false;
    }

    protected void onDestroy() {
    }

    protected void onPause() {
    }

    protected void onResume() {
    }

    public final void setOpenQuestion(boolean z) {
    }

    public final void setSelectIndex(int i) {
    }
}