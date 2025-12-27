package com.tpln.realexam.mba.activity;

import android.annotation.SuppressLint;
import android.app.Dialog;
import android.content.Intent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.realexam.bean.PaperBackBean;
import com.tpln.realexam.bean.PeriodBean;
import com.tpln.realexam.bean.TrueTopicTypeBean;
import com.tpln.realexam.databinding.TpRealexamMbaActivityRealExamEnterLayoutBinding;
import com.tpln.realexam.mba.adapter.MbaBottomAreaListAdapter;
import com.tpln.realexam.mba.adapter.MbaBottomPeriodListAdapter;
import com.tpln.realexam.mba.adapter.MbaBottomTypeListAdapter;
import com.tpln.realexam.mba.adapter.QuestionChooseAdapter;
import com.tpln.realexam.mba.bean.MbaPaperHeading;
import com.tpln.realexam.mba.bean.MbaRealExamBottomInfo;
import com.tpln.realexam.mba.viewmodel.MbaRealExamMaterialViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "考研MBA选择界面", path = "/mbarealexam/enter")
@Metadata(d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u0000 m2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001mB\u0005¢\u0006\u0002\u0010\u0003J\b\u0010A\u001a\u00020BH\u0016J\u0016\u0010C\u001a\u00020D2\f\u0010E\u001a\b\u0012\u0004\u0012\u00020\u00130FH\u0002J\u001e\u0010G\u001a\u00020D2\u0006\u0010H\u001a\u00020\t2\f\u0010I\u001a\b\u0012\u0004\u0012\u00020D0JH\u0002J\b\u0010K\u001a\u00020DH\u0002J\b\u0010L\u001a\u00020DH\u0002J\b\u0010M\u001a\u00020DH\u0002J\b\u0010N\u001a\u00020DH\u0002J\b\u0010O\u001a\u00020DH\u0002J\b\u0010P\u001a\u00020\tH\u0016J\r\u0010Q\u001a\u00020\tH\u0016¢\u0006\u0002\u0010RJ\b\u0010S\u001a\u00020DH\u0002J\b\u0010T\u001a\u00020DH\u0016J\b\u0010U\u001a\u00020DH\u0003J\b\u0010V\u001a\u00020DH\u0016J\b\u0010W\u001a\u00020DH\u0016J\b\u0010X\u001a\u00020DH\u0002J\b\u0010Y\u001a\u00020DH\u0016J\b\u0010Z\u001a\u00020DH\u0002J\b\u0010[\u001a\u00020DH\u0014J\u0012\u0010\\\u001a\u00020D2\b\u0010]\u001a\u0004\u0018\u00010^H\u0014J\b\u0010_\u001a\u00020DH\u0014J\b\u0010`\u001a\u00020DH\u0014J\b\u0010a\u001a\u00020DH\u0002J\u0010\u0010b\u001a\u00020D2\u0006\u0010c\u001a\u00020\tH\u0002J\b\u0010d\u001a\u00020DH\u0002J\b\u0010e\u001a\u00020DH\u0002J\u0010\u0010f\u001a\u00020D2\u0006\u0010c\u001a\u00020\tH\u0002J\b\u0010g\u001a\u00020DH\u0002J\u0010\u0010h\u001a\u00020D2\u0006\u0010i\u001a\u00020\u000bH\u0002J\u0010\u0010j\u001a\u00020D2\u0006\u0010c\u001a\u00020\tH\u0002J\b\u0010k\u001a\u00020DH\u0002J\b\u0010l\u001a\u00020DH\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0015\u001a\u00020\u00168BX\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010 \u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b\"\u0010#R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010'\u001a\u0004\u0018\u00010(X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u0012X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u001b\u0010,\u001a\u00020-8BX\u0002¢\u0006\f\n\u0004\b0\u0010\u001a\u001a\u0004\b.\u0010/R\u000e\u00101\u001a\u00020\tXD¢\u0006\u0002\n\u0000R\u000e\u00102\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u000e¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u00020\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u00106\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u0014\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0012X\u000e¢\u0006\u0002\n\u0000R\u001b\u00109\u001a\u00020:8BX\u0002¢\u0006\f\n\u0004\b=\u0010\u001a\u001a\u0004\b;\u0010<R\u000e\u0010>\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00050\u0012X\u0004¢\u0006\u0002\n\u0000¨\u0006n"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamEnterActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamMbaActivityRealExamEnterLayoutBinding;", "()V", "bookKind", "", "bottomDialog", "Landroid/app/Dialog;", "cityId", "", "fromHistoryReset", "", "fromOtherPageJump", "isFull", "isTrueType", "isTrueTypeId", "isZero", "mPageHeadingList", "", "Lcom/tpln/realexam/mba/bean/MbaPaperHeading;", "mQuitWithSave", "mbaBottomAreaListAdapter", "Lcom/tpln/realexam/mba/adapter/MbaBottomAreaListAdapter;", "getMbaBottomAreaListAdapter", "()Lcom/tpln/realexam/mba/adapter/MbaBottomAreaListAdapter;", "mbaBottomAreaListAdapter$delegate", "Lkotlin/Lazy;", "mbaBottomPeriodListAdapter", "Lcom/tpln/realexam/mba/adapter/MbaBottomPeriodListAdapter;", "getMbaBottomPeriodListAdapter", "()Lcom/tpln/realexam/mba/adapter/MbaBottomPeriodListAdapter;", "mbaBottomPeriodListAdapter$delegate", "mbaBottomTypeListAdapter", "Lcom/tpln/realexam/mba/adapter/MbaBottomTypeListAdapter;", "getMbaBottomTypeListAdapter", "()Lcom/tpln/realexam/mba/adapter/MbaBottomTypeListAdapter;", "mbaBottomTypeListAdapter$delegate", "paperBackBean", "Lcom/tpln/realexam/bean/PaperBackBean;", "paperCheckInfo", "Lcom/tpln/realexam/mba/bean/MbaRealExamBottomInfo;", "periodList", "Lcom/tpln/realexam/bean/PeriodBean;", "provinceId", "questionChooseAdapter", "Lcom/tpln/realexam/mba/adapter/QuestionChooseAdapter;", "getQuestionChooseAdapter", "()Lcom/tpln/realexam/mba/adapter/QuestionChooseAdapter;", "questionChooseAdapter$delegate", "requestCode", "requestTag", "rvBottomList", "Landroidx/recyclerview/widget/RecyclerView;", "studySectionId", "studySectionName", "typeList", "Lcom/tpln/realexam/bean/TrueTopicTypeBean;", "viewModel", "Lcom/tpln/realexam/mba/viewmodel/MbaRealExamMaterialViewModel;", "getViewModel", "()Lcom/tpln/realexam/mba/viewmodel/MbaRealExamMaterialViewModel;", "viewModel$delegate", "year", "yearId", "yearList", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkChoosedQuestionItem", "", "dataList", "", "checkCondition", "type", "action", "Lkotlin/Function0;", "clickAreaItem", "clickStudentSection", "clickTypeItem", "clickYearSelection", "getBottomCheckList", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "hideBottomDialog", "initArgus", "initBottomDialog", "initData", "initObserve", "initQuestionsView", "initView", "jumpConfirmInfoActivity", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onRestart", "onResume", "resetQuestionItemChoosed", "setAreaByID", "id", "setAreaData", "setCommitButtonViewState", "setPeriodByID", "setPeriodData", "setQuestionItemVisible", "isVisible", "setTypeByID", "setTypeData", "showBottomDialog", "Companion", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: MbaRealExamEnterActivity.kt */
public final class MbaRealExamEnterActivity extends UiStateActivity<TpRealexamMbaActivityRealExamEnterLayoutBinding> {
    @NotNull
    public static final Companion Companion = new com.tpln.classwork.ClassworkDetailActivity.Companion();
    public static final int ID_STUDYSECTION_MBA = 23;
    public static final int ID_STUDYSECTION_POSTGRADUATE = 20;
    public static final int ID_TRUETYPE_ENGLISH1 = 20;
    public static final int ID_TRUETYPE_ENGLISH2 = 23;
    public static final int TYPE_AREA = 2;
    public static final int TYPE_PERIOD = 0;
    public static final int TYPE_TYPE = 3;
    public static final int TYPE_YEAR = 1;
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final String bookKind;
    @Nullable
    private Dialog bottomDialog;
    private final int cityId;
    private boolean fromHistoryReset;
    private boolean fromOtherPageJump;
    private boolean isFull;
    @Nullable
    private String isTrueType;
    @NotNull
    private String isTrueTypeId;
    private boolean isZero;
    @NotNull
    private List<MbaPaperHeading> mPageHeadingList;
    private boolean mQuitWithSave;
    @NotNull
    private final Lazy mbaBottomAreaListAdapter$delegate;
    @NotNull
    private final Lazy mbaBottomPeriodListAdapter$delegate;
    @NotNull
    private final Lazy mbaBottomTypeListAdapter$delegate;
    @Nullable
    private PaperBackBean paperBackBean;
    @Nullable
    private MbaRealExamBottomInfo paperCheckInfo;
    @NotNull
    private List<PeriodBean> periodList;
    private final int provinceId;
    @NotNull
    private final Lazy questionChooseAdapter$delegate;
    private final int requestCode;
    @NotNull
    private final String requestTag;
    @Nullable
    private RecyclerView rvBottomList;
    private int studySectionId;
    @Nullable
    private String studySectionName;
    @NotNull
    private List<TrueTopicTypeBean> typeList;
    @NotNull
    private final Lazy viewModel$delegate;
    @NotNull
    private String year;
    @NotNull
    private String yearId;
    @NotNull
    private final List<String> yearList;

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamEnterActivity$Companion;", "", "()V", "ID_STUDYSECTION_MBA", "", "ID_STUDYSECTION_POSTGRADUATE", "ID_TRUETYPE_ENGLISH1", "ID_TRUETYPE_ENGLISH2", "TYPE_AREA", "TYPE_PERIOD", "TYPE_TYPE", "TYPE_YEAR", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: MbaRealExamEnterActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final /* synthetic */ void access$checkChoosedQuestionItem(MbaRealExamEnterActivity mbaRealExamEnterActivity, List list) {
    }

    public static final /* synthetic */ void access$clickAreaItem(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$clickStudentSection(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$clickYearSelection(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$getBottomCheckList(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$hideBottomDialog(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$initQuestionsView(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$jumpConfirmInfoActivity(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$resetQuestionItemChoosed(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$setAreaByID(MbaRealExamEnterActivity mbaRealExamEnterActivity, int i) {
    }

    public static final /* synthetic */ void access$setAreaData(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$setCommitButtonViewState(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$setFromOtherPageJump$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setFull$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMQuitWithSave$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setPaperCheckInfo$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, MbaRealExamBottomInfo mbaRealExamBottomInfo) {
    }

    public static final /* synthetic */ void access$setPeriodByID(MbaRealExamEnterActivity mbaRealExamEnterActivity, int i) {
    }

    public static final /* synthetic */ void access$setPeriodData(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$setQuestionItemVisible(MbaRealExamEnterActivity mbaRealExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setStudySectionId$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, int i) {
    }

    public static final /* synthetic */ void access$setStudySectionName$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setTrueTypeId$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setTypeByID(MbaRealExamEnterActivity mbaRealExamEnterActivity, int i) {
    }

    public static final /* synthetic */ void access$setTypeData(MbaRealExamEnterActivity mbaRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$setYear$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setYearId$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setZero$p(MbaRealExamEnterActivity mbaRealExamEnterActivity, boolean z) {
    }

    private final void checkChoosedQuestionItem(List<MbaPaperHeading> list) {
    }

    private final void checkCondition(int i, Function0<Unit> function0) {
    }

    private final void clickAreaItem() {
    }

    private final void clickStudentSection() {
    }

    private final void clickTypeItem() {
    }

    private final void clickYearSelection() {
    }

    private final void getBottomCheckList() {
    }

    private final MbaBottomAreaListAdapter getMbaBottomAreaListAdapter() {
        return null;
    }

    private final MbaBottomPeriodListAdapter getMbaBottomPeriodListAdapter() {
        return null;
    }

    private final MbaBottomTypeListAdapter getMbaBottomTypeListAdapter() {
        return null;
    }

    private final QuestionChooseAdapter getQuestionChooseAdapter() {
        return null;
    }

    private final MbaRealExamMaterialViewModel getViewModel() {
        return null;
    }

    private final void hideBottomDialog() {
    }

    @SuppressLint({"InflateParams"})
    private final void initBottomDialog() {
    }

    private final void initQuestionsView() {
    }

    private final void jumpConfirmInfoActivity() {
    }

    private final void resetQuestionItemChoosed() {
    }

    private final void setAreaByID(int i) {
    }

    private final void setAreaData() {
    }

    private final void setCommitButtonViewState() {
    }

    private final void setPeriodByID(int i) {
    }

    private final void setPeriodData() {
    }

    private final void setQuestionItemVisible(boolean z) {
    }

    private final void setTypeByID(int i) {
    }

    private final void setTypeData() {
    }

    private final void showBottomDialog() {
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

    protected void onNewIntent(@Nullable Intent intent) {
    }

    protected void onRestart() {
    }

    protected void onResume() {
    }
}