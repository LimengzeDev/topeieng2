package com.tpln.question.databinding;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.HorizontalScrollView;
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
import androidx.viewpager2.widget.ViewPager2;
import com.tpln.question.R;
import com.tpln.question.widget.ExamVDHLayout;
import com.tpln.view.widget.iv.round.RoundImageView;

public class NsefcLayoutChoiceEtiHeadingViewBindingImpl extends NsefcLayoutChoiceEtiHeadingViewBinding {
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
        sparseIntArray.put(R.id.audioImg, 7);
        sparseIntArray.put(R.id.dragBottomLayout, 8);
        sparseIntArray.put(R.id.barLayout, 9);
        sparseIntArray.put(R.id.dragView, 10);
        sparseIntArray.put(R.id.tabScroll, 11);
        sparseIntArray.put(R.id.tabsLayout, 12);
        sparseIntArray.put(R.id.pager, 13);
        sparseIntArray.put(R.id.subLayout, 14);
        sparseIntArray.put(R.id.submitTv, 15);
    }

    private NsefcLayoutChoiceEtiHeadingViewBindingImpl(DataBindingComponent dataBindingComponent, View view, Object[] objArr) {
        super(dataBindingComponent, view, 0, (RoundImageView) objArr[6], (ImageView) objArr[7], (RelativeLayout) objArr[9], (LinearLayout) objArr[2], (RelativeLayout) objArr[8], (View) objArr[10], (TextView) objArr[4], (ViewPager2) objArr[13], (ScrollView) objArr[1], (TextView) objArr[5], (RelativeLayout) objArr[14], (TextView) objArr[15], (HorizontalScrollView) objArr[11], (LinearLayout) objArr[12], (ExamVDHLayout) objArr[0], (ImageView) objArr[3]);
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

    public NsefcLayoutChoiceEtiHeadingViewBindingImpl(@Nullable DataBindingComponent dataBindingComponent, @NonNull View view) {
        super(dataBindingComponent, view, ViewDataBinding.mapBindings(dataBindingComponent, view, 16, sIncludes, sViewsWithIds));
    }

    protected boolean onFieldChange(int i, Object obj, int i2) {
        return false;
    }

    public boolean setVariable(int i, @Nullable Object obj) {
        return true;
    }
}