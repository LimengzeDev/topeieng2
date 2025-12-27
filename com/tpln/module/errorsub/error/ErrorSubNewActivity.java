package com.tpln.module.errorsub.error;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.module.errorsub.bean.ErrorQuestionEntity;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.BaseModel;
import com.tpln.refactor.databinding.ActivityErrorSubmitNewBinding;
import com.tpln.refactor.databinding.ItemErrorQuestionBinding;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010$\u001a\u00020%H\u0016J\b\u0010&\u001a\u00020'H\u0002J\b\u0010(\u001a\u00020\u001fH\u0016J\b\u0010)\u001a\u00020'H\u0016J\b\u0010*\u001a\u00020'H\u0016J\b\u0010+\u001a\u00020'H\u0016J\u0010\u0010,\u001a\u00020'2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\b\"\u0004\b\t\u0010\nR\u0012\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0019X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001a\u0010\u001e\u001a\u00020\u001fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006-"}, d2 = {"Lcom/tpln/module/errorsub/error/ErrorSubNewActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityErrorSubmitNewBinding;", "()V", "answer", "", "isOpenQuestion", "", "()Z", "setOpenQuestion", "(Z)V", "listeningId", "mViewModel", "Lcom/tpln/module/errorsub/error/ErrorQuestionFeedbackViewModel;", "getMViewModel", "()Lcom/tpln/module/errorsub/error/ErrorQuestionFeedbackViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "questionDataBean", "Lcom/tpln/module/errorsub/bean/ErrorQuestionEntity;", "getQuestionDataBean", "()Lcom/tpln/module/errorsub/bean/ErrorQuestionEntity;", "setQuestionDataBean", "(Lcom/tpln/module/errorsub/bean/ErrorQuestionEntity;)V", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "getRecyclerView", "()Landroidx/recyclerview/widget/RecyclerView;", "setRecyclerView", "(Landroidx/recyclerview/widget/RecyclerView;)V", "selectIndex", "", "getSelectIndex", "()I", "setSelectIndex", "(I)V", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "doSubmit", "", "getLayoutId", "initData", "initObserve", "initView", "operatorOpenQuestion", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "纠错页面", path = "/error/activity_error_new")
/* compiled from: ErrorSubNewActivity.kt */
public final class ErrorSubNewActivity extends UiStateActivity<ActivityErrorSubmitNewBinding> {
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
    @Nullable
    private ErrorQuestionEntity questionDataBean;
    @Nullable
    private RecyclerView recyclerView;
    private int selectIndex;

    public static /* synthetic */ void a(ErrorSubNewActivity errorSubNewActivity, View view) {
    }

    public static final /* synthetic */ void access$setAnswer$p(ErrorSubNewActivity errorSubNewActivity, String str) {
    }

    public static /* synthetic */ void b(ErrorSubNewActivity errorSubNewActivity, View view) {
    }

    public static /* synthetic */ void c(ErrorSubNewActivity errorSubNewActivity, ErrorQuestionEntity errorQuestionEntity) {
    }

    public static /* synthetic */ void d(ErrorSubNewActivity errorSubNewActivity, View view) {
    }

    private final void doSubmit() {
    }

    public static /* synthetic */ void e(ErrorSubNewActivity errorSubNewActivity, ItemErrorQuestionBinding itemErrorQuestionBinding, View view) {
    }

    public static /* synthetic */ void f(ErrorSubNewActivity errorSubNewActivity, BaseModel baseModel) {
    }

    private final ErrorQuestionFeedbackViewModel getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-5 */
    private static final void m409initObserve$lambda-5(ErrorSubNewActivity errorSubNewActivity, ErrorQuestionEntity errorQuestionEntity) {
    }

    /* renamed from: initObserve$lambda-5$lambda-1 */
    private static final void m410initObserve$lambda-5$lambda-1(ErrorSubNewActivity errorSubNewActivity, View view) {
    }

    /* renamed from: initObserve$lambda-5$lambda-4$lambda-3 */
    private static final void m411initObserve$lambda-5$lambda-4$lambda-3(ErrorSubNewActivity errorSubNewActivity, ItemErrorQuestionBinding itemErrorQuestionBinding, View view) {
    }

    /* renamed from: initObserve$lambda-6 */
    private static final void m412initObserve$lambda-6(ErrorSubNewActivity errorSubNewActivity, BaseModel baseModel) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-7 */
    private static final void m413initView$lambda-7(ErrorSubNewActivity errorSubNewActivity, View view) {
    }

    @SensorsDataInstrumented
    /* renamed from: initView$lambda-8 */
    private static final void m414initView$lambda-8(ErrorSubNewActivity errorSubNewActivity, View view) {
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

    @Nullable
    public final ErrorQuestionEntity getQuestionDataBean() {
        return null;
    }

    @Nullable
    public final RecyclerView getRecyclerView() {
        return null;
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

    public final void setOpenQuestion(boolean z) {
    }

    public final void setQuestionDataBean(@Nullable ErrorQuestionEntity errorQuestionEntity) {
    }

    public final void setRecyclerView(@Nullable RecyclerView recyclerView) {
    }

    public final void setSelectIndex(int i) {
    }
}