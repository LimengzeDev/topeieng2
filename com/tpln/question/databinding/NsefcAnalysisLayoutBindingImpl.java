package com.tpln.question.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.tpln.question.R;
import com.tpln.question.view.nodrag.ImageTextNoScrollView;

public class NsefcAnalysisLayoutBindingImpl extends NsefcAnalysisLayoutBinding {
    @Nullable
    private static final IncludedLayouts sIncludes = null;
    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.ll_inspirations, 1);
        sparseIntArray.put(R.id.itv_bottom_context, 2);
        sparseIntArray.put(R.id.v_silk_bag_tag, 3);
        sparseIntArray.put(R.id.v_answer_key_tag, 4);
        sparseIntArray.put(R.id.ll_silk_bag, 5);
        sparseIntArray.put(R.id.tv_silk_bag, 6);
        sparseIntArray.put(R.id.tv_answer_key, 7);
    }

    private NsefcAnalysisLayoutBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageTextNoScrollView) objArr[2], (ConstraintLayout) objArr[0], (LinearLayout) objArr[1], (LinearLayout) objArr[5], (TextView) objArr[7], (TextView) objArr[6], (View) objArr[4], (View) objArr[3]);
        this.mDirtyFlags = -1;
        this.llAnswer.setTag(null);
        View view2 = view;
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

    public NsefcAnalysisLayoutBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 8, sIncludes, sViewsWithIds));
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }
}