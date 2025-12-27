package com.tpln.realexam.yasi.activity;

import android.content.Intent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.question.entity.PaperEntity;
import com.tpln.realexam.bean.IELTSListBean;
import com.tpln.realexam.bean.IELTSSubSets;
import com.tpln.realexam.bean.PaperBackBean;
import com.tpln.realexam.bean.PaperHeading;
import com.tpln.realexam.bean.PeriodBean;
import com.tpln.realexam.bean.RealExamBottomInfo;
import com.tpln.realexam.databinding.TpRealexamActivityRealExamEnterLayout2Binding;
import com.tpln.realexam.viewmodel.RealExamMaterialViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u000202H\u0002J\b\u00103\u001a\u000202H\u0002J\u0018\u00104\u001a\u0002022\u000e\u00105\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0010H\u0002J\b\u00106\u001a\u000202H\u0002J\b\u00107\u001a\u000202H\u0002J\b\u00108\u001a\u00020&H\u0016J\u000f\u00109\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0002\u0010:J\b\u0010;\u001a\u000202H\u0002J\b\u0010<\u001a\u000202H\u0016J\b\u0010=\u001a\u000202H\u0016J\b\u0010>\u001a\u000202H\u0002J\b\u0010?\u001a\u000202H\u0016J\b\u0010@\u001a\u000202H\u0016J\"\u0010A\u001a\u0002022\u0006\u0010%\u001a\u00020&2\u0006\u0010B\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010DH\u0014J\b\u0010E\u001a\u000202H\u0014J\u0012\u0010F\u001a\u0002022\b\u0010G\u001a\u0004\u0018\u00010DH\u0014J\b\u0010H\u001a\u000202H\u0014J\b\u0010I\u001a\u000202H\u0014J\b\u0010J\u001a\u000202H\u0002J\u0010\u0010K\u001a\u0002022\u0006\u0010L\u001a\u00020MH\u0002J\u0010\u0010N\u001a\u0002022\u0006\u00105\u001a\u00020\"H\u0002J\b\u0010O\u001a\u000202H\u0002J\u0018\u0010P\u001a\u0002022\u000e\u0010Q\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0010H\u0002J\b\u0010R\u001a\u000202H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R \u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r0\fX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\rX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\rX\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u0010X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010!\u001a\u0004\u0018\u00010\"X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u001bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020&XD¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020\u0005XD¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020&X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020*8BX\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,¨\u0006S"}, d2 = {"Lcom/tpln/realexam/yasi/activity/IeltRealExamEnterActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamActivityRealExamEnterLayout2Binding;", "()V", "bookKind", "", "cityId", "isFull", "", "isZero", "json", "list1", "", "", "Lcom/tpln/realexam/bean/IELTSSubSets;", "listPeriod", "", "Lcom/tpln/realexam/bean/PeriodBean;", "mCacheKeyLastSelect", "mCurrentExamPaperId", "getMCurrentExamPaperId", "()Ljava/lang/String;", "setMCurrentExamPaperId", "(Ljava/lang/String;)V", "mInfoList", "Lcom/tpln/realexam/bean/IELTSListBean;", "mLastHeadingIdList", "", "mListTempList", "Lcom/tpln/realexam/bean/PaperHeading;", "mSelectOne", "paperBackBean", "Lcom/tpln/realexam/bean/PaperBackBean;", "paperCheckInfo", "Lcom/tpln/realexam/bean/RealExamBottomInfo;", "preStudentPaperId", "provinceId", "requestCode", "", "requestTag", "studySectionId", "viewModel", "Lcom/tpln/realexam/viewmodel/RealExamMaterialViewModel;", "getViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamMaterialViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "clearAdapter", "", "clearChoose", "dealInfo", "info", "getCheckList", "getLastData", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "getUserLastSelect", "initArgus", "initData", "initLDbus", "initObserve", "initView", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "onDestroy", "onNewIntent", "intent", "onRestart", "onResume", "openAnswerSheet", "openPaperList", "bean", "Lcom/tpln/question/entity/PaperEntity;", "resetAdapter", "resetCheck", "setPagerInfo", "paperHeadingList", "startAnswer", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "雅思教材选择", path = "/ieltsrealexam/enter")
/* compiled from: IeltRealExamEnterActivity.kt */
public final class IeltRealExamEnterActivity extends UiStateActivity<TpRealexamActivityRealExamEnterLayout2Binding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final String bookKind;
    @NotNull
    private String cityId;
    private boolean isFull;
    private boolean isZero;
    @Nullable
    private String json;
    @NotNull
    private final Map<String, List<IELTSSubSets>> list1;
    @Nullable
    private List<PeriodBean> listPeriod;
    @NotNull
    private final String mCacheKeyLastSelect;
    @Nullable
    private String mCurrentExamPaperId;
    @NotNull
    private final List<IELTSListBean> mInfoList;
    @NotNull
    private final List<Long> mLastHeadingIdList;
    @Nullable
    private List<PaperHeading> mListTempList;
    @NotNull
    private String mSelectOne;
    @Nullable
    private PaperBackBean paperBackBean;
    @Nullable
    private RealExamBottomInfo paperCheckInfo;
    private long preStudentPaperId;
    @NotNull
    private String provinceId;
    private final int requestCode;
    @NotNull
    private final String requestTag;
    private int studySectionId;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$clearAdapter(IeltRealExamEnterActivity ieltRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$clearChoose(IeltRealExamEnterActivity ieltRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$dealInfo(IeltRealExamEnterActivity ieltRealExamEnterActivity, List list) {
    }

    public static final /* synthetic */ void access$getCheckList(IeltRealExamEnterActivity ieltRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$openAnswerSheet(IeltRealExamEnterActivity ieltRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$openPaperList(IeltRealExamEnterActivity ieltRealExamEnterActivity, PaperEntity paperEntity) {
    }

    public static final /* synthetic */ void access$resetAdapter(IeltRealExamEnterActivity ieltRealExamEnterActivity, RealExamBottomInfo realExamBottomInfo) {
    }

    public static final /* synthetic */ void access$resetCheck(IeltRealExamEnterActivity ieltRealExamEnterActivity) {
    }

    public static final /* synthetic */ void access$setFull$p(IeltRealExamEnterActivity ieltRealExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMListTempList$p(IeltRealExamEnterActivity ieltRealExamEnterActivity, List list) {
    }

    public static final /* synthetic */ void access$setMSelectOne$p(IeltRealExamEnterActivity ieltRealExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setPagerInfo(IeltRealExamEnterActivity ieltRealExamEnterActivity, List list) {
    }

    public static final /* synthetic */ void access$setPaperCheckInfo$p(IeltRealExamEnterActivity ieltRealExamEnterActivity, RealExamBottomInfo realExamBottomInfo) {
    }

    public static final /* synthetic */ void access$setPreStudentPaperId$p(IeltRealExamEnterActivity ieltRealExamEnterActivity, long j) {
    }

    public static final /* synthetic */ void access$setZero$p(IeltRealExamEnterActivity ieltRealExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$startAnswer(IeltRealExamEnterActivity ieltRealExamEnterActivity) {
    }

    private final void clearAdapter() {
    }

    private final void clearChoose() {
    }

    private final void dealInfo(List<IELTSListBean> list) {
    }

    private final void getCheckList() {
    }

    private final void getLastData() {
    }

    private final void getUserLastSelect() {
    }

    private final RealExamMaterialViewModel getViewModel() {
        return null;
    }

    private final void initLDbus() {
    }

    private final void openAnswerSheet() {
    }

    private final void openPaperList(PaperEntity paperEntity) {
    }

    private final void resetAdapter(RealExamBottomInfo realExamBottomInfo) {
    }

    private final void resetCheck() {
    }

    private final void setPagerInfo(List<PaperHeading> list) {
    }

    private final void startAnswer() {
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
    public final String getMCurrentExamPaperId() {
        return null;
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    protected void onDestroy() {
    }

    protected void onNewIntent(@Nullable Intent intent) {
    }

    protected void onRestart() {
    }

    protected void onResume() {
    }

    public final void setMCurrentExamPaperId(@Nullable String str) {
    }
}