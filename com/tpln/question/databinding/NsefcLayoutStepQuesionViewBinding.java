package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;
import com.tpln.question.widget.NestedScrollableHost;
import com.tpln.question.widget.SteptViewPager;
import com.tpln.question.widget.TabStepViewLayout;

public abstract class NsefcLayoutStepQuesionViewBinding extends ViewDataBinding {
    @NonNull
    public final NestedScrollableHost nshRoot;
    @NonNull
    public final RelativeLayout rlRoot;
    @NonNull
    public final TabStepViewLayout tlStepTabs;
    @NonNull
    public final SteptViewPager vpStep;

    protected NsefcLayoutStepQuesionViewBinding(Object obj, View view, int i, NestedScrollableHost nestedScrollableHost, RelativeLayout relativeLayout, TabStepViewLayout tabStepViewLayout, SteptViewPager steptViewPager) {
        super(obj, view, i);
        this.nshRoot = nestedScrollableHost;
        this.rlRoot = relativeLayout;
        this.tlStepTabs = tabStepViewLayout;
        this.vpStep = steptViewPager;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcLayoutStepQuesionViewBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_layout_step_quesion_view);
    }

    @NonNull
    public static NsefcLayoutStepQuesionViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcLayoutStepQuesionViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcLayoutStepQuesionViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_step_quesion_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcLayoutStepQuesionViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcLayoutStepQuesionViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_step_quesion_view, null, false, obj);
    }
}