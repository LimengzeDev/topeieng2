package com.tpln.sprint.activity;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.utils.ScreenStatusListener;
import com.tpln.core.utils.timing.TimingObserver;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.QuestionEntity;
import com.tpln.question.entity.ReciteQuestionEntity;
import com.tpln.sprint.bean.SprintUpdateReturnBean;
import com.tpln.sprint.databinding.SprintReciteActivityLayoutBinding;
import com.tpln.sprint.viewmodel.SprintReciteTrainModel;
import com.tpln.view.dialog.LoadingDialog;
import com.tpln.xsengine.interfaces.TPXsEngineListener;
import java.text.SimpleDateFormat;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u00107\u001a\u000208H\u0002J\b\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\fH\u0016J\b\u0010<\u001a\u00020\fH\u0002J\b\u0010=\u001a\u000208H\u0016J\b\u0010>\u001a\u000208H\u0017J\b\u0010?\u001a\u000208H\u0016J\b\u0010@\u001a\u000208H\u0002J\b\u0010A\u001a\u000208H\u0016J\b\u0010B\u001a\u00020\bH\u0016J\b\u0010C\u001a\u00020#H\u0016J\b\u0010D\u001a\u00020\bH\u0002J\b\u0010E\u001a\u000208H\u0014J\u001a\u0010F\u001a\u00020\b2\u0006\u0010G\u001a\u00020\f2\b\u0010H\u001a\u0004\u0018\u00010IH\u0016J\b\u0010J\u001a\u000208H\u0014J\b\u0010K\u001a\u000208H\u0002J\b\u0010L\u001a\u000208H\u0016J\u0012\u0010M\u001a\u0002082\b\u0010N\u001a\u0004\u0018\u00010\u0019H\u0003J\b\u0010O\u001a\u000208H\u0002J\b\u0010P\u001a\u000208H\u0002J\b\u0010Q\u001a\u000208H\u0002J\b\u0010R\u001a\u000208H\u0002J\b\u0010S\u001a\u000208H\u0002J\b\u0010T\u001a\u000208H\u0002J\b\u0010U\u001a\u000208H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u000e\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\u001e8BX\u0002¢\u0006\f\n\u0004\b!\u0010\u0017\u001a\u0004\b\u001f\u0010 R\u000e\u0010\"\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010)\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010*\u001a\u0004\u0018\u00010+X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020#X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u000200X\u000e¢\u0006\u0002\n\u0000R\u001b\u00101\u001a\u0002028BX\u0002¢\u0006\f\n\u0004\b5\u0010\u0017\u001a\u0004\b3\u00104R\u000e\u00106\u001a\u00020\fX\u000e¢\u0006\u0002\n\u0000¨\u0006V"}, d2 = {"Lcom/tpln/sprint/activity/SprintReciteActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/SprintReciteActivityLayoutBinding;", "()V", "KEY_TIMING", "", "currentReciteText", "dialogHide", "", "engineInit", "isAllmood", "isReciteLast", "", "isSettlement", "isShowDialog", "()Z", "setShowDialog", "(Z)V", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "Lkotlin/Lazy;", "mCurrentQuestion", "Lcom/tpln/question/entity/ReciteQuestionEntity;", "mIsRecord", "mQuestionEntity", "Lcom/tpln/question/entity/QuestionEntity;", "mScreenStatusListener", "Lcom/tpln/core/utils/ScreenStatusListener;", "getMScreenStatusListener", "()Lcom/tpln/core/utils/ScreenStatusListener;", "mScreenStatusListener$delegate", "mSecondCourseId", "", "mTPXsEngineListener", "Lcom/tpln/xsengine/interfaces/TPXsEngineListener;", "maxParagraph", "questionId", "receiveCallBack", "sentenceNum", "simpleDateFormat", "Ljava/text/SimpleDateFormat;", "startTime", "sumTime", "time", "timingObserver", "Lcom/tpln/core/utils/timing/TimingObserver;", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintReciteTrainModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintReciteTrainModel;", "viewModel$delegate", "wordNumber", "backDialogShow", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getReciteType", "initArgus", "initData", "initObserve", "initV2", "initView", "isKeepScreenOn", "keepScreenOnSpaceTime", "notQuestion", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "recite", "resumeRemoteData", "showCurrentRecite", "reciteQuestionEntity", "showNextLevelDialog", "showNextLevelDialogV2", "showNotPassDialog", "showPassNextParagraphDialog", "startTimer", "stopTimer", "stopXsEngineOutResult", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "i冲刺 背诵界面", path = "/sprint/recite")
/* compiled from: SprintReciteActivity.kt */
public final class SprintReciteActivity extends UiStateActivity<SprintReciteActivityLayoutBinding> {
    @NotNull
    private final String KEY_TIMING;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String currentReciteText;
    private boolean dialogHide;
    private boolean engineInit;
    private boolean isAllmood;
    private int isReciteLast;
    private int isSettlement;
    private boolean isShowDialog;
    @NotNull
    private final Lazy loadingDialog$delegate;
    @Nullable
    private ReciteQuestionEntity mCurrentQuestion;
    private boolean mIsRecord;
    @Nullable
    private QuestionEntity mQuestionEntity;
    @NotNull
    private final Lazy mScreenStatusListener$delegate;
    private long mSecondCourseId;
    @NotNull
    private final TPXsEngineListener mTPXsEngineListener;
    private int maxParagraph;
    private long questionId;
    private boolean receiveCallBack;
    private int sentenceNum;
    @Nullable
    private SimpleDateFormat simpleDateFormat;
    private long startTime;
    private long sumTime;
    private long time;
    @NotNull
    private TimingObserver timingObserver;
    @NotNull
    private final Lazy viewModel$delegate;
    private int wordNumber;

