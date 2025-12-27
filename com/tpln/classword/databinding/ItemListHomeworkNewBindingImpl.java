package com.tpln.classword.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.tpln.classword.BR;
import com.tpln.classword.R;

public class ItemListHomeworkNewBindingImpl extends ItemListHomeworkNewBinding {
    @Nullable
    private static final IncludedLayouts sIncludes = null;
    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_time, 1);
        sparseIntArray.put(R.id.rel_cover_task, 2);
        sparseIntArray.put(R.id.tv_lesson_type, 3);
        sparseIntArray.put(R.id.tv_task_type, 4);
        sparseIntArray.put(R.id.tv_study_mode, 5);
        sparseIntArray.put(R.id.tv_complete_percent, 6);
        sparseIntArray.put(R.id.tv_content, 7);
        sparseIntArray.put(R.id.tv_end_time, 8);
        sparseIntArray.put(R.id.iv_homework_arrow, 9);
        sparseIntArray.put(R.id.tv_finish, 10);
    }

    private ItemListHomeworkNewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (ImageView) objArr[9], (ConstraintLayout) objArr[0], (ConstraintLayout) objArr[2], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[8], (TextView) objArr[10], (TextView) objArr[3], (TextView) objArr[5], (TextView) objArr[4], (TextView) objArr[1]);
        this.mDirtyFlags = -1;
        this.relCoverContent.setTag(null);
        setRootTag(view);
        invalidateAll();
    }

    public void invalidateAll() {
        synchronized (this) {
            this.mDirtyFlags = 2;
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

    public boolean setVariable(int i, @Nullable Object obj) {
        if (BR.listener != i) {
            return false;
        }
        setListener((OnClickListener) obj);
        return true;
    }

    public ItemListHomeworkNewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 11, sIncludes, sViewsWithIds));
    }

    public void setListener(@Nullable OnClickListener onClickListener) {
        this.mListener = onClickListener;
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }
}