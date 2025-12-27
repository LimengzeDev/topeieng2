package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class NsefcNoDrayTabsLayoutLayoutBinding extends ViewDataBinding {
    @NonNull
    public final HorizontalScrollView tabScroll;
    @NonNull
    public final LinearLayout tabsLayout;

    protected NsefcNoDrayTabsLayoutLayoutBinding(Object obj, View view, int i, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout) {
        super(obj, view, i);
        this.tabScroll = horizontalScrollView;
        this.tabsLayout = linearLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcNoDrayTabsLayoutLayoutBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_no_dray_tabs_layout_layout);
    }

    @NonNull
    public static NsefcNoDrayTabsLayoutLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcNoDrayTabsLayoutLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcNoDrayTabsLayoutLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_no_dray_tabs_layout_layout, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcNoDrayTabsLayoutLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcNoDrayTabsLayoutLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_no_dray_tabs_layout_layout, null, false, obj);
    }
}