package com.tpln.module.errorsub.error;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.module.errorsub.adapter.QuestionAdapter;
import com.tpln.module.errorsub.bean.ErrorQuestionEntity;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.Result;
import com.tpln.refactor.databinding.ActivityErrorSubmitBinding;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\u0014\u0010\u0014\u001a\u00020\u00052\n\u0010\u0015\u001a\u0006\u0012\u0002\b\u00030\u0016H\u0002J\b\u0010\u0017\u001a\u00020\u0011H\u0016J\b\u0010\u0018\u001a\u00020\u0011H\u0016J\b\u0010\u0019\u001a\u00020\u0011H\u0016J\b\u0010\u001a\u001a\u00020\u0011H\u0002J\b\u0010\u001b\u001a\u00020\u0011H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\b\u001a\u00020\t8BX\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000b¨\u0006\u001c"}, d2 = {"Lcom/tpln/module/errorsub/error/ErrorQuestionFeedbackActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/refactor/databinding/ActivityErrorSubmitBinding;", "()V", "enterType", "", "mAdapter", "Lcom/tpln/module/errorsub/adapter/QuestionAdapter;", "mViewModel", "Lcom/tpln/module/errorsub/error/ErrorQuestionFeedbackViewModel;", "getMViewModel", "()Lcom/tpln/module/errorsub/error/ErrorQuestionFeedbackViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "doSubmit", "", "getLayoutId", "", "getMessage", "result", "Lcom/tpln/network/entity/Result;", "initArgus", "initData", "initObserve", "initQuestionData", "initView", "refactor_tclRelease"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "纠错页面", path = "/error/activity")
/* compiled from: ErrorQuestionFeedbackActivity.kt */
public final class ErrorQuestionFeedbackActivity extends UiStateActivity<ActivityErrorSubmitBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private String enterType;
    @Nullable
    private QuestionAdapter mAdapter;
    @NotNull
    private final Lazy mViewModel$delegate;

    public static /* synthetic */ void a(ErrorQuestionFeedbackActivity errorQuestionFeedbackActivity, BaseModel baseModel) {
    }

    public static final /* synthetic */ void access$doSubmit(ErrorQuestionFeedbackActivity errorQuestionFeedbackActivity) {
    }

    public static /* synthetic */ void b(ErrorQuestionFeedbackActivity errorQuestionFeedbackActivity, ErrorQuestionEntity errorQuestionEntity) {
    }

    private final void doSubmit() {
    }

    private final ErrorQuestionFeedbackViewModel getMViewModel() {
        return null;
    }

    private final String getMessage(Result<?> result) {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m407initObserve$lambda-0(ErrorQuestionFeedbackActivity errorQuestionFeedbackActivity, BaseModel baseModel) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m408initObserve$lambda-3(ErrorQuestionFeedbackActivity errorQuestionFeedbackActivity, ErrorQuestionEntity errorQuestionEntity) {
    }

    private final void initQuestionData() {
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

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }
}