    public static /* synthetic */ void a(SprintReciteActivity sprintReciteActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    public static final /* synthetic */ void access$backDialogShow(SprintReciteActivity sprintReciteActivity) {
    }

    public static final /* synthetic */ void access$initV2(SprintReciteActivity sprintReciteActivity) {
    }

    public static final /* synthetic */ void access$recite(SprintReciteActivity sprintReciteActivity) {
    }

    public static final /* synthetic */ void access$setAllmood$p(SprintReciteActivity sprintReciteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setDialogHide$p(SprintReciteActivity sprintReciteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setEngineInit$p(SprintReciteActivity sprintReciteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMIsRecord$p(SprintReciteActivity sprintReciteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setReceiveCallBack$p(SprintReciteActivity sprintReciteActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setReciteLast$p(SprintReciteActivity sprintReciteActivity, int i) {
    }

    public static final /* synthetic */ void access$setSettlement$p(SprintReciteActivity sprintReciteActivity, int i) {
    }

    public static final /* synthetic */ void access$setStartTime$p(SprintReciteActivity sprintReciteActivity, long j) {
    }

    public static final /* synthetic */ void access$setTime$p(SprintReciteActivity sprintReciteActivity, long j) {
    }

    public static final /* synthetic */ void access$showNotPassDialog(SprintReciteActivity sprintReciteActivity) {
    }

    public static final /* synthetic */ void access$startTimer(SprintReciteActivity sprintReciteActivity) {
    }

    public static final /* synthetic */ void access$stopTimer(SprintReciteActivity sprintReciteActivity) {
    }

    public static final /* synthetic */ void access$stopXsEngineOutResult(SprintReciteActivity sprintReciteActivity) {
    }

    public static /* synthetic */ void b(Boolean bool, SprintReciteActivity sprintReciteActivity) {
    }

    private final void backDialogShow() {
    }

    public static /* synthetic */ void c(SprintReciteActivity sprintReciteActivity, Boolean bool) {
    }

    private final LoadingDialog getLoadingDialog() {
        return null;
    }

    private final ScreenStatusListener getMScreenStatusListener() {
        return null;
    }

    private final int getReciteType() {
        return 0;
    }

    private final SprintReciteTrainModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m572initObserve$lambda-6(SprintReciteActivity sprintReciteActivity, SprintUpdateReturnBean sprintUpdateReturnBean) {
    }

    /* renamed from: initObserve$lambda-8 */
    private static final void m573initObserve$lambda-8(SprintReciteActivity sprintReciteActivity, Boolean bool) {
    }

    /* renamed from: initObserve$lambda-8$lambda-7 */
    private static final void m574initObserve$lambda-8$lambda-7(Boolean bool, SprintReciteActivity sprintReciteActivity) {
    }

    private final void initV2() {
    }

    private final boolean notQuestion() {
        return false;
    }

    private final void recite() {
    }

    @SuppressLint({"SimpleDateFormat"})
    private final void showCurrentRecite(ReciteQuestionEntity reciteQuestionEntity) {
    }

    private final void showNextLevelDialog() {
    }

    private final void showNextLevelDialogV2() {
    }

    private final void showNotPassDialog() {
    }

    private final void showPassNextParagraphDialog() {
    }

    private final void startTimer() {
    }

    private final void stopTimer() {
    }

    private final void stopXsEngineOutResult() {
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

    public void initArgus() {
    }

    @SuppressLint({"SimpleDateFormat"})
    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isKeepScreenOn() {
        return true;
    }

    public final boolean isShowDialog() {
        return false;
    }

    public long keepScreenOnSpaceTime() {
        return 0;
    }

    protected void onDestroy() {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }

    protected void onPause() {
    }

    public void resumeRemoteData() {
    }

    public final void setShowDialog(boolean z) {
    }
}