package com.tpln.classwork;

import com.tpln.classwork.entities.StuTaskDetail;
import com.tpln.classwork.entities.StudentTaskResponse;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0012\u0004\u0012\u00020\u00060\nJ$\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u000e2\u0014\u0010\t\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00060\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lcom/tpln/classwork/ClassworkViewModel;", "Lcom/tpln/mvvm/viewmodel/BaseViewModel;", "repository", "Lcom/tpln/classwork/ClassworkRepository;", "(Lcom/tpln/classwork/ClassworkRepository;)V", "getStudentTask", "", "pageNum", "", "callback", "Lkotlin/Function1;", "Lcom/tpln/classwork/entities/StudentTaskResponse;", "getTaskDetail", "studentTaskId", "", "Lcom/tpln/classwork/entities/StuTaskDetail;", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: ClassworkViewModel.kt */
public final class ClassworkViewModel extends BaseViewModel {
    @NotNull
    private final ClassworkRepository repository;

    public ClassworkViewModel(@NotNull ClassworkRepository classworkRepository) {
    }

    public /* synthetic */ ClassworkViewModel(ClassworkRepository classworkRepository, int i, DefaultConstructorMarker defaultConstructorMarker) {
    }

    public final void getStudentTask(int i, @NotNull Function1<? super StudentTaskResponse, Unit> function1) {
    }

    public final void getTaskDetail(@NotNull String str, @NotNull Function1<? super StuTaskDetail, Unit> function1) {
    }
}