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

public abstract class NsefcStepTabsLayoutLayoutBinding extends ViewDataBinding {
    @NonNull
    public final HorizontalScrollView tabScroll;
    @NonNull
    public final LinearLayout tabsLayout;

    protected NsefcStepTabsLayoutLayoutBinding(Object obj, View view, int i, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout) {
        super(obj, view, i);
        this.tabScroll = horizontalScrollView;
        this.tabsLayout = linearLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcStepTabsLayoutLayoutBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_step_tabs_layout_layout);
    }

    @NonNull
    public static NsefcStepTabsLayoutLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcStepTabsLayoutLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcStepTabsLayoutLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_step_tabs_layout_layout, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcStepTabsLayoutLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcStepTabsLayoutLayoutBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_step_tabs_layout_layout, null, false, obj);
    }
}