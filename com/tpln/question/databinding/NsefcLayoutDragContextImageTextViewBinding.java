package com.tpln.question.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.databinding.ViewDataBinding;
import com.tpln.classword.databinding.DialogHomeworkHomeBinding;
import com.tpln.question.R;

public abstract class NsefcLayoutDragContextImageTextViewBinding extends ViewDataBinding {
    @NonNull
    public final LinearLayout contentLayout;
    @NonNull
    public final TextView headingTv;
    @NonNull
    public final RelativeLayout rlTitle;
    @NonNull
    public final View vEmpty;
    @NonNull
    public final ImageView writeImg;

    protected NsefcLayoutDragContextImageTextViewBinding(Object obj, View view, int i, LinearLayout linearLayout, TextView textView, RelativeLayout relativeLayout, View view2, ImageView imageView) {
        super(obj, view, i);
        this.contentLayout = linearLayout;
        this.headingTv = textView;
        this.rlTitle = relativeLayout;
        this.vEmpty = view2;
        this.writeImg = imageView;
    }

    public static DialogHomeworkHomeBinding bind(@NonNull View view) {
        return DialogHomeworkHomeBinding.bind(view, DataBindingUtil.h());
    }

    @Deprecated
    public static DialogHomeworkHomeBinding bind(@NonNull View view, @Nullable Object obj) {
        return (NsefcLayoutDragContextImageTextViewBinding) ViewDataBinding.bind(obj, view, R.layout.nsefc_layout_drag_context_image_text_view);
    }

    @NonNull
    public static NsefcLayoutDragContextImageTextViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, DataBindingUtil.h());
    }

    @NonNull
    public static NsefcLayoutDragContextImageTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z) {
        return DialogHomeworkHomeBinding.inflate(layoutInflater, viewGroup, z, DataBindingUtil.h());
    }

    @NonNull
    @Deprecated
    public static DialogHomeworkHomeBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, boolean z, @Nullable Object obj) {
        return (NsefcLayoutDragContextImageTextViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_drag_context_image_text_view, viewGroup, z, obj);
    }

    @NonNull
    @Deprecated
    public static NsefcLayoutDragContextImageTextViewBinding inflate(@NonNull LayoutInflater layoutInflater, @Nullable Object obj) {
        return (NsefcLayoutDragContextImageTextViewBinding) ViewDataBinding.inflateInternal(layoutInflater, R.layout.nsefc_layout_drag_context_image_text_view, null, false, obj);
    }
}