package com.tpln.realexam.mba.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tope365.readapp.maincomponent.ui.adapter.InitiationPassbookDetailAdapterV41;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.realexam.databinding.TpRealexamMbaActivityRealExamConfirmInfoLayoutBinding;
import com.tpln.realexam.mba.bean.MbaPaperHeading;
import com.tpln.realexam.mba.bean.MbaRealExamBottomInfo;
import com.tpln.realexam.mba.viewmodel.MbaRealExamMaterialViewModel;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\n\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\b\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u001cH\u0002J\r\u0010\u001d\u001a\u00020\u001aH\u0016¢\u0006\u0002\u0010\u001eJ\b\u0010\u001f\u001a\u00020\u001cH\u0016J\b\u0010 \u001a\u00020\u001cH\u0016J\b\u0010!\u001a\u00020\u001cH\u0016J\b\u0010\"\u001a\u00020\u001cH\u0016R\u001b\u0010\u0004\u001a\u00020\u00058BX\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u000bX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0004¢\u0006\u0002\n\u0000R\u001b\u0010\u0012\u001a\u00020\u00138BX\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0014\u0010\u0015¨\u0006#"}, d2 = {"Lcom/tpln/realexam/mba/activity/MbaRealExamConfirmInfoActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/realexam/databinding/TpRealexamMbaActivityRealExamConfirmInfoLayoutBinding;", "()V", "mAdapter", "Lcom/tpln/realexam/mba/adapter/QuestionChoosedAdapter;", "getMAdapter", "()Lcom/tpln/realexam/mba/adapter/QuestionChoosedAdapter;", "mAdapter$delegate", "Lkotlin/Lazy;", "mPaperAnotherName", "", "mProvinceId", "paperCheckInfo", "Lcom/tpln/realexam/mba/bean/MbaRealExamBottomInfo;", "paperHeadingList", "", "Lcom/tpln/realexam/mba/bean/MbaPaperHeading;", "viewModel", "Lcom/tpln/realexam/mba/viewmodel/MbaRealExamMaterialViewModel;", "getViewModel", "()Lcom/tpln/realexam/mba/viewmodel/MbaRealExamMaterialViewModel;", "viewModel$delegate", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "getPaperDetail", "", "getStatusColor", "()Ljava/lang/Integer;", "initArgus", "initData", "initObserve", "initView", "realexam_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "MBA真题确认信息页", path = "/mbarealexam/confirminfo")
/* compiled from: MbaRealExamConfirmInfoActivity.kt */
public final class MbaRealExamConfirmInfoActivity extends UiStateActivity<TpRealexamMbaActivityRealExamConfirmInfoLayoutBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @NotNull
    private final Lazy mAdapter$delegate;
    @NotNull
    private String mPaperAnotherName;
    @NotNull
    private String mProvinceId;
    @Nullable
    private MbaRealExamBottomInfo paperCheckInfo;
    @NotNull
    private final List<MbaPaperHeading> paperHeadingList;
    @NotNull
    private final Lazy viewModel$delegate;

    public static final /* synthetic */ void access$getPaperDetail(MbaRealExamConfirmInfoActivity mbaRealExamConfirmInfoActivity) {
    }

    private final InitiationPassbookDetailAdapterV41 getMAdapter() {
        return null;
    }

    private final void getPaperDetail() {
    }

    private final MbaRealExamMaterialViewModel getViewModel() {
        return null;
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
}