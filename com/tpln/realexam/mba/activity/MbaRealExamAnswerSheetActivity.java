package com.tpln.realexam.mba.activity;

import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.PaperEntity;
import com.tpln.realexam.bean.AnswerSheetBean;
import com.tpln.realexam.bean.QuestionListBean;
import com.tpln.realexam.databinding.RealexamItemAnswerSheetBinding;
import com.tpln.realexam.databinding.TpRealexamMbaActivityAnswerSheetBinding;
import com.tpln.realexam.mba.viewmodel.MbaRealExamAnswerSheetViewModel;
import com.tpln.realexam.view.XCFlowLayout;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "MBA真题答题卡界面", path = "/mbarealexam/answersheet")
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u00011B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u001f\u001a\u00020 H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\r\u0010\"\u001a\u00020\u0010H\u0016¢\u0006\u0002\u0010#J\b\u0010$\u001a\u00020%H\u0016J \u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020(2\u000e\u0010)\u001a\n\u0012\u0004\u0012\u00020+\u0018\u00010*H\u0003J\b\u0010,\u001a\u00020%H\u0016J\b\u0010-\u001a\u00020%H\u0016J\b\u0010.\u001a\u00020%H\u0016J\b\u0010/\u001a\u00020%H\u0014J\b\u00100\u001a\u00020%H\u0014R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0016\u0010\f\u001a\n \u000e*\u0004\u0018\u00010\r0\rX\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0011\u001a\u00020\u0012X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0018X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0010X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001a\u001a\u00020\u001b8BX\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u000b\u001a\u0004\b\u001c\u0010\u001d¨\u00062"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamAnswerSheetActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamMbaActivityAnswerSheetBinding;", "()V", "answerSheetAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/realexam/bean/AnswerSheetBean;", "Lcom/tpln/realexam/databinding/RealexamItemAnswerSheetBinding;", "getAnswerSheetAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "answerSheetAdapter$delegate", "Lkotlin/Lazy;", "brand", "", "kotlin.jvm.PlatformType", "index", "", "mHasClickSubmit", "", "getMHasClickSubmit", "()Z", "setMHasClickSubmit", "(Z)V", "paperEntity", "Lcom/tpln/question/entity/PaperEntity;", "typeStatus", "viewModel", "Lcom/tpln/realexam/mba/viewmodel/MbaRealExamAnswerSheetViewModel;", "getViewModel", "()Lcom/tpln/realexam/mba/viewmodel/MbaRealExamAnswerSheetViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "", "initChildViews", "realExamItemAnswerSheetXc", "Lcom/tpln/realexam/view/XCFlowLayout;", "questionList", "", "Lcom/tpln/realexam/bean/QuestionListBean;", "initData", "initObserve", "initView", "onDestroy", "onResume", "Companion", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MbaRealExamAnswerSheetActivity.kt */
public final class MbaRealExamAnswerSheetActivity extends UiStateActivity<TpRealexamMbaActivityAnswerSheetBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    @NotNull
    public static final String TYPE_STATUS = "AnswerSheet_typeStatus";
    public static final int TYPE_STATUS_VALUE1 = 1;
    public static final int TYPE_STATUS_VALUE2 = 2;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy answerSheetAdapter$delegate;
    private final String brand;
    private int index;
    private boolean mHasClickSubmit;
    @Nullable
    private PaperEntity paperEntity;
    private int typeStatus;
    @NotNull
    private final Lazy viewModel$delegate;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006XT¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamAnswerSheetActivity$Companion;", "", "()V", "TYPE_STATUS", "", "TYPE_STATUS_VALUE1", "", "TYPE_STATUS_VALUE2", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: MbaRealExamAnswerSheetActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final /* synthetic */ void access$initChildViews(MbaRealExamAnswerSheetActivity mbaRealExamAnswerSheetActivity, XCFlowLayout xCFlowLayout, List list) {
    }

    public static final /* synthetic */ void access$setPaperEntity$p(MbaRealExamAnswerSheetActivity mbaRealExamAnswerSheetActivity, PaperEntity paperEntity) {
    }

    private final BaseRVSimpleAdapter<AnswerSheetBean, RealexamItemAnswerSheetBinding> getAnswerSheetAdapter() {
        return null;
    }

    private final MbaRealExamAnswerSheetViewModel getViewModel() {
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

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    public final boolean getMHasClickSubmit() {
        return false;
    }

    @NotNull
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

    protected void onResume() {
    }

    public final void setMHasClickSubmit(boolean z) {
    }
}