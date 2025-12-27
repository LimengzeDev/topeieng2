package com.tpln.message.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.Bindable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.message.R;
import com.tpln.message.model.NameValuePairs;

public abstract class MsgItemJinbiBinding extends ViewDataBinding {
    @Bindable
    protected NameValuePairs mNameValue;
    @Bindable
    protected String mTime;
    @NonNull
    public final TextView messageTvLingQu;
    @NonNull
    public final TextView tvGoldCount;
    @NonNull
    public final TextView tvMessage;
    @NonNull
    public final TextView tvTeacherComment;

    protected MsgItemJinbiBinding(Object obj, View view, int i, TextView textView, TextView textView2, TextView textView3, TextView textView4) {
        super(obj, view, i);
        this.messageTvLingQu = textView;
        this.tvGoldCount = textView2;
        this.tvMessage = textView3;
        this.tvTeacherComment = textView4;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (MsgItemJinbiBinding) ViewDataBinding.bind(obj, view, R.layout.msg_item_jinbi);
    }

    @NonNull
    public static MsgItemJinbiBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static MsgItemJinbiBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (MsgItemJinbiBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_jinbi, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static MsgItemJinbiBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (MsgItemJinbiBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.msg_item_jinbi, null, false, obj);
    }

    @Nullable
    public NameValuePairs getNameValue() {
        return this.mNameValue;
    }

    @Nullable
    public String getTime() {
        return this.mTime;
    }

    public abstract void setNameValue(@Nullable NameValuePairs nameValuePairs);

    public abstract void setTime(@Nullable String str);
}