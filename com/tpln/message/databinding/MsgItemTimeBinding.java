package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;

public abstract class MsgItemTimeBinding extends ViewDataBinding {
    @Bindable
    protected String mTime;

    protected MsgItemTimeBinding(Object obj, View view, int i) {
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgItemTimeBinding) ViewDataBinding.bind(obj, view, R.layout.msg_item_time);
    }

    @NonNull
    public static MsgItemTimeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgItemTimeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgItemTimeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_time, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgItemTimeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgItemTimeBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_time, null, false, obj);
    }

    @Nullable
    public String getTime() {
        return this.mTime;
    }

    public abstract void setTime(@Nullable String str);
}