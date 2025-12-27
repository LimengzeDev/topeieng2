package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import androidx.recyclerview.widget.RecyclerView;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;
import com.tpln.view.widget.iv.round.RoundImageView;

public abstract class MsgFragmentMessageBinding extends ViewDataBinding {
    @NonNull
    public final RoundImageView ivTitleBg;
    @NonNull
    public final RecyclerView recyclerView;
    @NonNull
    public final RelativeLayout relContent;

    protected MsgFragmentMessageBinding(Object obj, View view, int i, RoundImageView roundImageView, RecyclerView recyclerView, RelativeLayout relativeLayout) {
        super(obj, view, i);
        this.ivTitleBg = roundImageView;
        this.recyclerView = recyclerView;
        this.relContent = relativeLayout;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgFragmentMessageBinding) ViewDataBinding.bind(obj, view, R.layout.msg_fragment_message);
    }

    @NonNull
    public static MsgFragmentMessageBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgFragmentMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgFragmentMessageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_fragment_message, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgFragmentMessageBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgFragmentMessageBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_fragment_message, null, false, obj);
    }
}