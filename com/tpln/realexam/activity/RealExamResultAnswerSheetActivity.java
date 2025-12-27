package com.tpln.realexam.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.realexam.bean.AnswerSheetBean;
import com.tpln.realexam.bean.QuestionListBean;
import com.tpln.realexam.databinding.RealexamAnswerSheetActivityLayoutBinding;
import com.tpln.realexam.databinding.RealexamItemAnswerSheetBinding;
import com.tpln.realexam.view.XCFlowLayout;
import com.tpln.realexam.viewmodel.RealExamResultViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0002\u0010\u001aJ\b\u0010\u001b\u001a\u00020\u001cH\u0016J(\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001f2\u000e\u0010 \u001a\n\u0012\u0004\u0012\u00020\"\u0018\u00010!2\u0006\u0010#\u001a\u00020\u0010H\u0003J\b\u0010$\u001a\u00020\u001cH\u0016J\b\u0010%\u001a\u00020\u001cH\u0016J\b\u0010&\u001a\u00020\u001cH\u0016R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0011\u001a\u00020\u00128BX\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014¨\u0006'"}, d2 = {"Lcom/tpln/realexam/activity/RealExamResultAnswerSheetActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/RealexamAnswerSheetActivityLayoutBinding;", "()V", "answerSheetAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/realexam/bean/AnswerSheetBean;", "Lcom/tpln/realexam/databinding/RealexamItemAnswerSheetBinding;", "getAnswerSheetAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "answerSheetAdapter$delegate", "Lkotlin/Lazy;", "brand", "", "kotlin.jvm.PlatformType", "index", "", "viewModel", "Lcom/tpln/realexam/viewmodel/RealExamResultViewModel;", "getViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamResultViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "", "initChildViews", "realExamItemAnswerSheetXc", "Lcom/tpln/realexam/view/XCFlowLayout;", "questionList", "", "Lcom/tpln/realexam/bean/QuestionListBean;", "position", "initData", "initObserve", "initView", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "真题结果页答题卡界面", path = "/realexam/resultanswersheet")
/* compiled from: RealExamResultAnswerSheetActivity.kt */
public final class RealExamResultAnswerSheetActivity extends UiStateActivity<RealexamAnswerSheetActivityLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy answerSheetAdapter$delegate;
    private final String brand;
    private int index;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$initChildViews(RealExamResultAnswerSheetActivity realExamResultAnswerSheetActivity, XCFlowLayout xCFlowLayout, List list, int i) {
    }

    private final BaseRVSimpleAdapter<AnswerSheetBean, RealexamItemAnswerSheetBinding> getAnswerSheetAdapter() {
        return null;
    }

    private final RealExamResultViewModel getViewModel() {
        return null;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final void initChildViews(XCFlowLayout xCFlowLayout, List<QuestionListBean> list, int i) {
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
}