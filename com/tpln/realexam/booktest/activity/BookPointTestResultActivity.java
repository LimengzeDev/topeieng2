package com.tpln.realexam.booktest.activity;

import android.animation.ValueAnimator;
import android.annotation.SuppressLint;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.PaperEntity;
import com.tpln.realexam.bean.AnswerSheetBean;
import com.tpln.realexam.bean.QuestionListBean;
import com.tpln.realexam.booktest.BookTestViewModel;
import com.tpln.realexam.databinding.BookTestItemResultBindingImpl;
import com.tpln.realexam.databinding.BookTestResultActivityLayoutBinding;
import com.tpln.realexam.view.XCFlowLayout;
import com.tpln.realexam.viewmodel.RealExamAnswerSheetViewModel;
import com.tpln.realexam.viewmodel.RealExamHistoryViewModel;
import com.tpln.realexam.viewmodel.RealExamResultViewModel;
import com.tpln.view.adapter.BaseRVSimpleAdapter;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u00100\u001a\u0004\u0018\u000101H\u0016J\b\u00102\u001a\u000203H\u0002J\b\u00104\u001a\u000203H\u0002J\b\u00105\u001a\u00020\u001aH\u0016J\u000f\u00106\u001a\u0004\u0018\u00010\u001aH\u0016¢\u0006\u0002\u00107J\b\u00108\u001a\u000203H\u0016J \u00109\u001a\u0002032\u0006\u0010:\u001a\u00020;2\u000e\u0010<\u001a\n\u0012\u0004\u0012\u00020>\u0018\u00010=H\u0003J\b\u0010?\u001a\u000203H\u0016J\b\u0010@\u001a\u000203H\u0016J\b\u0010A\u001a\u000203H\u0016J\b\u0010B\u001a\u000203H\u0002J\b\u0010C\u001a\u000203H\u0014J\b\u0010D\u001a\u000203H\u0014J\u0018\u0010E\u001a\u0002032\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010=H\u0002J\u0010\u0010G\u001a\u0002032\u0006\u0010H\u001a\u00020\u001aH\u0002J\u0010\u0010I\u001a\u0002032\u0006\u0010H\u001a\u00020\u001aH\u0002J\b\u0010J\u001a\u000203H\u0002R'\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00058BX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000b\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0011\u001a\n \u0013*\u0004\u0018\u00010\u00120\u0012X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0014\u001a\u00020\u00158BX\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u001d\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u000b\u001a\u0004\b\u001e\u0010\u000fR\u0012\u0010 \u001a\u0004\u0018\u00010\u001aX\u000e¢\u0006\u0004\n\u0002\u0010!R\u000e\u0010\"\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010#\u001a\u0004\u0018\u00010$X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u001aX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010&\u001a\u00020'8BX\u0002¢\u0006\f\n\u0004\b*\u0010\u000b\u001a\u0004\b(\u0010)R\u001b\u0010+\u001a\u00020,8BX\u0002¢\u0006\f\n\u0004\b/\u0010\u000b\u001a\u0004\b-\u0010.¨\u0006K"}, d2 = {"Lcom/tpln/realexam/booktest/activity/BookPointTestResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/BookTestResultActivityLayoutBinding;", "()V", "answerSheetAdapter", "Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "Lcom/tpln/realexam/bean/AnswerSheetBean;", "Lcom/tpln/realexam/databinding/BookTestItemResultBindingImpl;", "getAnswerSheetAdapter", "()Lcom/tpln/view/adapter/BaseRVSimpleAdapter;", "answerSheetAdapter$delegate", "Lkotlin/Lazy;", "bookTestViewModel", "Lcom/tpln/realexam/booktest/BookTestViewModel;", "getBookTestViewModel", "()Lcom/tpln/realexam/booktest/BookTestViewModel;", "bookTestViewModel$delegate", "brand", "", "kotlin.jvm.PlatformType", "historyViewModel", "Lcom/tpln/realexam/viewmodel/RealExamHistoryViewModel;", "getHistoryViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamHistoryViewModel;", "historyViewModel$delegate", "index", "", "mAccuracyRate", "", "mBookTestViewModel", "getMBookTestViewModel", "mBookTestViewModel$delegate", "mGold", "Ljava/lang/Integer;", "mUnDoNum", "paperEntity", "Lcom/tpln/question/entity/PaperEntity;", "typeStatus", "viewModel", "Lcom/tpln/realexam/viewmodel/RealExamResultViewModel;", "getViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamResultViewModel;", "viewModel$delegate", "viewModelAnswerSheet", "Lcom/tpln/realexam/viewmodel/RealExamAnswerSheetViewModel;", "getViewModelAnswerSheet", "()Lcom/tpln/realexam/viewmodel/RealExamAnswerSheetViewModel;", "viewModelAnswerSheet$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "closeGoldAnim", "", "doAgain", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "initChildViews", "realExamItemAnswerSheetXc", "Lcom/tpln/realexam/view/XCFlowLayout;", "questionList", "", "Lcom/tpln/realexam/bean/QuestionListBean;", "initData", "initObserve", "initView", "nextPoint", "onPause", "onResume", "setAccuracyRate", "answerSheet", "showGoldAnim", "gold", "showGoldOpenView", "updateBtnStatus", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "书籍互动练习环节报告结果界面", path = "/realexam/resultbooktest")
/* compiled from: BookPointTestResultActivity.kt */
public final class BookPointTestResultActivity extends UiStateActivity<BookTestResultActivityLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy answerSheetAdapter$delegate;
    @NotNull
    private final Lazy bookTestViewModel$delegate;
    private final String brand;
    @NotNull
    private final Lazy historyViewModel$delegate;
    private int index;
    private float mAccuracyRate;
    @NotNull
    private final Lazy mBookTestViewModel$delegate;
    @Nullable
    private Integer mGold;
    private int mUnDoNum;
    @Nullable
    private PaperEntity paperEntity;
    private int typeStatus;
    @NotNull
    private final Lazy viewModel$delegate;
    @NotNull
    private final Lazy viewModelAnswerSheet$delegate;

    public static /* synthetic */ void a(BookPointTestResultActivity bookPointTestResultActivity, int i, ValueAnimator valueAnimator) {
    }

    public static final /* synthetic */ void access$closeGoldAnim(BookPointTestResultActivity bookPointTestResultActivity) {
    }

    public static final /* synthetic */ void access$doAgain(BookPointTestResultActivity bookPointTestResultActivity) {
    }

    public static final /* synthetic */ void access$initChildViews(BookPointTestResultActivity bookPointTestResultActivity, XCFlowLayout xCFlowLayout, List list) {
    }

    public static final /* synthetic */ void access$nextPoint(BookPointTestResultActivity bookPointTestResultActivity) {
    }

    public static final /* synthetic */ void access$setAccuracyRate(BookPointTestResultActivity bookPointTestResultActivity, List list) {
    }

    public static final /* synthetic */ void access$setMUnDoNum$p(BookPointTestResultActivity bookPointTestResultActivity, int i) {
    }

    public static final /* synthetic */ void access$setPaperEntity$p(BookPointTestResultActivity bookPointTestResultActivity, PaperEntity paperEntity) {
    }

    public static final /* synthetic */ void access$showGoldAnim(BookPointTestResultActivity bookPointTestResultActivity, int i) {
    }

    public static final /* synthetic */ void access$updateBtnStatus(BookPointTestResultActivity bookPointTestResultActivity) {
    }

    public static /* synthetic */ void b(BookPointTestResultActivity bookPointTestResultActivity, int i, ValueAnimator valueAnimator) {
    }

    private final void closeGoldAnim() {
    }

    private final void doAgain() {
    }

    private final BaseRVSimpleAdapter<AnswerSheetBean, BookTestItemResultBindingImpl> getAnswerSheetAdapter() {
        return null;
    }

    private final BookTestViewModel getBookTestViewModel() {
        return null;
    }

    private final RealExamHistoryViewModel getHistoryViewModel() {
        return null;
    }

    private final BookTestViewModel getMBookTestViewModel() {
        return null;
    }

    private final RealExamResultViewModel getViewModel() {
        return null;
    }

    private final RealExamAnswerSheetViewModel getViewModelAnswerSheet() {
        return null;
    }

    @SuppressLint({"UseCompatLoadingForDrawables"})
    private final void initChildViews(XCFlowLayout xCFlowLayout, List<QuestionListBean> list) {
    }

    private final void nextPoint() {
    }

    private final void setAccuracyRate(List<AnswerSheetBean> list) {
    }

    private final void showGoldAnim(int i) {
    }

    /* renamed from: showGoldAnim$lambda-13 */
    private static final void m446showGoldAnim$lambda-13(BookPointTestResultActivity bookPointTestResultActivity, int i, ValueAnimator valueAnimator) {
    }

    private final void showGoldOpenView(int i) {
    }

    /* renamed from: showGoldOpenView$lambda-12 */
    private static final void m447showGoldOpenView$lambda-12(BookPointTestResultActivity bookPointTestResultActivity, int i, ValueAnimator valueAnimator) {
    }

    private final void updateBtnStatus() {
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