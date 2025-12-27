package com.tpln.smartpush.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.smartpush.R;

public abstract class FragmentPushBinding extends ViewDataBinding {
    @NonNull
    public final ImageView ivNetError;
    @NonNull
    public final ImageView jumpView;
    @NonNull
    public final RelativeLayout netError;
    @NonNull
    public final FrameLayout rootLayout;
    @NonNull
    public final TextView tvErrormsg;
    @NonNull
    public final TextView tvRetry;

    protected FragmentPushBinding(Object obj, View view, int i, ImageView imageView, ImageView imageView2, RelativeLayout relativeLayout, FrameLayout frameLayout, TextView textView, TextView textView2) {
        super(obj, view, i);
        this.ivNetError = imageView;
        this.jumpView = imageView2;
        this.netError = relativeLayout;
        this.rootLayout = frameLayout;
        this.tvErrormsg = textView;
        this.tvRetry = textView2;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (FragmentPushBinding) ViewDataBinding.bind(obj, view, R.layout.fragment_push);
    }

    @NonNull
    public static FragmentPushBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static FragmentPushBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (FragmentPushBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_push, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static FragmentPushBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (FragmentPushBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.fragment_push, null, false, obj);
    }
}