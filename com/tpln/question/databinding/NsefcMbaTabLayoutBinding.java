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

public abstract class NsefcMbaTabLayoutBinding extends ViewDataBinding {
    @NonNull
    public final TextView answerTv;
    @NonNull
    public final TextView indexTv;
    @NonNull
    public final View indicatorView;
    @NonNull
    public final LinearLayout layout;
    @NonNull
    public final View markIv;

    protected NsefcMbaTabLayoutBinding(Object obj, View view, int i, TextView textView, TextView textView2, View view2, LinearLayout linearLayout, View view3) {
        super(obj, view, i);
        this.answerTv = textView;
        this.indexTv = textView2;
        this.indicatorView = view2;
        this.layout = linearLayout;
        this.markIv = view3;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcMbaTabLayoutBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_mba_tab_layout);
    }

    @NonNull
    public static NsefcMbaTabLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcMbaTabLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcMbaTabLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_mba_tab_layout, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcMbaTabLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcMbaTabLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_mba_tab_layout, null, false, obj);
    }
}