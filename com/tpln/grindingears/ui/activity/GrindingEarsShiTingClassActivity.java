package com.tpln.grindingears.ui.activity;

import android.view.View;
import com.tpln.grindingears.bean.GEStudentConfigModel;
import com.tpln.grindingears.bean.GEVideoInfo;
import com.tpln.grindingears.bean.GeBaseListDataModel;
import com.tpln.grindingears.databinding.ActivityGrindingEarsShitingClassBinding;
import com.tpln.grindingears.viewmodel.GEVideoPlayViewModel;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\fH\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0013H\u0016J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016J\u0016\u0010\u0018\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0002J\b\u0010\u001c\u001a\u00020\u0016H\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016J\b\u0010\u001e\u001a\u00020\bH\u0016J\b\u0010\u001f\u001a\u00020\u0016H\u0014J\b\u0010 \u001a\u00020\u0016H\u0014R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006!"}, d2 = {"Lcom/tpln/grindingears/ui/activity/GrindingEarsShiTingClassActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/grindingears/databinding/ActivityGrindingEarsShitingClassBinding;", "()V", "filmId", "", "filmKind", "loadPageTab", "", "videoCategoryName", "", "viewModel", "Lcom/tpln/grindingears/viewmodel/GEVideoPlayViewModel;", "getViewModel", "()Lcom/tpln/grindingears/viewmodel/GEVideoPlayViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "bindVm", "getDialogLoadingIcon", "", "getLayoutId", "initData", "", "initObserve", "initVideoList", "records", "", "Lcom/tpln/grindingears/bean/GEVideoInfo;", "initView", "isShowEmptyWithNoData", "isShowProtection", "onDestroy", "onResume", "grindingears_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: GrindingEarsShiTingClassActivity.kt */
public final class GrindingEarsShiTingClassActivity extends UiStateActivity<ActivityGrindingEarsShitingClassBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private long filmId;
    private long filmKind;
    private boolean loadPageTab;
    @NotNull
    private String videoCategoryName;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(GrindingEarsShiTingClassActivity grindingEarsShiTingClassActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    public static final /* synthetic */ void access$setFilmId$p(GrindingEarsShiTingClassActivity grindingEarsShiTingClassActivity, long j) {
    }

    public static final /* synthetic */ void access$setFilmKind$p(GrindingEarsShiTingClassActivity grindingEarsShiTingClassActivity, long j) {
    }

    public static /* synthetic */ void b(GrindingEarsShiTingClassActivity grindingEarsShiTingClassActivity, GeBaseListDataModel geBaseListDataModel) {
    }

    private final GEVideoPlayViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m325initObserve$lambda-0(GrindingEarsShiTingClassActivity grindingEarsShiTingClassActivity, GEStudentConfigModel gEStudentConfigModel) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m326initObserve$lambda-1(GrindingEarsShiTingClassActivity grindingEarsShiTingClassActivity, GeBaseListDataModel geBaseListDataModel) {
    }

    private final void initVideoList(List<GEVideoInfo> list) {
    }

    public void _$_clearFindViewByIdCache() {
    }

    @Nullable
    public View _$_findCachedViewById(int i) {
        return null;
    }

    public BaseViewModel bindVm() {
        return null;
    }

    public int getDialogLoadingIcon() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isShowEmptyWithNoData() {
        return false;
    }

    public boolean isShowProtection() {
        return true;
    }

    protected void onDestroy() {
    }

    protected void onResume() {
    }
}