package com.tpln.evaluation.activities;

import android.view.View;
import com.airbnb.lottie.LottieAnimationView;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.evaluation.adapter.EvaluationWordsAdapter;
import com.tpln.evaluation.databinding.ActivityEvaluationWordBinding;
import com.tpln.evaluation.output.ReviewsWordsOutput;
import com.tpln.evaluation.output.UploadExitResult;
import com.tpln.evaluation.output.WordQuestionOutput;
import com.tpln.evaluation.viewmodels.EvaluationViewModel;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b$\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u001a\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010%\u001a\u00020!H\u0016J\n\u0010&\u001a\u0004\u0018\u00010'H\u0016J\u0010\u0010(\u001a\u00020\u00052\u0006\u0010#\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020!H\u0016J\b\u0010*\u001a\u00020$H\u0016J\b\u0010+\u001a\u00020!H\u0016J\b\u0010,\u001a\u00020!H\u0016J\b\u0010-\u001a\u00020!H\u0002J.\u0010.\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u00100\u001a\u00020$2\b\b\u0002\u00101\u001a\u00020\n2\b\b\u0002\u00102\u001a\u00020\u0005J\b\u00103\u001a\u00020!H\u0016J.\u00104\u001a\u00020!2\b\u0010/\u001a\u0004\u0018\u00010\u000f2\b\b\u0002\u00100\u001a\u00020$2\b\b\u0002\u00101\u001a\u00020\n2\b\b\u0002\u00102\u001a\u00020\u0005J\b\u00105\u001a\u00020!H\u0016J\b\u00106\u001a\u00020\u0005H\u0016J\b\u00107\u001a\u00020!H\u0016J\b\u00108\u001a\u00020!H\u0016J\b\u00109\u001a\u00020!H\u0016J\b\u0010:\u001a\u00020!H\u0016J\u0010\u0010;\u001a\u00020!2\u0006\u0010<\u001a\u00020\u0005H\u0002J\u0010\u0010=\u001a\u00020!2\u0006\u0010/\u001a\u00020\fH\u0002J\u0010\u0010>\u001a\u00020!2\u0006\u0010/\u001a\u00020\fH\u0002J\b\u0010?\u001a\u00020!H\u0016J\b\u0010@\u001a\u00020!H\u0002J\u001a\u0010A\u001a\u00020\u001d2\b\u0010B\u001a\u0004\u0018\u00010\u001d2\u0006\u0010C\u001a\u00020\u001dH\u0002J&\u0010D\u001a\u00020!2\b\b\u0002\u00100\u001a\u00020$2\b\b\u0002\u00101\u001a\u00020\n2\b\b\u0002\u00102\u001a\u00020\u0005H\u0002J\b\u0010E\u001a\u00020!H\u0016J\b\u0010F\u001a\u00020!H\u0002J\u0010\u0010G\u001a\u00020!2\u0006\u0010H\u001a\u00020\u0005H\u0016J\b\u0010I\u001a\u00020!H\u0002J\b\u0010J\u001a\u00020!H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dXD¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0004¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/tpln/evaluation/activities/EvaluationWordActivity;", "Lcom/tpln/evaluation/activities/EvaluationBaseActivity;", "Lcom/tpln/evaluation/databinding/ActivityEvaluationWordBinding;", "()V", "isCanAnswer", "", "isCurrentPlayNotify", "mAdapter", "Lcom/tpln/evaluation/adapter/EvaluationWordsAdapter;", "mCountTime", "", "mCurrentData", "Lcom/tpln/evaluation/output/ReviewsWordsOutput;", "mCurrentTime", "mData", "Lcom/tpln/evaluation/output/WordQuestionOutput;", "mExitResult", "Lcom/tpln/evaluation/output/UploadExitResult;", "mLastLottieAnimationView", "Lcom/airbnb/lottie/LottieAnimationView;", "mViewModel", "Lcom/tpln/evaluation/viewmodels/EvaluationViewModel;", "getMViewModel", "()Lcom/tpln/evaluation/viewmodels/EvaluationViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "timeKey", "", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "answerWords", "", "view", "chooseId", "", "backSureClick", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkAnswer", "doNext", "getLayoutId", "initArgus", "initData", "initMediaPlayer", "initMockData", "data", "currentIndex", "currentTime", "isExitResult", "initObserve", "initRealData", "initView", "isKeepScreenOn", "leaveActivity", "onScreenOff", "onScreenOn", "pauseStatue", "playAnswerAudio", "isRight", "questionImages", "questionWords", "reEvaluation", "reEvaluationOpen", "replaceChooseName", "name", "key", "resetQuestion", "resumeStatue", "showNextQuestion", "showNoNet", "isShowDialog", "startRecordTime", "stopRecordTime", "evaluation_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: EvaluationWordActivity.kt */
public final class EvaluationWordActivity extends EvaluationBaseActivity<ActivityEvaluationWordBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean isCanAnswer;
    private boolean isCurrentPlayNotify;
    @Nullable
    private EvaluationWordsAdapter mAdapter;
    private long mCountTime;
    @Nullable
    private ReviewsWordsOutput mCurrentData;
    private volatile long mCurrentTime;
    @Nullable
    private WordQuestionOutput mData;
    @Nullable
    private UploadExitResult mExitResult;
    @Nullable
    private LottieAnimationView mLastLottieAnimationView;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private MediaPlayerUtil mediaPlayerUtil;
    @NotNull
    private final String timeKey;
    @NotNull
    private final TimingObserver timingObserver;

    public static /* synthetic */ void a(EvaluationWordActivity evaluationWordActivity, WordQuestionOutput wordQuestionOutput) {
    }

    public static final /* synthetic */ void access$answerWords(EvaluationWordActivity evaluationWordActivity, LottieAnimationView lottieAnimationView, int i) {
    }

    public static final /* synthetic */ void access$reEvaluationOpen(EvaluationWordActivity evaluationWordActivity) {
    }

    public static final /* synthetic */ void access$setCanAnswer$p(EvaluationWordActivity evaluationWordActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMCurrentTime$p(EvaluationWordActivity evaluationWordActivity, long j) {
    }

    public static final /* synthetic */ void access$setMData$p(EvaluationWordActivity evaluationWordActivity, WordQuestionOutput wordQuestionOutput) {
    }

    public static final /* synthetic */ void access$stopRecordTime(EvaluationWordActivity evaluationWordActivity) {
    }

    private final void answerWords(LottieAnimationView lottieAnimationView, int i) {
    }

    public static /* synthetic */ void b(EvaluationWordActivity evaluationWordActivity, WordQuestionOutput wordQuestionOutput) {
    }

    public static /* synthetic */ void c(EvaluationWordActivity evaluationWordActivity, String str) {
    }

    private final boolean checkAnswer(int i) {
        return false;
    }

    private final EvaluationViewModel getMViewModel() {
        return null;
    }

    private final void initMediaPlayer() {
    }

    public static /* synthetic */ void initMockData$default(EvaluationWordActivity evaluationWordActivity, WordQuestionOutput wordQuestionOutput, int i, long j, boolean z, int i2, Object obj) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m248initObserve$lambda-6(EvaluationWordActivity evaluationWordActivity, String str) {
    }

    /* renamed from: initObserve$lambda-7 */
    private static final void m249initObserve$lambda-7(EvaluationWordActivity evaluationWordActivity, WordQuestionOutput wordQuestionOutput) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m250initObserve$lambda-8(EvaluationWordActivity evaluationWordActivity, WordQuestionOutput wordQuestionOutput) {
    }

    public static /* synthetic */ void initRealData$default(EvaluationWordActivity evaluationWordActivity, WordQuestionOutput wordQuestionOutput, int i, long j, boolean z, int i2, Object obj) {
    }

    private final void playAnswerAudio(boolean z) {
    }

    private final void questionImages(ReviewsWordsOutput reviewsWordsOutput) {
    }

    private final void questionWords(ReviewsWordsOutput reviewsWordsOutput) {
    }

    private final void reEvaluationOpen() {
    }

    private final String replaceChooseName(String str, String str2) {
        return null;
    }

    private final void resetQuestion(int i, long j, boolean z) {
    }

    static /* synthetic */ void resetQuestion$default(EvaluationWordActivity evaluationWordActivity, int i, long j, boolean z, int i2, Object obj) {
    }

    private final void showNextQuestion() {
    }

    private final void startRecordTime() {
    }

    private final void stopRecordTime() {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public void backSureClick() {
    }

    @Nullable
    public BaseViewModel bindVm() {
        return null;
    }

    public void doNext() {
    }

    public int getLayoutId() {
        return 0;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public final void initMockData(@Nullable WordQuestionOutput wordQuestionOutput, int i, long j, boolean z) {
    }

    public void initObserve() {
    }

    public final void initRealData(@Nullable WordQuestionOutput wordQuestionOutput, int i, long j, boolean z) {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public void leaveActivity() {
    }

    public void onScreenOff() {
    }

    public void onScreenOn() {
    }

    public void pauseStatue() {
    }

    public void reEvaluation() {
    }

    public void resumeStatue() {
    }

    public void showNoNet(boolean z) {
    }
}