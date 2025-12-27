package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.widget.NestedScrollView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class LayoutNsefcItemNoDrayFragmentBinding extends ViewDataBinding {
    @NonNull
    public final NestedScrollView nestedScrollView;
    @NonNull
    public final FrameLayout rootLayout;

    protected LayoutNsefcItemNoDrayFragmentBinding(Object obj, View view, int i, NestedScrollView nestedScrollView, FrameLayout frameLayout) {
        super(obj, view, i);
        this.nestedScrollView = nestedScrollView;
        this.rootLayout = frameLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (LayoutNsefcItemNoDrayFragmentBinding) ViewDataBinding.bind(obj, view, R.layout.layout_nsefc_item_no_dray_fragment);
    }

    @NonNull
    public static LayoutNsefcItemNoDrayFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static LayoutNsefcItemNoDrayFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (LayoutNsefcItemNoDrayFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_nsefc_item_no_dray_fragment, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static LayoutNsefcItemNoDrayFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (LayoutNsefcItemNoDrayFragmentBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.layout_nsefc_item_no_dray_fragment, null, false, obj);
    }
}