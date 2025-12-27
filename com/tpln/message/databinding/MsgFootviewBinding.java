package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;

public abstract class MsgFootviewBinding extends ViewDataBinding {
    @NonNull
    public final LinearLayout llContent;
    @NonNull
    public final ProgressBar progress;
    @NonNull
    public final TextView tvTips;

    protected MsgFootviewBinding(Object obj, View view, int i, LinearLayout linearLayout, ProgressBar progressBar, TextView textView) {
        super(obj, view, i);
        this.llContent = linearLayout;
        this.progress = progressBar;
        this.tvTips = textView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgFootviewBinding) ViewDataBinding.bind(obj, view, R.layout.msg_footview);
    }

    @NonNull
    public static MsgFootviewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgFootviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgFootviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_footview, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgFootviewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgFootviewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_footview, null, false, obj);
    }
}