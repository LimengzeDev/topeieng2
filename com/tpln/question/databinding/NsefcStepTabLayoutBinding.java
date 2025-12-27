package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class NsefcStepTabLayoutBinding extends ViewDataBinding {
    @NonNull
    public final LinearLayout layout;
    @NonNull
    public final TextView tvQuestionItem;

    protected NsefcStepTabLayoutBinding(Object obj, View view, int i, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i);
        this.layout = linearLayout;
        this.tvQuestionItem = textView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcStepTabLayoutBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_step_tab_layout);
    }

    @NonNull
    public static NsefcStepTabLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcStepTabLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcStepTabLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_step_tab_layout, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcStepTabLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcStepTabLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_step_tab_layout, null, false, obj);
    }
}