package com.tpln.classword.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.view.View.OnClickListener;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Group;
import androidx.databinding.DataBindingComponent;
import androidx.databinding.ViewDataBinding;
import androidx.databinding.ViewDataBinding.IncludedLayouts;
import com.tpln.classword.BR;
import com.tpln.classword.R;

public class ItemDetailListHomeworkBindingImpl extends ItemDetailListHomeworkBinding {
    @Nullable
    private static final IncludedLayouts sIncludes = null;
    @Nullable
    private static final SparseIntArray sViewsWithIds;
    private long mDirtyFlags;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sViewsWithIds = sparseIntArray;
        sparseIntArray.put(R.id.tv_complete_percent, 1);
        sparseIntArray.put(R.id.group_finish, 2);
        sparseIntArray.put(R.id.iv_complete_to, 3);
        sparseIntArray.put(R.id.iv_complete_arrow, 4);
        sparseIntArray.put(R.id.tv_go_test, 5);
        sparseIntArray.put(R.id.tv_title, 6);
        sparseIntArray.put(R.id.tv_video_duration_title, 7);
        sparseIntArray.put(R.id.tv_stu_video_time_count, 8);
        sparseIntArray.put(R.id.tv_look_duration_title, 9);
        sparseIntArray.put(R.id.tv_look_duration, 10);
        sparseIntArray.put(R.id.ll_num, 11);
        sparseIntArray.put(R.id.tv_words_num, 12);
        sparseIntArray.put(R.id.tv_sentencesNum, 13);
        sparseIntArray.put(R.id.tv_stu_task_time_count, 14);
        sparseIntArray.put(R.id.tv_right_rate, 15);
        sparseIntArray.put(R.id.tv_stu_task_finish, 16);
    }

    private ItemDetailListHomeworkBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (Group) objArr[2], (ImageView) objArr[4], (ImageView) objArr[3], (LinearLayout) objArr[11], (ConstraintLayout) objArr[0], (TextView) objArr[1], (TextView) objArr[5], (TextView) objArr[10], (TextView) objArr[9], (TextView) objArr[15], (TextView) objArr[13], (TextView) objArr[16], (TextView) objArr[14], (TextView) objArr[8], (TextView) objArr[6], (TextView) objArr[7], (TextView) objArr[12]);
        this.mDirtyFlags = -1;
        this.relContentTask.setTag(null);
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

    public ItemDetailListHomeworkBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 17, sIncludes, sViewsWithIds));
    }

    public void setListener(@Nullable OnClickListener onClickListener) {
        this.mListener = onClickListener;
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }
}