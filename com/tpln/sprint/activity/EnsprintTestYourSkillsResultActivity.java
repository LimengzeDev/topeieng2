package com.tpln.sprint.activity;

import android.content.Intent;
import android.graphics.Typeface;
import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.SprintWriteReturnBean;
import com.tpln.sprint.databinding.EnsprintActivityTestYourSkillsResultBinding;
import com.tpln.sprint.viewmodel.SprintIntegratedTrainingResultViewModel;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0019\u001a\u00020\u001aH\u0002J\n\u0010\u001b\u001a\u0004\u0018\u00010\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0005H\u0002J\u0006\u0010\u001e\u001a\u00020\rJ\u0006\u0010\u001f\u001a\u00020\rJ\b\u0010 \u001a\u00020\u0005H\u0016J\b\u0010!\u001a\u00020\u001aH\u0016J\b\u0010\"\u001a\u00020\u001aH\u0016J\b\u0010#\u001a\u00020\u001aH\u0016J\b\u0010$\u001a\u00020\u001aH\u0016J\"\u0010%\u001a\u00020\u001a2\u0006\u0010&\u001a\u00020\u00052\u0006\u0010'\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\u001a\u0010*\u001a\u00020\u00072\u0006\u0010+\u001a\u00020\u00052\b\u0010,\u001a\u0004\u0018\u00010-H\u0016R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\u00058\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000e\u001a\u00020\u000f8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006."}, d2 = {"Lcom/tpln/sprint/activity/EnsprintTestYourSkillsResultActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityTestYourSkillsResultBinding;", "()V", "covertIndexType", "", "isLastLeftStep", "", "itResultBean", "Lcom/tpln/sprint/bean/SprintWriteReturnBean;", "mCurrentMenuLeftStep", "mCurrentStep", "mMenuStepName", "", "remainTime", "", "sprintCourseId", "typeFace", "Landroid/graphics/Typeface;", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingResultViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintIntegratedTrainingResultViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "back", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getCurrentProgress", "getEditContext", "getEvaluateContext", "getLayoutId", "initArgus", "initData", "initObserve", "initView", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "小试身手结果页", path = "/sprint/testyour/skills")
/* compiled from: EnsprintTestYourSkillsResultActivity.kt */
public final class EnsprintTestYourSkillsResultActivity extends UiStateActivity<EnsprintActivityTestYourSkillsResultBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    @Autowired(name = "COVERT_INDEX_TYPE_KEY")
    @JvmField
    public int covertIndexType;
    @Autowired(name = "IS_LAST_LEFT_STEP_KEY")
    @JvmField
    public boolean isLastLeftStep;
    @Autowired(name = "SPRINT_DATA")
    @Nullable
    @JvmField
    public SprintWriteReturnBean itResultBean;
    @Autowired(name = "M_CURRENT_MENU_LEFT_STEP_KEY")
    @JvmField
    public int mCurrentMenuLeftStep;
    @Autowired(name = "M_CURRENT_STEP_KEY")
    @JvmField
    public int mCurrentStep;
    @NotNull
    @Autowired(name = "M_MENU_STEP_NAME_KEY")
    @JvmField
    public String mMenuStepName;
    @Autowired(name = "special_question_time")
    @JvmField
    public long remainTime;
    @NotNull
    @Autowired(name = "secondCourseId")
    @JvmField
    public String sprintCourseId;
    @Nullable
    private Typeface typeFace;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(EnsprintTestYourSkillsResultActivity ensprintTestYourSkillsResultActivity, Object obj) {
    }

    public static final /* synthetic */ void access$back(EnsprintTestYourSkillsResultActivity ensprintTestYourSkillsResultActivity) {
    }

    public static /* synthetic */ void b(EnsprintTestYourSkillsResultActivity ensprintTestYourSkillsResultActivity, Object obj) {
    }

    private final void back() {
    }

    private final int getCurrentProgress() {
        return 0;
    }

    private final SprintIntegratedTrainingResultViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-0 */
    private static final void m500initObserve$lambda-0(EnsprintTestYourSkillsResultActivity ensprintTestYourSkillsResultActivity, Object obj) {
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m501initObserve$lambda-1(EnsprintTestYourSkillsResultActivity ensprintTestYourSkillsResultActivity, Object obj) {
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
    public final String getEditContext() {
        return null;
    }

    @NotNull
    public final String getEvaluateContext() {
        return null;
    }

    public int getLayoutId() {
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

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }
}