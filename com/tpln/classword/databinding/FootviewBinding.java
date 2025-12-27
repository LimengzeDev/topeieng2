package com.tpln.classword.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.R;

public abstract class FootviewBinding extends ViewDataBinding {
    @NonNull
    public final LinearLayout llContent;
    @NonNull
    public final ProgressBar progress;
    @NonNull
    public final TextView tips;

    protected FootviewBinding(Object obj, View view, int i, LinearLayout linearLayout, ProgressBar progressBar, TextView textView) {
        super(obj, view, i);
        this.llContent = linearLayout;
        this.progress = progressBar;
        this.tips = textView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FootviewBinding) ViewDataBinding.bind(obj, view, R.layout.footview);
    }

    @NonNull
    public static FootviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static FootviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FootviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.footview, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static FootviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FootviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.footview, null, false, obj);
    }
}