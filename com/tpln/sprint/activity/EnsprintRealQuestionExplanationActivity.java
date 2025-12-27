package com.tpln.sprint.activity;

import android.view.KeyEvent;
import android.view.View;
import com.alibaba.android.arouter.facade.annotation.Autowired;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.mvvm.activity.UiStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import com.tpln.sprint.bean.CourseInfoBean;
import com.tpln.sprint.bean.SprintRealQuestionExpReturnBean;
import com.tpln.sprint.databinding.EnsprintActivityRealQuestionExpanationBinding;
import com.tpln.sprint.viewmodel.SprintRealQuestionViewModel;
import com.tpln.view.dialog.LoadingDialog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0005H\u0002J\n\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0014H\u0016J\b\u0010\u001b\u001a\u00020\u0014H\u0016J\b\u0010\u001c\u001a\u00020\u0014H\u0016J\b\u0010\u001d\u001a\u00020\u0014H\u0016J\u001a\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010!H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u0006\u001a\u00020\u00078FX\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\tR\u0012\u0010\f\u001a\u00020\r8\u0006@\u0006X\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0010\u0010\u0011¨\u0006\""}, d2 = {"Lcom/tpln/sprint/activity/EnsprintRealQuestionExplanationActivity;", "Lcom/tpln/mvvm/activity/UiStateActivity;", "Lcom/tpln/sprint/databinding/EnsprintActivityRealQuestionExpanationBinding;", "()V", "listenReadMode", "", "loadingDialog", "Lcom/tpln/view/dialog/LoadingDialog;", "getLoadingDialog", "()Lcom/tpln/view/dialog/LoadingDialog;", "loadingDialog$delegate", "Lkotlin/Lazy;", "msprintCourseId", "", "viewModel", "Lcom/tpln/sprint/viewmodel/SprintRealQuestionViewModel;", "getViewModel", "()Lcom/tpln/sprint/viewmodel/SprintRealQuestionViewModel;", "viewModel$delegate", "back", "", "isBack", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "", "initArgus", "initData", "initObserve", "initView", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "enSprint_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "真题详解说明页", path = "/sprint/realQuestionExplanation")
/* compiled from: EnsprintRealQuestionExplanationActivity.kt */
public final class EnsprintRealQuestionExplanationActivity extends UiStateActivity<EnsprintActivityRealQuestionExpanationBinding> {
    @NotNull
    public Map<Integer, View> _$_findViewCache;
    private boolean listenReadMode;
    @NotNull
    private final Lazy loadingDialog$delegate;
    @NotNull
    @Autowired(name = "SPRINTCOURSEID")
    @JvmField
    public String msprintCourseId;
    @NotNull
    private final Lazy viewModel$delegate;

    public static /* synthetic */ void a(EnsprintRealQuestionExplanationActivity ensprintRealQuestionExplanationActivity, SprintRealQuestionExpReturnBean sprintRealQuestionExpReturnBean) {
    }

    public static final /* synthetic */ void access$back(EnsprintRealQuestionExplanationActivity ensprintRealQuestionExplanationActivity, boolean z) {
    }

    public static final /* synthetic */ void access$setListenReadMode$p(EnsprintRealQuestionExplanationActivity ensprintRealQuestionExplanationActivity, boolean z) {
    }

    public static /* synthetic */ void b(EnsprintRealQuestionExplanationActivity ensprintRealQuestionExplanationActivity, CourseInfoBean courseInfoBean) {
    }

    private final void back(boolean z) {
    }

    private final SprintRealQuestionViewModel getViewModel() {
        return null;
    }

    /* renamed from: initObserve$lambda-1 */
    private static final void m494initObserve$lambda-1(EnsprintRealQuestionExplanationActivity ensprintRealQuestionExplanationActivity, SprintRealQuestionExpReturnBean sprintRealQuestionExpReturnBean) {
    }

    /* renamed from: initObserve$lambda-3 */
    private static final void m495initObserve$lambda-3(EnsprintRealQuestionExplanationActivity ensprintRealQuestionExplanationActivity, CourseInfoBean courseInfoBean) {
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
    public final LoadingDialog getLoadingDialog() {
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

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        return false;
    }
}