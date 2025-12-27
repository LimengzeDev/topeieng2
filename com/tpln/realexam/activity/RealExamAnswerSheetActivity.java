package com.tpln.realexam.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.PaperEntity;
import com.tpln.realexam.bean.AnswerSheetBean;
import com.tpln.realexam.bean.QuestionListBean;
import com.tpln.realexam.databinding.RealexamAnswerSheetActivityLayoutBinding;
import com.tpln.realexam.databinding.RealexamItemAnswerSheetBinding;
import com.tpln.realexam.global.RealExamType;
import com.tpln.realexam.view.XCFlowLayout;
import com.tpln.realexam.viewmodel.RealExamAnswerSheetViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "真题答题卡界面", path = "/realexam/answersheet")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u001e\u001a\u0004\u0018\u00010\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u0011H\u0016J\u000f\u0010#\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0002\u0010$J\b\u0010%\u001a\u00020!H\u0016J \u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0003J\b\u0010,\u001a\u00020!H\u0016J\b\u0010-\u001a\u00020!H\u0016J\b\u0010.\u001a\u00020!H\u0016J\b\u0010/\u001a\u00020!H\u0014J\b\u00100\u001a\u00020!H\u0014R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R*\u0010\u0014\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r0\u0015j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\r`\u0016X\u000e¢\u0006\u0002\n\u0000R*\u0010\u0017\u001a\u001e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00110\u0015j\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u0011`\u0016X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001b\u0010\u001c¨\u00061"}, d2 = {"Lcom/tpln/realexam/activity/RealExamAnswerSheetActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/RealexamAnswerSheetActivityLayoutBinding;", "()V", "answerSheetAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/realexam/bean/AnswerSheetBean;", "Lcom/tpln/realexam/databinding/RealexamItemAnswerSheetBinding;", "getAnswerSheetAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "answerSheetAdapter$delegate", "Lkotlin/Lazy;", "brand", "", "kotlin.jvm.PlatformType", "enterQuestionType", "index", "", "paperEntity", "Lcom/tpln/question/entity/PaperEntity;", "questionItemMap", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "sheetItemMap", "typeStatus", "viewModel", "Lcom/tpln/realexam/viewmodel/RealExamAnswerSheetViewModel;", "getViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamAnswerSheetViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "dealMapData", "", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "initChildViews", "realExamItemAnswerSheetXc", "Lcom/tpln/realexam/view/XCFlowLayout;", "questionList", "", "Lcom/tpln/realexam/bean/QuestionListBean;", "initData", "initObserve", "initView", "onPause", "onResume", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: RealExamAnswerSheetActivity.kt */
public final class RealExamAnswerSheetActivity extends UiStateActivity<RealexamAnswerSheetActivityLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy answerSheetAdapter$delegate;
    private final String brand;
    @NotNull
    private String enterQuestionType;
    private int index;
    @Nullable
    private PaperEntity paperEntity;
    @NotNull
    private HashMap<Integer, String> questionItemMap;
    @NotNull
    private HashMap<Integer, Integer> sheetItemMap;
    private int typeStatus;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    /* compiled from: RealExamAnswerSheetActivity.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RealExamType.values().length];
            iArr[RealExamType.IELTS.ordinal()] = 1;
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final /* synthetic */ void access$dealMapData(RealExamAnswerSheetActivity realExamAnswerSheetActivity) {
    }

    public static final /* synthetic */ void access$initChildViews(RealExamAnswerSheetActivity realExamAnswerSheetActivity, XCFlowLayout xCFlowLayout, List list) {
    }

    public static final /* synthetic */ void access$setPaperEntity$p(RealExamAnswerSheetActivity realExamAnswerSheetActivity, PaperEntity paperEntity) {
    }

    private final void dealMapData() {
    }

    private final BaseRVSimpleAdapter<AnswerSheetBean, RealexamItemAnswerSheetBinding> getAnswerSheetAdapter() {
        return null;
    }

    private final RealExamAnswerSheetViewModel getViewModel() {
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

    protected void onPause() {
    }

    protected void onResume() {
    }
}