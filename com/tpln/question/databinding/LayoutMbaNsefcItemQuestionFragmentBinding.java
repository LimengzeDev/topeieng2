package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class LayoutMbaNsefcItemQuestionFragmentBinding extends ViewDataBinding {
    @NonNull
    public final NestedScrollView nsvContent;
    @NonNull
    public final LinearLayout rootLayout;

    protected LayoutMbaNsefcItemQuestionFragmentBinding(Object obj, View view, int i, NestedScrollView nestedScrollView, LinearLayout linearLayout) {
        super(obj, view, i);
        this.nsvContent = nestedScrollView;
        this.rootLayout = linearLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutMbaNsefcItemQuestionFragmentBinding) ViewDataBinding.bind(obj, view, R.layout.layout_mba_nsefc_item_question_fragment);
    }

    @NonNull
    public static LayoutMbaNsefcItemQuestionFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static LayoutMbaNsefcItemQuestionFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutMbaNsefcItemQuestionFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_mba_nsefc_item_question_fragment, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static LayoutMbaNsefcItemQuestionFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutMbaNsefcItemQuestionFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_mba_nsefc_item_question_fragment, null, false, obj);
    }
}