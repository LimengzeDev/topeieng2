package com.tpln.classwork;

import android.app.Activity;
import com.alibaba.android.arouter.facade.template.IProvider;
import com.tpln.classwork.entities.GEVideoInfo;
import com.tpln.classwork.entities.TaskInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, d2 = {"Lcom/tpln/classwork/TaskProvider;", "Lcom/alibaba/android/arouter/facade/template/IProvider;", "toMed", "", "activity", "Landroid/app/Activity;", "taskInfo", "Lcom/tpln/classwork/entities/TaskInfo;", "geVideoInfo", "Lcom/tpln/classwork/entities/GEVideoInfo;", "classwork_release"}, k = 1, mv = {1, 6, 0}, xi = 48)
/* compiled from: TaskProvider.kt */
public interface TaskProvider extends IProvider {
    void toMed(@NotNull Activity activity, @NotNull TaskInfo taskInfo, @NotNull GEVideoInfo gEVideoInfo);
}