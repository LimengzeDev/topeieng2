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

public abstract class MsgFragmentNetErrorBinding extends ViewDataBinding {
    @NonNull
    public final AppCompatImageView ivNetError;
    @NonNull
    public final RelativeLayout relNetError;
    @NonNull
    public final TextView tvErrormsg;

    protected MsgFragmentNetErrorBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, RelativeLayout relativeLayout, TextView textView) {
        super(obj, view, i);
        this.ivNetError = appCompatImageView;
        this.relNetError = relativeLayout;
        this.tvErrormsg = textView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgFragmentNetErrorBinding) ViewDataBinding.bind(obj, view, R.layout.msg_fragment_net_error);
    }

    @NonNull
    public static MsgFragmentNetErrorBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgFragmentNetErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgFragmentNetErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_fragment_net_error, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgFragmentNetErrorBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgFragmentNetErrorBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_fragment_net_error, null, false, obj);
    }
}