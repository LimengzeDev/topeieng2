package com.tpln.sprint.activity;

import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.core.router.provider.LexiconProvider;
import com.tpln.core.utils.StateViewController;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.Catalogue;
import com.tpln.sprint.bean.CatalogueBean;
import com.tpln.sprint.databinding.ActivityCatloguePageBinding;
import com.tpln.sprint.viewmodel.CataloguePageViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000Y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0006H\u0016J\b\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\"H\u0016J\b\u0010$\u001a\u00020\"H\u0016J\b\u0010%\u001a\u00020\"H\u0016J\b\u0010&\u001a\u00020'H\u0016J\b\u0010(\u001a\u00020'H\u0016J\u000e\u0010)\u001a\u00020\"2\u0006\u0010*\u001a\u00020+J\b\u0010,\u001a\u00020\"H\u0014J\b\u0010-\u001a\u00020\u0006H\u0016R\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u0010\u0010\u000b\u001a\u00020\fX\u0004¢\u0006\u0004\n\u0002\u0010\rR\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0010\u001a\u00020\u00118BX\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013R\u0012\u0010\u0016\u001a\u00020\u00178\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0018\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\b\"\u0004\b\u001a\u0010\nR\u001a\u0010\u001b\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\n¨\u0006."}, d2 = {"Lcom/tpln/sprint/activity/CataloguePageActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/sprint/databinding/ActivityCatloguePageBinding;", "Lcom/tpln/core/utils/StateViewController;", "()V", "bigType", "", "getBigType", "()I", "setBigType", "(I)V", "catalogueAdapter", "com/tpln/sprint/activity/CataloguePageActivity$catalogueAdapter$1", "Lcom/tpln/sprint/activity/CataloguePageActivity$catalogueAdapter$1;", "lexiconProvider", "Lcom/tpln/core/router/provider/LexiconProvider;", "mViewModel", "Lcom/tpln/sprint/viewmodel/CataloguePageViewModel;", "getMViewModel", "()Lcom/tpln/sprint/viewmodel/CataloguePageViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "sprintCourseName", "", "sprintUnitId", "getSprintUnitId", "setSprintUnitId", "unit", "getUnit", "setUnit", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initArgus", "", "initData", "initObserve", "initView", "isShowEmptyButton", "", "isShowRetryButton", "itemClock", "itemBean", "Lcom/tpln/sprint/bean/CatalogueBean;", "onResume", "setNavigationBarBgRes", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "专项训练，综合训练 目录页", path = "/sprint/catalogueList")
/* compiled from: CataloguePageActivity.kt */
public final class CataloguePageActivity extends UiBarStateActivity<ActivityCatloguePageBinding> implements StateViewController {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private int bigType;
    @NotNull
    private final CataloguePageActivity$catalogueAdapter$1 catalogueAdapter;
    @Nullable
    private LexiconProvider lexiconProvider;
    @NotNull
    private final Lazy mViewModel$delegate;
    @NotNull
    @Autowired(name = "SPRINTCOURSENAME")
    @JvmField
    public String sprintCourseName;
    private int sprintUnitId;
    private int unit;

    public static /* synthetic */ void a(CataloguePageActivity cataloguePageActivity, Catalogue catalogue) {
    }

    private final CataloguePageViewModel getMViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m479initObserve$lambda-3(CataloguePageActivity cataloguePageActivity, Catalogue catalogue) {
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

    public final int getBigType() {
        return 0;
    }

    public int getLayoutId() {
        return 0;
    }

    public final int getSprintUnitId() {
        return 0;
    }

    public final int getUnit() {
        return 0;
    }

    public void initArgus() {
    }

    public void initData() {
    }

    public void initObserve() {
    }

    public void initView() {
    }

    public boolean isShowEmptyButton() {
        return false;
    }

    public boolean isShowRetryButton() {
        return true;
    }

    public final void itemClock(@NotNull CatalogueBean catalogueBean) {
    }

    protected void onResume() {
    }

    public final void setBigType(int i) {
    }

    public int setNavigationBarBgRes() {
        return 0;
    }

    public final void setSprintUnitId(int i) {
    }

    public final void setUnit(int i) {
    }
}