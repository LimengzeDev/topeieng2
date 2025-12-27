package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.classword.R;

public abstract class StuTaskActivityListBinding extends ViewDataBinding {
    @NonNull
    public final TextView noDataTv;
    @NonNull
    public final RecyclerView recyclerView;
    @NonNull
    public final RelativeLayout relContent;

    protected StuTaskActivityListBinding(Object obj, View view, int i, TextView textView, RecyclerView recyclerView, RelativeLayout relativeLayout) {
        super(obj, view, i);
        this.noDataTv = textView;
        this.recyclerView = recyclerView;
        this.relContent = relativeLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (StuTaskActivityListBinding) ViewDataBinding.bind(obj, view, R.layout.stu_task_activity_list);
    }

    @NonNull
    public static StuTaskActivityListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static StuTaskActivityListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (StuTaskActivityListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.stu_task_activity_list, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static StuTaskActivityListBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (StuTaskActivityListBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.stu_task_activity_list, null, false, obj);
    }
}