package com.tpln.realexam.activity;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.sensorsdata.analytics.android.sdk.SensorsDataInstrumented;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.realexam.adapter.MenuTrueDetailAdapter;
import com.tpln.realexam.adapter.RealExamEnterPagerAdapter;
import com.tpln.realexam.adapter.TrueTiTypeAdapter;
import com.tpln.realexam.bean.AreaBean;
import com.tpln.realexam.bean.PaperBackBean;
import com.tpln.realexam.bean.PaperHeading;
import com.tpln.realexam.bean.PeriodBean;
import com.tpln.realexam.bean.RealExamBottomInfo;
import com.tpln.realexam.bean.SelectTrueYearBean;
import com.tpln.realexam.databinding.TpRealexamActivityRealExamEnterLayoutBinding;
import com.tpln.realexam.viewmodel.RealExamMaterialViewModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ª\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010<\u001a\u0004\u0018\u00010=H\u0016J \u0010>\u001a\u00020?2\u000e\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u00142\u0006\u0010@\u001a\u00020\u0007H\u0002J\u0010\u0010A\u001a\u00020?2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010B\u001a\u00020?H\u0002J\b\u0010C\u001a\u00020?H\u0002J\b\u0010D\u001a\u00020?H\u0002J\b\u0010E\u001a\u00020?H\u0002J\b\u0010F\u001a\u00020.H\u0016J\u000f\u0010G\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0002\u0010HJ\b\u0010I\u001a\u00020?H\u0002J\b\u0010J\u001a\u00020?H\u0016J\b\u0010K\u001a\u00020?H\u0016J\b\u0010L\u001a\u00020?H\u0002J\b\u0010M\u001a\u00020?H\u0016J\b\u0010N\u001a\u00020?H\u0016J\"\u0010O\u001a\u00020?2\u0006\u0010-\u001a\u00020.2\u0006\u0010P\u001a\u00020.2\b\u0010Q\u001a\u0004\u0018\u00010RH\u0014J\u0012\u0010S\u001a\u00020?2\b\u0010T\u001a\u0004\u0018\u00010UH\u0014J\b\u0010V\u001a\u00020?H\u0014J\u0012\u0010W\u001a\u00020?2\b\u0010X\u001a\u0004\u0018\u00010RH\u0014J\b\u0010Y\u001a\u00020?H\u0014J\b\u0010Z\u001a\u00020?H\u0014J\u0010\u0010[\u001a\u00020?2\u0006\u0010\\\u001a\u00020'H\u0002J\b\u0010]\u001a\u00020?H\u0002J\u0010\u0010^\u001a\u00020?2\u0006\u0010_\u001a\u00020\u0007H\u0002J^\u0010`\u001a\u00020?2\b\u0010a\u001a\u0004\u0018\u00010\u00072\b\u0010b\u001a\u0004\u0018\u00010\u00072\b\u0010c\u001a\u0004\u0018\u00010\u00072\b\u0010d\u001a\u0004\u0018\u00010\u00072\b\u0010e\u001a\u0004\u0018\u00010\u00072\b\u0010f\u001a\u0004\u0018\u00010\u00072\u0006\u0010g\u001a\u00020\u00072\b\u0010h\u001a\u0004\u0018\u00010\u00072\u0006\u0010i\u001a\u00020.H\u0002J\b\u0010j\u001a\u00020?H\u0002R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\rX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u001bX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u0014X\u000e¢\u0006\u0002\n\u0000R$\u0010\u001e\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00070 j\b\u0012\u0004\u0012\u00020\u0007`!0\u001fX\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0014X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010$\u001a\u0004\u0018\u00010%X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010&\u001a\u0004\u0018\u00010'X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010+\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010-\u001a\u00020.XD¢\u0006\u0002\n\u0000R\u000e\u0010/\u001a\u00020\u0007XD¢\u0006\u0002\n\u0000R\u0012\u00100\u001a\u0004\u0018\u00010.X\u000e¢\u0006\u0004\n\u0002\u00101R\u0010\u00102\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u000104X\u000e¢\u0006\u0002\n\u0000R\u001b\u00105\u001a\u0002068BX\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b7\u00108R\u000e\u0010;\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000¨\u0006k"}, d2 = {"Lcom/tpln/realexam/activity/RealExamEnterActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamActivityRealExamEnterLayoutBinding;", "()V", "adapterTrue", "Lcom/tpln/realexam/adapter/MenuTrueDetailAdapter;", "bookKind", "", "cityId", "cityName", "dialog", "Landroid/app/Dialog;", "fromOtherPageJump", "", "isFull", "isTrueType", "isTrueTypeId", "isZero", "json", "listPeriod", "", "Lcom/tpln/realexam/bean/PeriodBean;", "mAdapter", "Lcom/tpln/realexam/adapter/RealExamEnterPagerAdapter;", "mListTempList", "Lcom/tpln/realexam/bean/PaperHeading;", "myListView", "Landroid/widget/ListView;", "options1Items", "Lcom/tpln/realexam/bean/AreaBean;", "options2Items", "", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "options4Items", "Lcom/tpln/realexam/bean/SelectTrueYearBean;", "paperBackBean", "Lcom/tpln/realexam/bean/PaperBackBean;", "paperCheckInfo", "Lcom/tpln/realexam/bean/RealExamBottomInfo;", "preStudentPaperId", "", "provinceId", "provinceName", "provinceNameToServer", "requestCode", "", "requestTag", "studySectionId", "Ljava/lang/Integer;", "studySectionName", "tiTypeAdapter", "Lcom/tpln/realexam/adapter/TrueTiTypeAdapter;", "viewModel", "Lcom/tpln/realexam/viewmodel/RealExamMaterialViewModel;", "getViewModel", "()Lcom/tpln/realexam/viewmodel/RealExamMaterialViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "yearId", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "checkStudySection", "", "jsonStr", "checkStudySectionPaperBack", "clearAdapter", "clearChoose", "createDetailDialog", "getCheckList", "getLayoutId", "getStatusColor", "()Ljava/lang/Integer;", "getTimePickerView", "initArgus", "initData", "initLDbus", "initObserve", "initView", "onActivityResult", "resultCode", "data", "Landroid/content/Intent;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "onRestart", "onResume", "resetAdapter", "info", "resetCheck", "selectItemValue", "tactics", "setSelection", "studySectionNameIt", "provinceNameIt", "cityNameIt", "paperTypeNameIt", "yearIt", "provinceIdIt", "cityIdIt", "paperTypeIt", "studySectionIt", "showAreaPickerView", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "教材选择", path = "/realexam/enter")
/* compiled from: RealExamEnterActivity.kt */
public final class RealExamEnterActivity extends UiStateActivity<TpRealexamActivityRealExamEnterLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Nullable
    private MenuTrueDetailAdapter adapterTrue;
    @NotNull
    private final String bookKind;
    @NotNull
    private String cityId;
    @NotNull
    private String cityName;
    @Nullable
    private Dialog dialog;
    private boolean fromOtherPageJump;
    private boolean isFull;
    @Nullable
    private String isTrueType;
    @NotNull
    private String isTrueTypeId;
    private boolean isZero;
    @Nullable
    private String json;
    @Nullable
    private List<PeriodBean> listPeriod;
    @Nullable
    private RealExamEnterPagerAdapter mAdapter;
    @Nullable
    private List<PaperHeading> mListTempList;
    @Nullable
    private ListView myListView;
    @NotNull
    private List<AreaBean> options1Items;
    @NotNull
    private final List<ArrayList<String>> options2Items;
    @NotNull
    private List<SelectTrueYearBean> options4Items;
    @Nullable
    private PaperBackBean paperBackBean;
    @Nullable
    private RealExamBottomInfo paperCheckInfo;
    private long preStudentPaperId;
    @NotNull
    private String provinceId;
    @NotNull
    private String provinceName;
    @NotNull
    private String provinceNameToServer;
    private final int requestCode;
    @NotNull
    private final String requestTag;
    @Nullable
    private Integer studySectionId;
    @Nullable
    private String studySectionName;
    @Nullable
    private TrueTiTypeAdapter tiTypeAdapter;
    @NotNull
    private final Lazy viewModel$delegate;
    @NotNull
    private String yearId;

    public static /* synthetic */ void a(RealExamEnterActivity realExamEnterActivity, AdapterView adapterView, View view, int i, long j) {
    }

    public static final /* synthetic */ void access$clearAdapter(RealExamEnterActivity realExamEnterActivity) {
    }

    public static final /* synthetic */ void access$clearChoose(RealExamEnterActivity realExamEnterActivity) {
    }

    public static final /* synthetic */ void access$createDetailDialog(RealExamEnterActivity realExamEnterActivity) {
    }

    public static final /* synthetic */ void access$getCheckList(RealExamEnterActivity realExamEnterActivity) {
    }

    public static final /* synthetic */ void access$getTimePickerView(RealExamEnterActivity realExamEnterActivity) {
    }

    public static final /* synthetic */ void access$resetAdapter(RealExamEnterActivity realExamEnterActivity, RealExamBottomInfo realExamBottomInfo) {
    }

    public static final /* synthetic */ void access$resetCheck(RealExamEnterActivity realExamEnterActivity) {
    }

    public static final /* synthetic */ void access$selectItemValue(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setCityId$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setCityName$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setFromOtherPageJump$p(RealExamEnterActivity realExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setFull$p(RealExamEnterActivity realExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setMListTempList$p(RealExamEnterActivity realExamEnterActivity, List list) {
    }

    public static final /* synthetic */ void access$setOptions1Items$p(RealExamEnterActivity realExamEnterActivity, List list) {
    }

    public static final /* synthetic */ void access$setOptions4Items$p(RealExamEnterActivity realExamEnterActivity, List list) {
    }

    public static final /* synthetic */ void access$setPaperCheckInfo$p(RealExamEnterActivity realExamEnterActivity, RealExamBottomInfo realExamBottomInfo) {
    }

    public static final /* synthetic */ void access$setPreStudentPaperId$p(RealExamEnterActivity realExamEnterActivity, long j) {
    }

    public static final /* synthetic */ void access$setProvinceId$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setProvinceName$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setProvinceNameToServer$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setStudySectionId$p(RealExamEnterActivity realExamEnterActivity, Integer num) {
    }

    public static final /* synthetic */ void access$setStudySectionName$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setTiTypeAdapter$p(RealExamEnterActivity realExamEnterActivity, TrueTiTypeAdapter trueTiTypeAdapter) {
    }

    public static final /* synthetic */ void access$setTrueType$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setTrueTypeId$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setYearId$p(RealExamEnterActivity realExamEnterActivity, String str) {
    }

    public static final /* synthetic */ void access$setZero$p(RealExamEnterActivity realExamEnterActivity, boolean z) {
    }

    public static final /* synthetic */ void access$showAreaPickerView(RealExamEnterActivity realExamEnterActivity) {
    }

    public static /* synthetic */ void b(RealExamEnterActivity realExamEnterActivity, int i, int i2, int i3, View view) {
    }

    public static /* synthetic */ void c(RealExamEnterActivity realExamEnterActivity, int i, int i2, int i3, View view) {
    }

    private final void checkStudySection(List<PeriodBean> list, String str) {
    }

    private final void checkStudySectionPaperBack(PaperBackBean paperBackBean) {
    }

    private final void clearAdapter() {
    }

    private final void clearChoose() {
    }

    private final void createDetailDialog() {
    }

    private final void getCheckList() {
    }

    private final void getTimePickerView() {
    }

    /* renamed from: getTimePickerView$lambda-44 */
    private static final void m442getTimePickerView$lambda-44(RealExamEnterActivity realExamEnterActivity, int i, int i2, int i3, View view) {
    }

    private final RealExamMaterialViewModel getViewModel() {
        return null;
    }

    private final void initLDbus() {
    }

    private final void resetAdapter(RealExamBottomInfo realExamBottomInfo) {
    }

    private final void resetCheck() {
    }

    private final void selectItemValue(String str) {
    }

    @SensorsDataInstrumented
    /* renamed from: selectItemValue$lambda-42 */
    private static final void m443selectItemValue$lambda-42(RealExamEnterActivity realExamEnterActivity, AdapterView adapterView, View view, int i, long j) {
    }

    private final void setSelection(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i) {
    }

    private final void showAreaPickerView() {
    }

    /* renamed from: showAreaPickerView$lambda-43 */
    private static final void m444showAreaPickerView$lambda-43(RealExamEnterActivity realExamEnterActivity, int i, int i2, int i3, View view) {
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    protected void onCreate(@Nullable Bundle bundle) {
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