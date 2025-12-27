package com.tpln.exam.listening.activity;

import android.view.View;
import android.widget.TextView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.exam.databinding.ActivityListeningResultFromIsprintBinding;
import com.tpln.exam.listening.bean.Answer;
import com.tpln.exam.listening.bean.NextCourse;
import com.tpln.exam.listening.dialog.TipsTwoBtnDialog;
import com.tpln.exam.listening.viewmodel.ListeningAnswerViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010&\u001a\u0004\u0018\u00010'H\u0016J\b\u0010(\u001a\u00020\nH\u0016J\b\u0010)\u001a\u00020*H\u0002J\b\u0010+\u001a\u00020*H\u0016J\b\u0010,\u001a\u00020*H\u0016J\b\u0010-\u001a\u00020*H\u0016J\b\u0010.\u001a\u00020*H\u0016J\b\u0010/\u001a\u00020*H\u0014J\b\u00100\u001a\u00020*H\u0014R\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u0004\u0018\u00010\fX\u000e¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n \u0012*\u0004\u0018\u00010\u00110\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0015\u001a\n \u0012*\u0004\u0018\u00010\u00160\u0016X\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001b\u001a\n \u0012*\u0004\u0018\u00010\u001c0\u001cX\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u001eX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010 \u001a\u00020!8FX\u0002¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010#¨\u00061"}, d2 = {"Lcom/tpln/exam/listening/activity/ListeningResultFromIsprintActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/exam/databinding/ActivityListeningResultFromIsprintBinding;", "()V", "answers", "", "Lcom/tpln/exam/listening/bean/Answer;", "errorDialog", "Lcom/tpln/exam/listening/dialog/TipsTwoBtnDialog;", "isAdvancedRetell", "", "isPass", "", "Ljava/lang/Boolean;", "jumpType", "", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "kotlin.jvm.PlatformType", "listenProgress", "listeningId", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "nextCourse", "Lcom/tpln/exam/listening/bean/NextCourse;", "resourcesType", "resultPram", "smartService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "tvAccuracyRate", "Landroid/widget/TextView;", "tvUseTime", "viewModel", "Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "getViewModel", "()Lcom/tpln/exam/listening/viewmodel/ListeningAnswerViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "goWhere", "", "initArgus", "initData", "initObserve", "initView", "onPause", "onResume", "exam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "听力结果页面", path = "/exam/listeningResult")
/* compiled from: ListeningResultFromIsprintActivity.kt */
public final class ListeningResultFromIsprintActivity extends UiStateActivity<ActivityListeningResultFromIsprintBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private List<Answer> answers;
    @Nullable
    private TipsTwoBtnDialog errorDialog;
    private int isAdvancedRetell;
    @Nullable
    private Boolean isPass;
    @Nullable
    private String jumpType;
    private LexiconProvider lexiconProvider;
    private int listenProgress;
    @Nullable
    private String listeningId;
    private final StatisticService mStatisticService;
    @Nullable
    private NextCourse nextCourse;
    @Nullable
    private String resourcesType;
    @Nullable
    private String resultPram;
    private final SmartGoHomeService smartService;
    @Nullable
    private TextView tvAccuracyRate;
    @Nullable
    private TextView tvUseTime;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity, Result result) {
    }

    public static final /* synthetic */ void access$goWhere(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity) {
    }

    public static final /* synthetic */ void access$setErrorDialog$p(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity, TipsTwoBtnDialog tipsTwoBtnDialog) {
    }

    public static /* synthetic */ void b(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity, Result result) {
    }

    public static /* synthetic */ void c(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity, View view) {
    }

    private final void goWhere() {
    }

    /* renamed from: initObserve$lambda-3$lambda-1 */
    private static final void m267initObserve$lambda-3$lambda-1(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-3$lambda-2 */
    private static final void m268initObserve$lambda-3$lambda-2(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity, Result result) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-5$lambda-4 */
    private static final void m269initView$lambda-5$lambda-4(ListeningResultFromIsprintActivity listeningResultFromIsprintActivity, View view) {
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