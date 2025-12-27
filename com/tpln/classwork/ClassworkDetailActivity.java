package com.tpln.classwork;

import android.annotation.SuppressLint;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.classword.databinding.StuTaskActivityDetailBinding;
import com.tpln.classwork.adapter.StuTaskDetailAdapter;
import com.tpln.classwork.entities.StuTask;
import com.tpln.classwork.entities.StuTaskDetail;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Route(name = "作业详情", path = "/stu_task/detail")
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001)B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\u0018\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001c\u001a\u00020\u0015H\u0002J\u0018\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u0015H\u0002J\b\u0010\u001f\u001a\u00020\u0005H\u0016J\b\u0010 \u001a\u00020\u0019H\u0002J\b\u0010!\u001a\u00020\u0019H\u0016J\b\u0010\"\u001a\u00020\u0019H\u0016J\b\u0010#\u001a\u00020\u0019H\u0016J\b\u0010$\u001a\u00020\u0019H\u0017J\b\u0010%\u001a\u00020&H\u0016J\b\u0010'\u001a\u00020\u0019H\u0016J\b\u0010(\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\f\u001a\u00020\r8BX\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u000e¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lcom/tpln/classwork/ClassworkDetailActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/classword/databinding/StuTaskActivityDetailBinding;", "()V", "closeCode", "", "mAdapter", "Lcom/tpln/classwork/adapter/StuTaskDetailAdapter;", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mStuTask", "Lcom/tpln/classwork/entities/StuTask;", "mViewModel", "Lcom/tpln/classwork/ClassworkViewModel;", "getMViewModel", "()Lcom/tpln/classwork/ClassworkViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "selectTask", "Lcom/tpln/classwork/entities/StuTaskDetail;", "studentTaskId", "", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "finish", "", "getEtiDataByStage", "stage", "taskId", "getEtiStage", "courseId", "getLayoutId", "getTaskDetail", "initArgus", "initData", "initObserve", "initView", "isShowBack", "", "resumeRemoteData", "setNavigationBarBgRes", "Companion", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ClassworkDetailActivity.kt */
public final class ClassworkDetailActivity extends UiBarStateActivity<StuTaskActivityDetailBinding> {
    @NotNull
    public static final Companion Companion = new Companion();
    public static final int resultCode = 12354;
    private int closeCode;
    @Nullable
    private StuTaskDetailAdapter mAdapter;
    @Nullable
    private LinearLayoutManager mLayoutManager;
    @Nullable
    private StuTask mStuTask;
    @NotNull
    private final Lazy mViewModel$delegate;
    @Nullable
    private StuTaskDetail selectTask;
    @Nullable
    private String studentTaskId;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004XT¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/tpln/classwork/ClassworkDetailActivity$Companion;", "", "()V", "resultCode", "", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
    /* compiled from: ClassworkDetailActivity.kt */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void a(ClassworkDetailActivity classworkDetailActivity) {
    }

    public static final /* synthetic */ void access$getEtiStage(ClassworkDetailActivity classworkDetailActivity, String str, String str2) {
    }

    public static final /* synthetic */ void access$setCloseCode$p(ClassworkDetailActivity classworkDetailActivity, int i) {
    }

    public static final /* synthetic */ void access$setSelectTask$p(ClassworkDetailActivity classworkDetailActivity, StuTaskDetail stuTaskDetail) {
    }

    public static final /* synthetic */ void access$setStudentTaskId$p(ClassworkDetailActivity classworkDetailActivity, String str) {
    }

    private final void getEtiDataByStage(int i, String str) {
    }

    private final void getEtiStage(String str, String str2) {
    }

    private final ClassworkViewModel getMViewModel() {
        return null;
    }

    private final void getTaskDetail() {
    }

    /* renamed from: initView$lambda-0 */
    private static final void m100initView$lambda-0(ClassworkDetailActivity classworkDetailActivity) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
    }

    public void finish() {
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

    @SuppressLint({"SetTextI18n"})
    public void initView() {
    }

    public boolean isShowBack() {
        return true;
    }

    public void resumeRemoteData() {
    }

    public int setNavigationBarBgRes() {
        return 0;
    }
}