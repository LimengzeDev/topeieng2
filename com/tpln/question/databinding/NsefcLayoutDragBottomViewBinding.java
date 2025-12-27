package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.widget.ExamTestViewPager;

public abstract class NsefcLayoutDragBottomViewBinding extends ViewDataBinding {
    @NonNull
    public final View dragView;
    @NonNull
    public final ExamTestViewPager pager;
    @NonNull
    public final RelativeLayout rlDragBottomView;
    @NonNull
    public final HorizontalScrollView tabScroll;
    @NonNull
    public final LinearLayout tabsLayout;

    protected NsefcLayoutDragBottomViewBinding(Object obj, View view, int i, View view2, ExamTestViewPager examTestViewPager, RelativeLayout relativeLayout, HorizontalScrollView horizontalScrollView, LinearLayout linearLayout) {
        super(obj, view, i);
        this.dragView = view2;
        this.pager = examTestViewPager;
        this.rlDragBottomView = relativeLayout;
        this.tabScroll = horizontalScrollView;
        this.tabsLayout = linearLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcLayoutDragBottomViewBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_layout_drag_bottom_view);
    }

    @NonNull
    public static NsefcLayoutDragBottomViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcLayoutDragBottomViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcLayoutDragBottomViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_drag_bottom_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcLayoutDragBottomViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcLayoutDragBottomViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_drag_bottom_view, null, false, obj);
    }
}