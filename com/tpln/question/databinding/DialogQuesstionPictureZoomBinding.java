package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class DialogQuesstionPictureZoomBinding extends ViewDataBinding {
    @NonNull
    public final ImageView ivZoom;

    protected DialogQuesstionPictureZoomBinding(Object obj, View view, int i, ImageView imageView) {
        super(obj, view, i);
        this.ivZoom = imageView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (DialogQuesstionPictureZoomBinding) ViewDataBinding.bind(obj, view, R.layout.dialog_quesstion_picture_zoom);
    }

    @NonNull
    public static DialogQuesstionPictureZoomBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static DialogQuesstionPictureZoomBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (DialogQuesstionPictureZoomBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_quesstion_picture_zoom, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static DialogQuesstionPictureZoomBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (DialogQuesstionPictureZoomBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.dialog_quesstion_picture_zoom, null, false, obj);
    }
}