package com.tpln.realexam.mba.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.PaperEntity;
import com.tpln.realexam.bean.AnswerSheetBean;
import com.tpln.realexam.bean.QuestionListBean;
import com.tpln.realexam.databinding.RealexamItemResultBinding;
import com.tpln.realexam.databinding.TpRealexamMbaResultActivityLayoutBinding;
import com.tpln.realexam.view.XCFlowLayout;
import com.tpln.realexam.viewmodel.RealExamHistoryViewModel;
import com.tpln.realexam.viewmodel.RealExamResultViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020\u0015H\u0016J\u000f\u0010!\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0002\u0010\"J\b\u0010#\u001a\u00020$H\u0016J \u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'2\u000e\u0010(\u001a\n\u0012\u0004\u0012\u00020*\u0018\u00010)H\u0003J\b\u0010+\u001a\u00020$H\u0016J\b\u0010,\u001a\u00020$H\u0016J\b\u0010-\u001a\u00020$H\u0016J\b\u0010.\u001a\u00020$H\u0014R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u000f\u001a\u00020\u00108BX\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u000b\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0014\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0015X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001b\u0010\u001c¨\u0006/"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamMbaResultActivityLayoutBinding;", "()V", "answerSheetAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/realexam/bean/AnswerSheetBean;", "Lcom/tpln/realexam/databinding/RealexamItemResultBinding;", "getAnswerSheetAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "answerSheetAdapter$delegate", "Lkotlin/Lazy;", "brand", "", "kotlin.jvm.PlatformType", "historyViewModel", "Lcom/tpln/realexam/viewmodel/RealExamHistoryViewModel;", "getHistoryViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamHistoryViewModel;", "historyViewModel$delegate", "index", "", "paperEntity", "Lcom/tpln/question/entity/PaperEntity;", "typeStatus", "viewModel", "Lcom/tpln/realexam/viewmodel/RealExamResultViewModel;", "getViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamResultViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "", "initChildViews", "realExamItemAnswerSheetXc", "Lcom/tpln/realexam/view/XCFlowLayout;", "questionList", "", "Lcom/tpln/realexam/bean/QuestionListBean;", "initData", "initObserve", "initView", "onDestroy", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "MBA真题报告结果界面", path = "/mbarealexam/result")
/* compiled from: MbaRealExamResultActivity.kt */
public final class MbaRealExamResultActivity extends UiStateActivity<TpRealexamMbaResultActivityLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy answerSheetAdapter$delegate;
    private final String brand;
    @NotNull
    private final Lazy historyViewModel$delegate;
    private int index;
    @Nullable
    private PaperEntity paperEntity;
    private int typeStatus;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$initChildViews(MbaRealExamResultActivity mbaRealExamResultActivity, XCFlowLayout xCFlowLayout, List list) {
    }

    public static final /* synthetic */ void access$setPaperEntity$p(MbaRealExamResultActivity mbaRealExamResultActivity, PaperEntity paperEntity) {
    }

    private final BaseRVSimpleAdapter<AnswerSheetBean, RealexamItemResultBinding> getAnswerSheetAdapter() {
        return null;
    }

    private final RealExamHistoryViewModel getHistoryViewModel() {
        return null;
    }

    private final RealExamResultViewModel getViewModel() {
        return null;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final void initChildViews(XCFlowLayout xCFlowLayout, List<QuestionListBean> list) {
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

    @Nullable
    public Integer getStatusColor() {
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

    protected void onDestroy() {
    }
}