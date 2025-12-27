package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class NsefcInspirationTabViewBinding extends ViewDataBinding {
    @NonNull
    public final ImageView ivArrow;
    @NonNull
    public final LinearLayout layout;
    @NonNull
    public final TextView tvQuestionItem;

    protected NsefcInspirationTabViewBinding(Object obj, View view, int i, ImageView imageView, LinearLayout linearLayout, TextView textView) {
        super(obj, view, i);
        this.ivArrow = imageView;
        this.layout = linearLayout;
        this.tvQuestionItem = textView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcInspirationTabViewBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_inspiration_tab_view);
    }

    @NonNull
    public static NsefcInspirationTabViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcInspirationTabViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcInspirationTabViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_inspiration_tab_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcInspirationTabViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcInspirationTabViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_inspiration_tab_view, null, false, obj);
    }
}