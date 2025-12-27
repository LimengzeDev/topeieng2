package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class NsefcLayoutEtiItemQuestionFragmentBinding extends ViewDataBinding {
    @NonNull
    public final FrameLayout rootLayout;

    protected NsefcLayoutEtiItemQuestionFragmentBinding(Object obj, View view, int i, FrameLayout frameLayout) {
        super(obj, view, i);
        this.rootLayout = frameLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcLayoutEtiItemQuestionFragmentBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_layout_eti_item_question_fragment);
    }

    @NonNull
    public static NsefcLayoutEtiItemQuestionFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcLayoutEtiItemQuestionFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcLayoutEtiItemQuestionFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_eti_item_question_fragment, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcLayoutEtiItemQuestionFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcLayoutEtiItemQuestionFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_eti_item_question_fragment, null, false, obj);
    }
}