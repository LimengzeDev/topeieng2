package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.widget.TabNoDrayViewLayout;

public abstract class NsefcLayoutNoDragViewBinding extends ViewDataBinding {
    @NonNull
    public final RelativeLayout rlRoot;
    @NonNull
    public final FrameLayout rootLayout;
    @NonNull
    public final TabNoDrayViewLayout tlTabs;

    protected NsefcLayoutNoDragViewBinding(Object obj, View view, int i, RelativeLayout relativeLayout, FrameLayout frameLayout, TabNoDrayViewLayout tabNoDrayViewLayout) {
        super(obj, view, i);
        this.rlRoot = relativeLayout;
        this.rootLayout = frameLayout;
        this.tlTabs = tabNoDrayViewLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcLayoutNoDragViewBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_layout_no_drag_view);
    }

    @NonNull
    public static NsefcLayoutNoDragViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcLayoutNoDragViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcLayoutNoDragViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_no_drag_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcLayoutNoDragViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcLayoutNoDragViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_no_drag_view, null, false, obj);
    }
}