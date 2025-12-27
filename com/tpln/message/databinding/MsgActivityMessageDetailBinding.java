package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;
import com.tpln.view.widget.xrecyclerview.XRecyclerView;

public abstract class MsgActivityMessageDetailBinding extends ViewDataBinding {
    @NonNull
    public final AppCompatImageView ivBack;
    @NonNull
    public final LinearLayout relContent;
    @NonNull
    public final TextView tvTitle;
    @NonNull
    public final XRecyclerView xrvRecyclerView;

    protected MsgActivityMessageDetailBinding(Object obj, View view, int i, AppCompatImageView appCompatImageView, LinearLayout linearLayout, TextView textView, XRecyclerView xRecyclerView) {
        super(obj, view, i);
        this.ivBack = appCompatImageView;
        this.relContent = linearLayout;
        this.tvTitle = textView;
        this.xrvRecyclerView = xRecyclerView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgActivityMessageDetailBinding) ViewDataBinding.bind(obj, view, R.layout.msg_activity_message_detail);
    }

    @NonNull
    public static MsgActivityMessageDetailBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgActivityMessageDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgActivityMessageDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_activity_message_detail, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgActivityMessageDetailBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgActivityMessageDetailBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_activity_message_detail, null, false, obj);
    }
}