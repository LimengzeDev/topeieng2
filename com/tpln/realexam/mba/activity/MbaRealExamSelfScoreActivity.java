package com.tpln.realexam.mba.activity;

import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.network.entity.Result;
import com.tpln.question.entity.PaperEntity;
import com.tpln.question.entity.QuestionItemEntity;
import com.tpln.question.mba.adapter.MbaExamItemAdapter;
import com.tpln.question.mba.bean.CheckItemBean;
import com.tpln.question.mba.ui.CheckItemAdapter;
import com.tpln.question.mba.widget.MbaTabView;
import com.tpln.realexam.databinding.TpRealexamMbaActivitySelfscoreLayoutBinding;
import com.tpln.realexam.mba.bean.SelfRatingInfoParam;
import com.tpln.realexam.mba.viewmodel.MbaRealExamAnswerSheetViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000 \u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010%\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010J\u001a\u0004\u0018\u00010KH\u0016J\b\u0010L\u001a\u00020MH\u0002J\b\u0010N\u001a\u00020MH\u0002J\u0016\u0010O\u001a\u00020M2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\b\u0010Q\u001a\u00020MH\u0002J\b\u0010R\u001a\u00020MH\u0002J\b\u0010S\u001a\u00020\u0011H\u0016J\u0010\u0010T\u001a\u00020M2\u0006\u0010U\u001a\u00020\u0011H\u0002J\u0010\u0010V\u001a\u00020M2\u0006\u0010W\u001a\u00020@H\u0002J\r\u0010X\u001a\u00020\u0011H\u0016¢\u0006\u0002\u0010YJ\u000e\u0010Z\u001a\b\u0012\u0004\u0012\u00020\u00060\u001eH\u0002J\b\u0010[\u001a\u00020MH\u0016J\b\u0010\\\u001a\u00020MH\u0016J\b\u0010]\u001a\u00020MH\u0002J\b\u0010^\u001a\u00020MH\u0016J\u0016\u0010_\u001a\u00020M2\f\u0010P\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0002J\u0018\u0010`\u001a\u00020M2\u0006\u0010a\u001a\u00020\u00112\u0006\u0010b\u001a\u00020\u0011H\u0002J\u0010\u0010c\u001a\u00020M2\u0006\u0010a\u001a\u00020\u0011H\u0002J\b\u0010d\u001a\u00020MH\u0016J\b\u0010e\u001a\u00020MH\u0014J\u0018\u0010f\u001a\u00020M2\u0006\u0010g\u001a\u00020h2\u0006\u0010i\u001a\u00020jH\u0016J\u0018\u0010k\u001a\u00020M2\u0006\u0010W\u001a\u00020@2\u0006\u0010l\u001a\u00020\u000fH\u0002J\b\u0010m\u001a\u00020MH\u0002J\u0010\u0010n\u001a\u00020M2\u0006\u0010o\u001a\u00020\u000fH\u0002J\u0010\u0010p\u001a\u00020M2\u0006\u0010:\u001a\u00020\u0011H\u0002R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u000e\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\"\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u0015X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\"\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010\u001eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\b\"\u0004\b!\u0010\nR\u000e\u0010\"\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\fX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u000e¢\u0006\u0002\n\u0000R \u0010%\u001a\u0014\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u00050&X\u0004¢\u0006\u0002\n\u0000R\u001c\u0010'\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010,\u001a\u0004\u0018\u00010-X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001c\u00102\u001a\u0004\u0018\u000103X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0010\u00108\u001a\u0004\u0018\u000109X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010:\u001a\u00020\u0011X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010<\"\u0004\b=\u0010>R\u000e\u0010?\u001a\u00020@X\u000e¢\u0006\u0002\n\u0000R\u0017\u0010A\u001a\b\u0012\u0004\u0012\u00020-0\u0005¢\u0006\b\n\u0000\u001a\u0004\bB\u0010\bR\u000e\u0010C\u001a\u00020\u0011X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010D\u001a\u00020E8BX\u0002¢\u0006\f\n\u0004\bH\u0010I\u001a\u0004\bF\u0010G¨\u0006q"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamSelfScoreActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamMbaActivitySelfscoreLayoutBinding;", "()V", "checkItemList", "", "Lcom/tpln/question/mba/bean/CheckItemBean;", "getCheckItemList", "()Ljava/util/List;", "setCheckItemList", "(Ljava/util/List;)V", "gearAdapter", "Lcom/tpln/question/mba/ui/CheckItemAdapter;", "gearListData", "isAnalysis", "", "isDone", "", "mAdapter", "Lcom/tpln/question/mba/adapter/MbaExamItemAdapter;", "mBottomSheetBehavior", "Lcom/tpln/realexam/mba/activity/MBottomSheetBehavior;", "Landroid/view/View;", "getMBottomSheetBehavior", "()Lcom/tpln/realexam/mba/activity/MBottomSheetBehavior;", "setMBottomSheetBehavior", "(Lcom/tpln/realexam/mba/activity/MBottomSheetBehavior;)V", "questionId", "", "questionList", "", "Lcom/tpln/question/entity/QuestionItemEntity;", "getQuestionList", "setQuestionList", "questionNum", "scoreAdapter", "scoreListData", "scoreMap", "", "selectData", "getSelectData", "()Lcom/tpln/question/mba/bean/CheckItemBean;", "setSelectData", "(Lcom/tpln/question/mba/bean/CheckItemBean;)V", "selectTab", "Lcom/tpln/question/mba/widget/MbaTabView;", "getSelectTab", "()Lcom/tpln/question/mba/widget/MbaTabView;", "setSelectTab", "(Lcom/tpln/question/mba/widget/MbaTabView;)V", "selfRatingInfoParam", "Lcom/tpln/realexam/mba/bean/SelfRatingInfoParam;", "getSelfRatingInfoParam", "()Lcom/tpln/realexam/mba/bean/SelfRatingInfoParam;", "setSelfRatingInfoParam", "(Lcom/tpln/realexam/mba/bean/SelfRatingInfoParam;)V", "selfScoreData", "Lcom/tpln/question/entity/PaperEntity;", "status", "getStatus", "()I", "setStatus", "(I)V", "studentScore", "", "tabLists", "getTabLists", "toPageIndex", "viewModel", "Lcom/tpln/realexam/mba/viewmodel/MbaRealExamAnswerSheetViewModel;", "getViewModel", "()Lcom/tpln/realexam/mba/viewmodel/MbaRealExamAnswerSheetViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "changeTitleBarState", "", "checkCommitClickable", "createTabs", "list", "enterDialog", "exitAnswer", "getLayoutId", "getScoreArrayByPosition", "position", "getScoreArrayByScore", "score", "getStatusColor", "()Ljava/lang/Integer;", "initCheckItemBeanList", "initData", "initObserve", "initScoreRecyclerView", "initView", "initViewPager", "notifyItemFragmentHeight", "distanceY", "paddingBottom", "notifyQuestionTitleHeight", "onBackPressed", "onDestroy", "onSaveInstanceState", "outState", "Landroid/os/Bundle;", "outPersistentState", "Landroid/os/PersistableBundle;", "refreshCheckedByScore", "isFrist", "setScoreData", "setTopMark", "isMark", "submit", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "自主评分界面", path = "/mbarealexam/selfscore")
/* compiled from: MbaRealExamSelfScoreActivity.kt */
public final class MbaRealExamSelfScoreActivity extends UiStateActivity<TpRealexamMbaActivitySelfscoreLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private List<CheckItemBean> checkItemList;
    @NotNull
    private final CheckItemAdapter gearAdapter;
    @NotNull
    private final List<CheckItemBean> gearListData;
    private boolean isAnalysis;
    private int isDone;
    @Nullable
    private MbaExamItemAdapter mAdapter;
    @Nullable
    private MBottomSheetBehavior<View> mBottomSheetBehavior;
    private long questionId;
    @Nullable
    private List<QuestionItemEntity> questionList;
    private int questionNum;
    @NotNull
    private final CheckItemAdapter scoreAdapter;
    @NotNull
    private List<CheckItemBean> scoreListData;
    @NotNull
    private final Map<Long, List<CheckItemBean>> scoreMap;
    @Nullable
    private CheckItemBean selectData;
    @Nullable
    private MbaTabView selectTab;
    @Nullable
    private SelfRatingInfoParam selfRatingInfoParam;
    @Nullable
    private PaperEntity selfScoreData;
    private int status;
    private float studentScore;
    @NotNull
    private final List<MbaTabView> tabLists;
    private int toPageIndex;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity) {
    }

    public static final /* synthetic */ void access$checkCommitClickable(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity) {
    }

    public static final /* synthetic */ void access$exitAnswer(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity) {
    }

    public static final /* synthetic */ void access$getScoreArrayByPosition(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, int i) {
    }

    public static final /* synthetic */ void access$notifyItemFragmentHeight(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, int i, int i2) {
    }

    public static final /* synthetic */ void access$notifyQuestionTitleHeight(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, int i) {
    }

    public static final /* synthetic */ void access$refreshCheckedByScore(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, float f, boolean z) {
    }

    public static final /* synthetic */ void access$setQuestionId$p(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, long j) {
    }

    public static final /* synthetic */ void access$setScoreListData$p(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, List list) {
    }

    public static final /* synthetic */ void access$setStudentScore$p(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, float f) {
    }

    public static final /* synthetic */ void access$setTopMark(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, boolean z) {
    }

    public static final /* synthetic */ void access$submit(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, int i) {
    }

    public static /* synthetic */ void b(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, Result result) {
    }

    public static /* synthetic */ void c(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, Result result) {
    }

    private final void changeTitleBarState() {
    }

    private final void checkCommitClickable() {
    }

    private final void createTabs(List<QuestionItemEntity> list) {
    }

    private final void enterDialog() {
    }

    private final void exitAnswer() {
    }

    private final void getScoreArrayByPosition(int i) {
    }

    private final void getScoreArrayByScore(float f) {
    }

    private final MbaRealExamAnswerSheetViewModel getViewModel() {
        return null;
    }

    private final List<CheckItemBean> initCheckItemBeanList() {
        return null;
    }

    /* renamed from: initObserve$lambda-2 */
    private static final void m450initObserve$lambda-2(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, Result result) {
    }

    /* renamed from: initObserve$lambda-2$lambda-1$lambda-0 */
    private static final void m451initObserve$lambda-2$lambda-1$lambda-0(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m452initObserve$lambda-3(MbaRealExamSelfScoreActivity mbaRealExamSelfScoreActivity, Result result) {
    }

    private final void initScoreRecyclerView() {
    }

    private final void initViewPager(List<QuestionItemEntity> list) {
    }

    private final void notifyItemFragmentHeight(int i, int i2) {
    }

    private final void notifyQuestionTitleHeight(int i) {
    }

    private final void refreshCheckedByScore(float f, boolean z) {
    }

    private final void setScoreData() {
    }

    private final void setTopMark(boolean z) {
    }

    private final void submit(int i) {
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

    @NotNull
    public final List<CheckItemBean> getCheckItemList() {
        return null;
    }

    public int getLayoutId() {
        return 0;
    }

    @Nullable
    public final MBottomSheetBehavior<View> getMBottomSheetBehavior() {
        return null;
    }

    @Nullable
    public final List<QuestionItemEntity> getQuestionList() {
        return null;
    }

    @Nullable
    public final CheckItemBean getSelectData() {
        return null;
    }

    @Nullable
    public final MbaTabView getSelectTab() {
        return null;
    }

    @Nullable
    public final SelfRatingInfoParam getSelfRatingInfoParam() {
        return null;
    }

    public final int getStatus() {
        return 0;
    }

    @NotNull
    public Integer getStatusColor() {
        return null;
    }

    @NotNull
    public final List<MbaTabView> getTabLists() {
        return null;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public void onBackPressed() {
    }

    protected void onDestroy() {
    }

    public void onSaveInstanceState(@NotNull Bundle bundle, @NotNull PersistableBundle persistableBundle) {
    }

    public final void setCheckItemList(@NotNull List<CheckItemBean> list) {
    }

    public final void setMBottomSheetBehavior(@Nullable MBottomSheetBehavior<View> mBottomSheetBehavior) {
    }

    public final void setQuestionList(@Nullable List<QuestionItemEntity> list) {
    }

    public final void setSelectData(@Nullable CheckItemBean checkItemBean) {
    }

    public final void setSelectTab(@Nullable MbaTabView mbaTabView) {
    }

    public final void setSelfRatingInfoParam(@Nullable SelfRatingInfoParam selfRatingInfoParam) {
    }

    public final void setStatus(int i) {
    }
}