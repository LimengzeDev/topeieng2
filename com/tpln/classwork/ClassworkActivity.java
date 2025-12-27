package com.tpln.classwork;

import android.content.Intent;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tpln.classword.databinding.StuTaskActivityListBinding;
import com.tpln.classwork.adapter.StudentTaskAdapter;
import com.tpln.mvvm.activity.UiBarStateActivity;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import kotlin.Lazy;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0016J\b\u0010\u0013\u001a\u00020\u0005H\u0016J\b\u0010\u0014\u001a\u00020\u0015H\u0016J\b\u0010\u0016\u001a\u00020\u0015H\u0016J\b\u0010\u0017\u001a\u00020\u0015H\u0016J\b\u0010\u0018\u001a\u00020\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0005H\u0002J\"\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u00052\b\u0010\"\u001a\u0004\u0018\u00010#H\u0014J\b\u0010$\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u001b\u0010\u000b\u001a\u00020\f8BX\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\r\u0010\u000e¨\u0006%"}, d2 = {"Lcom/tpln/classwork/ClassworkActivity;", "Lcom/tpln/mvvm/activity/UiBarStateActivity;", "Lcom/tpln/classword/databinding/StuTaskActivityListBinding;", "()V", "lastVisibleItem", "", "mAdapter", "Lcom/tpln/classwork/adapter/StudentTaskAdapter;", "mCurrentPage", "mLayoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "mViewModel", "Lcom/tpln/classwork/ClassworkViewModel;", "getMViewModel", "()Lcom/tpln/classwork/ClassworkViewModel;", "mViewModel$delegate", "Lkotlin/Lazy;", "bindVm", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "getLayoutId", "initData", "", "initObserve", "initView", "isShowBack", "", "loadPage", "loadPageWithId", "clickTaskId", "", "dataPage", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "setNavigationBarBgRes", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
@Route(name = "作业列表", path = "/stu_task/list")
/* compiled from: ClassworkActivity.kt */
public final class ClassworkActivity extends UiBarStateActivity<StuTaskActivityListBinding> {
    private int lastVisibleItem;
    @Nullable
    private StudentTaskAdapter mAdapter;
    private int mCurrentPage;
    @Nullable
    private LinearLayoutManager mLayoutManager;
    @NotNull
    private final Lazy mViewModel$delegate;

    public static final /* synthetic */ void access$loadPage(ClassworkActivity classworkActivity) {
    }

    public static final /* synthetic */ void access$setLastVisibleItem$p(ClassworkActivity classworkActivity, int i) {
    }

    public static final /* synthetic */ void access$setMCurrentPage$p(ClassworkActivity classworkActivity, int i) {
    }

    private final ClassworkViewModel getMViewModel() {
        return null;
    }

    private final void loadPage() {
    }

    private final void loadPageWithId(String str, int i) {
    }

    @NotNull
    public BaseViewModel bindVm() {
        return null;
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

    public boolean isShowBack() {
        return true;
    }

    protected void onActivityResult(int i, int i2, @Nullable Intent intent) {
    }

    public int setNavigationBarBgRes() {
        return 0;
    }
}