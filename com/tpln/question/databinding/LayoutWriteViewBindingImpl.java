package com.tpln.question.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.tpln.question.R;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.EditTextWithSouGouInput;
import com.tpln.view.widget.iv.round.RoundImageView;

public class LayoutWriteViewBindingImpl extends LayoutWriteViewBinding {
    @Nullable
    private static final IncludedLayouts sIncludes = null;
    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.scroll, 1);
        sparseIntArray.put(R.id.contentLayout, 2);
        sparseIntArray.put(R.id.writeImg, 3);
        sparseIntArray.put(R.id.headingTv, 4);
        sparseIntArray.put(R.id.stemTv, 5);
        sparseIntArray.put(R.id.attachImg, 6);
        sparseIntArray.put(R.id.dragBottomLayout, 7);
        sparseIntArray.put(R.id.barLayout, 8);
        sparseIntArray.put(R.id.dragView, 9);
        sparseIntArray.put(R.id.writeEdit, 10);
        sparseIntArray.put(R.id.subLayout, 11);
        sparseIntArray.put(R.id.submitTv, 12);
    }

    private LayoutWriteViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[6], (RelativeLayout) objArr[8], (LinearLayout) objArr[2], (RelativeLayout) objArr[7], (View) objArr[9], (TextView) objArr[4], (ScrollView) objArr[1], (TextView) objArr[5], (RelativeLayout) objArr[11], (TextView) objArr[12], (ExamVDHLayout) objArr[0], (EditTextWithSouGouInput) objArr[10], (ImageView) objArr[3]);
        this.mDirtyFlags = -1;
        this.vdLayout.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 1;
        }
        requestRebind();
    }

    public boolean hasPendingBindings() {
        synchronized (this) {
            if (this.mDirtyFlags != 0) {
                return true;
            }
            return false;
        }
    }

    protected void executeBindings() {
        synchronized (this) {
            this.mDirtyFlags = 0;
        }
    }

    public LayoutWriteViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 13, sIncludes, sViewsWithIds));
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }
}