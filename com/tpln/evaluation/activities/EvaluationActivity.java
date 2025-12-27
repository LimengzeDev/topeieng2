package com.tpln.evaluation.activities;

import android.annotation.SuppressLint;
import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.utils.mediaplayer.MediaPlayerUtil;
import com.tpln.evaluation.databinding.ActivityEvaluationBinding;
import com.tpln.evaluation.output.UploadExitResult;
import com.tpln.evaluation.viewmodels.EvaluationViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0002J\n\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0012H\u0002J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0012H\u0016J\b\u0010\u0019\u001a\u00020\u0012H\u0016J\b\u0010\u001a\u001a\u00020\u0012H\u0016J\b\u0010\u001b\u001a\u00020\u0012H\u0017J\b\u0010\u001c\u001a\u00020\u0007H\u0002J\b\u0010\u001d\u001a\u00020\u0012H\u0014J\u001a\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00052\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J\b\u0010\"\u001a\u00020\u0012H\u0014J\b\u0010#\u001a\u00020\u0012H\u0014J\u0012\u0010$\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\u0012\u0010'\u001a\u00020\u00122\b\u0010%\u001a\u0004\u0018\u00010&H\u0002J\b\u0010(\u001a\u00020\u0012H\u0002J\b\u0010)\u001a\u00020\u0012H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\t\u001a\u00020\n8BX\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/tpln/evaluation/activities/EvaluationActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/evaluation/databinding/ActivityEvaluationBinding;", "()V", "isFirstEvaluation", "", "isFirstOpen", "", "isHidden", "mViewModel", "Lcom/tpln/evaluation/viewmodels/EvaluationViewModel;", "getMViewModel", "()Lcom/tpln/evaluation/viewmodels/EvaluationViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "mediaPlayerUtil", "Lcom/tpln/core/utils/mediaplayer/MediaPlayerUtil;", "audioPlay", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "controlAudio", "exit", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "isFirst", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onPause", "onResume", "openEvaluationDialog", "uploadExitResult", "Lcom/tpln/evaluation/output/UploadExitResult;", "openEvaluationWord", "pauseAudio", "startEvaluation", "evaluation_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "测评路由path", path = "/route_path_evaluation/evaluation")
/* compiled from: EvaluationActivity.kt */
public final class EvaluationActivity extends UiStateActivity<ActivityEvaluationBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int isFirstEvaluation;
    private boolean isFirstOpen;
    private boolean isHidden;
    @NotNull
    private final Lazy mViewModel$delegate;
    @NotNull
    private MediaPlayerUtil mediaPlayerUtil;

    public static /* synthetic */ void a(EvaluationActivity evaluationActivity) {
    }

    public static final /* synthetic */ void access$controlAudio(EvaluationActivity evaluationActivity) {
    }

    public static final /* synthetic */ void access$exit(EvaluationActivity evaluationActivity) {
    }

    public static final /* synthetic */ void access$openEvaluationDialog(EvaluationActivity evaluationActivity, UploadExitResult uploadExitResult) {
    }

    public static final /* synthetic */ void access$openEvaluationWord(EvaluationActivity evaluationActivity, UploadExitResult uploadExitResult) {
    }

    public static final /* synthetic */ void access$pauseAudio(EvaluationActivity evaluationActivity) {
    }

    public static final /* synthetic */ void access$startEvaluation(EvaluationActivity evaluationActivity) {
    }

    private final void audioPlay() {
    }

    private final void controlAudio() {
    }

    private final void exit() {
    }

    private final EvaluationViewModel getMViewModel() {
        return null;
    }

    private final boolean isFirst() {
        return false;
    }

    private final void openEvaluationDialog(UploadExitResult uploadExitResult) {
    }

    private final void openEvaluationWord(UploadExitResult uploadExitResult) {
    }

    private final void pauseAudio() {
    }

    /* renamed from: pauseAudio$lambda-5 */
    private static final void m245pauseAudio$lambda-5(EvaluationActivity evaluationActivity) {
    }

    private final void startEvaluation() {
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

    @SuppressLint({"SetTextI18n"})
    public void initView() {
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
}