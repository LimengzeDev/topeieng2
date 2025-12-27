package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;

public abstract class MsgFragmentEmptyBinding extends ViewDataBinding {
    @NonNull
    public final AppCompatImageView ivEmpty;
    @NonNull
    public final RelativeLayout relContent;
    @NonNull
    public final TextView tvEmpty;

    protected MsgFragmentEmptyBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, RelativeLayout relativeLayout, TextView textView) {
        super(obj, view, i);
        this.ivEmpty = appCompatImageView;
        this.relContent = relativeLayout;
        this.tvEmpty = textView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgFragmentEmptyBinding) ViewDataBinding.bind(obj, view, R.layout.msg_fragment_empty);
    }

    @NonNull
    public static MsgFragmentEmptyBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgFragmentEmptyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgFragmentEmptyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_fragment_empty, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgFragmentEmptyBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgFragmentEmptyBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_fragment_empty, null, false, obj);
    }
}