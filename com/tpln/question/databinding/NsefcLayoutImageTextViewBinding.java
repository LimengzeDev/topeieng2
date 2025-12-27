package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class NsefcLayoutImageTextViewBinding extends ViewDataBinding {
    @NonNull
    public final LinearLayout contentLayout;

    protected NsefcLayoutImageTextViewBinding(Object obj, View view, int i, LinearLayout linearLayout) {
        super(obj, view, i);
        this.contentLayout = linearLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcLayoutImageTextViewBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_layout_image_text_view);
    }

    @NonNull
    public static NsefcLayoutImageTextViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcLayoutImageTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcLayoutImageTextViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_image_text_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcLayoutImageTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcLayoutImageTextViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_image_text_view, null, false, obj);
    }
}