package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;

public abstract class MsgTitleBarBinding extends ViewDataBinding {
    @NonNull
    public final AppCompatImageView ivBack;
    @NonNull
    public final TextView tvGetAllGold;
    @NonNull
    public final TextView tvTitle;

    protected MsgTitleBarBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.ivBack = appCompatImageView;
        this.tvGetAllGold = textView;
        this.tvTitle = textView2;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgTitleBarBinding) ViewDataBinding.bind(obj, view, R.layout.msg_title_bar);
    }

    @NonNull
    public static MsgTitleBarBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgTitleBarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgTitleBarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_title_bar, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgTitleBarBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgTitleBarBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_title_bar, null, false, obj);
    }
}